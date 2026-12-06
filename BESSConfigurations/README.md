# BESS Equipment Library and Example Configurations

This folder holds the equipment library for the BESS DSL and three example container configurations built from it.

## Folder layout

| Path | What it is |
| --- | --- |
| `library/EquipmentLibrary.bess` | Catalog of ready-made equipment definitions to copy from |
| `examples/SmallAirCooled.bess` | Example 1: small, air-cooled container |
| `examples/LargeLiquidCooled.bess` | Example 2: large, liquid-cooled container |
| `examples/MultiInverter.bess` | Example 3: container with two inverters |
| `container1.bess` | Original example (Voyager1) |

The grammar requires every `.bess` file to be a `container`, so the library is a container too. It has equipment but no connections, because it is a catalog and not a real installation.

## Equipment catalog

Values are realistic examples, not specifications of real products.

### BMS

| ID | Model | Protocol |
| --- | --- | --- |
| `LIB_BMS_CAN` | BMS-C100 | CAN |
| `LIB_BMS_MODBUS` | BMS-M200 | Modbus TCP |

### Battery racks

| ID | Model | Chemistry | Capacity (kWh) | Voltage range (V) | Default BMS |
| --- | --- | --- | --- | --- | --- |
| `LIB_RACK_LFP_1000V` | BR-LFP-215 | LFP | 215.0 | 600.0 – 850.0 | `LIB_BMS_CAN` |
| `LIB_RACK_NMC_1000V` | BR-NMC-250 | NMC | 250.0 | 650.0 – 950.0 | `LIB_BMS_CAN` |
| `LIB_RACK_LFP_1500V` | BR-LFP-372 | LFP | 372.0 | 1100.0 – 1450.0 | `LIB_BMS_MODBUS` |

### Inverters

| ID | Model | Rated power (kW) | DC input range (V) |
| --- | --- | --- | --- |
| `LIB_INV_250KW` | PCS-250 | 250.0 | 550.0 – 1000.0 |
| `LIB_INV_1000KW` | PCS-1000 | 1000.0 | 550.0 – 1000.0 |
| `LIB_INV_2500KW` | PCS-2500 | 2500.0 | 1000.0 – 1500.0 |

### HVAC

| ID | Model | Cooling capacity (kW) | Cooling type |
| --- | --- | --- | --- |
| `LIB_HVAC_AIR_20KW` | AC-20 | 20.0 | AIR |
| `LIB_HVAC_LIQUID_60KW` | LC-60 | 60.0 | LIQUID |

## Which racks work with which inverters

The validator rejects a DC connection unless the rack's whole voltage range fits inside the inverter's DC input range.

| Rack | `LIB_INV_250KW` | `LIB_INV_1000KW` | `LIB_INV_2500KW` |
| --- | --- | --- | --- |
| `LIB_RACK_LFP_1000V` | Yes | Yes | No (600 V is below 1000 V) |
| `LIB_RACK_NMC_1000V` | Yes | Yes | No (650 V is below 1000 V) |
| `LIB_RACK_LFP_1500V` | No (1450 V is above 1000 V) | No (1450 V is above 1000 V) | Yes |

## How to build a new container from the library

1. Create a new `.bess` file and start it with `container YourName { ... }`.
2. Copy the blocks you need from `library/EquipmentLibrary.bess` into your container.
3. Give each copy a new ID that is unique in the container, for example `Rack1`, `Rack2`.
4. Point each battery rack's `bms` line at a BMS in your container.
5. Add `connection` blocks: `DC` from racks to inverters, `COMMUNICATION` from BMS to inverters, and optionally `CONTROL` from inverters to HVAC units.
6. Save. The editor shows errors as red underlines, and the generator writes the output files.

### Rules the grammar enforces

- **Numbers need a decimal point.** Write `250.0`, not `250`.
- **Properties must stay in order.** For example, a battery rack's `chemistry` comes between `minVoltage` and `maxVoltage`.
- **Keywords cannot be IDs.** Names like `DC`, `AC`, `bms`, `hvac` or `LFP` are reserved.
- **IDs use letters, digits and underscores only.** No spaces or hyphens. Text in quotes (manufacturer, model, protocol) can contain anything.
- **One container per file.**

### Validation rules (from `BESSValidator`)

| Rule | Type |
| --- | --- |
| Rack capacity, inverter power and HVAC capacity must be greater than zero | Error |
| Minimum voltage must be less than maximum voltage (racks and inverters) | Error |
| A rack on a DC connection must fit inside the inverter's DC voltage range | Error |
| Equipment cannot be connected to itself | Error |
| Equipment IDs must be unique within a container | Error |
| A container should have at least one battery rack, inverter and HVAC unit | Warning |

## Example configurations

| File | Racks | BMS | Inverters | HVAC | Total energy | Total power |
| --- | --- | --- | --- | --- | --- | --- |
| `SmallAirCooled.bess` | 2 × LFP 1000 V | 1 × CAN | 1 × 250 kW | 1 × air, 20 kW | 430 kWh | 250 kW |
| `LargeLiquidCooled.bess` | 6 × LFP 1500 V | 2 × Modbus TCP | 1 × 2500 kW | 2 × liquid, 60 kW | 2232 kWh | 2500 kW |
| `MultiInverter.bess` | 4 × NMC 1000 V | 2 × CAN | 2 × 250 kW | 2 × air, 20 kW | 1000 kWh | 500 kW |

Together they cover both chemistries (LFP and NMC), both cooling types (AIR and LIQUID), single- and multi-inverter layouts, and three connection types (DC, COMMUNICATION and CONTROL). None uses AC, since the AC side of the inverter connects to the grid, which the metamodel does not model.

Each example uses an ID prefix (`S_`, `L_`, `M_`) and the library uses `LIB_`, so no two files share an equipment ID.

## Generated output

When a `.bess` file is saved, the generator (`BESSGenerator.xtend`) writes these files for each container into the project's `src-gen` folder:

| File | Contents |
| --- | --- |
| `<container>.json` | JSON configuration: equipment and connections |
| `<container>_summary.txt` | Readable summary with totals for capacity, power and cooling |
| `<container>.dot` | Graphviz diagram source |
| `<container>.png` | Diagram image (only if Graphviz `dot` is installed) |
