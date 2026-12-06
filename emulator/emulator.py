import json
from pathlib import Path
import math


class BESSEmulator:
    def __init__(self, filename):
        with open(filename, encoding='utf-8') as file:
            self.config = json.load(file)
        self.name = self.config['container']
        self.equipment = {item['id']: item for item in self.config['equipment']}
        if len(self.equipment) != len(self.config['equipment']):
            raise ValueError('Duplicate equipment IDs')
        self.connections = self.config['connections']
        self.racks = [e for e in self.equipment.values() if e['type'] == 'BatteryRack']
        self.bms_units = [e for e in self.equipment.values() if e['type'] == 'BMS']
        self.inverters = [e for e in self.equipment.values() if e['type'] == 'Inverter']
        self.hvac_units = [e for e in self.equipment.values() if e['type'] == 'HVAC']
        for item in self.equipment.values():
            item.update(status='Online', fault=False, fault_reason='')
        for rack in self.racks:
            if rack['capacityKWh'] <= 0 or self.equipment[rack['bms']]['type'] != 'BMS':
                raise ValueError('Invalid rack capacity or BMS assignment')
            rack.update(soc=50.0, temperature=25.0, power=0.0,
                        voltage=(rack['minVoltage'] + rack['maxVoltage']) / 2)
        for inverter in self.inverters:
            inverter.update(power=0.0, mode='Standby')
        for hvac in self.hvac_units:
            hvac['running'] = False
        for connection in self.connections:
            if any(connection[k] not in self.equipment for k in ('source', 'target')):
                raise ValueError('Unknown connection endpoint')
        self.temperature = 25.0
        self.elapsed_time = 0.0
        self.mode = 'Standby'
        self.ambient_temperature = 25.0
        self.heat_generation_factor = 0.05
        self.hvac_on_temperature = 30.0
        self.hvac_off_temperature = 25.0
        self.overtemperature_threshold = 45.0
        self.passive_heat_transfer = 0.5
        self.thermal_capacity = max(2.0, len(self.racks) * 2.0)
        self.event_log = []
        self.update_equipment_status()

    def log_event(self, equipment_id, message):
        self.event_log.append({'Time (min)': round(self.elapsed_time, 2),
                               'Equipment': equipment_id, 'Event': message})

    def inject_fault(self, equipment_id, reason=None):
        item = self.equipment[equipment_id]
        if item['fault']:
            return
        reasons = {'BatteryRack': 'Battery rack failure', 'BMS': 'Communication failure',
                   'Inverter': 'Inverter failure', 'HVAC': 'Cooling failure'}
        reason = reason or reasons[item['type']]
        item.update(fault=True, fault_reason=reason, status='Fault')
        self.log_event(equipment_id, reason)
        self.update_equipment_status()
        self.stop_power_transfer()
        self.update_hvac()

    def reset_fault(self, equipment_id):
        item = self.equipment[equipment_id]
        if not item['fault']:
            return True
        if item['type'] == 'BMS' and self.temperature >= self.overtemperature_threshold:
            return False
        item.update(fault=False, fault_reason='', status='Online')
        self.log_event(equipment_id, 'Fault reset')
        self.update_equipment_status()
        self.update_hvac()
        return True

    def reset_all_faults(self):
        return [eid for eid in self.equipment if not self.reset_fault(eid)]

    def connected_racks(self, inverter):
        ids = dict.fromkeys(c['source'] for c in self.connections
                            if c['connectionType'] == 'DC' and c['target'] == inverter['id'])
        return [self.equipment[eid] for eid in ids if self.equipment[eid]['type'] == 'BatteryRack']

    def update_equipment_status(self):
        for item in self.equipment.values():
            item['status'] = 'Fault' if item['fault'] else 'Online'
        for rack in self.racks:
            if rack['fault']:
                continue
            if self.equipment[rack['bms']]['fault'] or not any(
                not inv['fault'] and rack in self.connected_racks(inv) for inv in self.inverters
            ):
                rack['status'] = 'Unavailable'
        for inv in self.inverters:
            if not inv['fault'] and not any(r['status'] == 'Online' for r in self.connected_racks(inv)):
                inv['status'] = 'Unavailable'

    def stop_power_transfer(self):
        for rack in self.racks:
            rack['power'] = 0.0
        for inv in self.inverters:
            inv.update(power=0.0, mode='Standby')
        self.mode = 'Standby'

    def get_available_capacity(self):
        return sum(r['capacityKWh'] for r in self.racks if r['status'] == 'Online')

    def get_available_power(self):
        return sum(i['ratedPowerKW'] for i in self.inverters if i['status'] == 'Online')

    def get_available_cooling(self):
        return sum(h['coolingCapacityKW'] for h in self.hvac_units if h['status'] == 'Online')

    def simulate(self, mode, requested_power, minutes):
        if mode not in ('Charge', 'Discharge', 'Standby'):
            raise ValueError('Invalid operating mode')
        if not math.isfinite(requested_power) or not math.isfinite(minutes) or requested_power < 0 or minutes <= 0:
            raise ValueError('Invalid power or duration')
        remaining = minutes
        while remaining > 0:
            step = min(1.0, remaining)
            hours = step / 60
            self.update_equipment_status()
            self.stop_power_transfer()
            remaining_power = requested_power
            assigned = set()
            if mode != 'Standby':
                for inv in self.inverters:
                    if remaining_power <= 0:
                        break
                    if inv['status'] != 'Online':
                        continue
                    racks = [r for r in self.connected_racks(inv)
                             if r['status'] == 'Online' and r['id'] not in assigned]
                    if not racks:
                        continue
                    assigned.update(r['id'] for r in racks)
                    share = min(remaining_power, inv['ratedPowerKW']) / len(racks)
                    for rack in racks:
                        capacity = rack['capacityKWh']
                        stored = capacity * rack['soc'] / 100
                        energy = min(share * hours, max(0.0, capacity - stored if mode == 'Charge' else stored))
                        stored += energy if mode == 'Charge' else -energy
                        rack['soc'] = max(0.0, min(100.0, stored / capacity * 100))
                        rack['power'] = energy / hours
                        rack['voltage'] = rack['minVoltage'] + (rack['maxVoltage'] - rack['minVoltage']) * rack['soc'] / 100
                    inv['power'] = sum(r['power'] for r in racks)
                    if inv['power'] > 0:
                        inv['mode'] = mode
                    remaining_power -= inv['power']
            if any(i['power'] > 0 for i in self.inverters):
                self.mode = mode
            self.elapsed_time += step
            self.simulate_temperature(step)
            remaining -= step

    def update_hvac(self):
        for hvac in self.hvac_units:
            if hvac['status'] != 'Online' or self.temperature <= self.hvac_off_temperature:
                hvac['running'] = False
            elif self.temperature >= self.hvac_on_temperature:
                hvac['running'] = True

    def simulate_temperature(self, minutes):
        remaining = minutes
        while remaining > 0:
            step = min(1.0, remaining)
            self.update_hvac()
            heat = sum(i['power'] for i in self.inverters) * self.heat_generation_factor
            cooling = sum(h['coolingCapacityKW'] for h in self.hvac_units if h['running'])
            ambient = self.passive_heat_transfer * (self.temperature - self.ambient_temperature)
            self.temperature += (heat - cooling - ambient) * step / 60 / self.thermal_capacity
            for rack in self.racks:
                rack['temperature'] = self.temperature
            if self.temperature >= self.overtemperature_threshold:
                for bms in self.bms_units:
                    self.inject_fault(bms['id'], 'Overtemperature')
            remaining -= step
        self.update_hvac()

    def display_summary(self):
        print('\n===== BESS EMULATOR =====')
        print('Container:', self.name)
        print('Battery racks:', len(self.racks), '| BMS units:', len(self.bms_units))
        print('Inverters:', len(self.inverters), '| HVAC units:', len(self.hvac_units))
        print('Total capacity:', sum(r['capacityKWh'] for r in self.racks), 'kWh')
        print('Total power:', sum(i['ratedPowerKW'] for i in self.inverters), 'kW')
        print('Total cooling:', sum(h['coolingCapacityKW'] for h in self.hvac_units), 'kW')
        for item in self.equipment.values():
            print(item['id'], item['type'], item['model'])
        for c in self.connections:
            print(c['source'], '--', c['connectionType'], '-->', c['target'])
        for r in self.racks:
            print(r['id'], '-- BMS -->', r['bms'])

    def display_status(self):
        print('\n===== SIMULATION STATUS =====')
        print(self.name, '|', self.mode, '|', self.elapsed_time, 'min')
        capacity = sum(r['capacityKWh'] for r in self.racks)
        energy = sum(r['capacityKWh'] * r['soc'] / 100 for r in self.racks)
        print('Total SOC:', round(100 * energy / capacity, 2) if capacity else 0, '%')
        print('Stored energy:', round(energy, 2), 'kWh')
        print('Actual power:', round(sum(i['power'] for i in self.inverters), 2), 'kW')
        print('Temperature:', round(self.temperature, 2), 'C')
        print('Available capacity:', self.get_available_capacity(), 'kWh')
        print('Available power:', self.get_available_power(), 'kW')
        print('Available cooling:', self.get_available_cooling(), 'kW')
        for item in self.equipment.values():
            print(item['id'], {k: round(v, 2) if isinstance(v, float) else v for k, v in item.items() if k in ('soc', 'voltage', 'power', 'temperature', 'status', 'fault', 'fault_reason', 'mode', 'running', 'protocol', 'coolingType')})


if __name__ == '__main__':
    config_path = Path(__file__).resolve().parent.parent / 'BESSConfigurations' / 'src-gen' / 'SmallAirCooled.json'
    emulator = BESSEmulator(config_path)
    emulator.display_summary()
    emulator.simulate('Charge', 200, 30)
    emulator.display_status()
    if emulator.bms_units:
        bms_id = emulator.bms_units[0]['id']
        emulator.inject_fault(bms_id)
        emulator.simulate('Discharge', 100, 15)
        emulator.display_status()
        emulator.reset_fault(bms_id)
        emulator.simulate('Discharge', 100, 15)
        emulator.display_status()
    print(emulator.event_log)
