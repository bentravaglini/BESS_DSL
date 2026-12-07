
package org.example.bess.dsl.generator

import org.eclipse.emf.ecore.resource.Resource
import org.eclipse.xtext.generator.AbstractGenerator
import org.eclipse.xtext.generator.IFileSystemAccess2
import org.eclipse.xtext.generator.IGeneratorContext

import java.io.ByteArrayInputStream
import java.nio.charset.StandardCharsets

import BESS_DSL.BESSContainer
import BESS_DSL.Equipment
import BESS_DSL.EquipmentType
import BESS_DSL.BatteryRack
import BESS_DSL.BMS
import BESS_DSL.Inverter
import BESS_DSL.HVAC
import BESS_DSL.Connection
import BESS_DSL.BatteryChemistry
import BESS_DSL.CoolingType

class BESSGenerator extends AbstractGenerator {

    // EQUIPMENT SPECIFICATION HELPERS

    def EquipmentType getSpecification(Equipment equipment) {
        switch equipment {
            BatteryRack: equipment.type
            BMS: equipment.type
            Inverter: equipment.type
            HVAC: equipment.type
            default: null
        }
    }

    def String getManufacturer(Equipment equipment) {
        val specification = getSpecification(equipment)

        if (specification !== null) {
            return specification.manufacturer
        }

        return equipment.manufacturer
    }

    def String getModel(Equipment equipment) {
        val specification = getSpecification(equipment)

        if (specification !== null) {
            return specification.model
        }

        return equipment.model
    }

    def double getBatteryCapacity(BatteryRack rack) {
        if (rack.type !== null) {
            return rack.type.capacityKWh
        }

        return rack.capacityKWh
    }

    def double getBatteryMinVoltage(BatteryRack rack) {
        if (rack.type !== null) {
            return rack.type.minVoltage
        }

        return rack.minVoltage
    }

    def double getBatteryMaxVoltage(BatteryRack rack) {
        if (rack.type !== null) {
            return rack.type.maxVoltage
        }

        return rack.maxVoltage
    }

    def BatteryChemistry getBatteryChemistry(BatteryRack rack) {
        if (rack.type !== null) {
            return rack.type.chemistry
        }

        return rack.chemistry
    }

    def String getBMSProtocol(BMS bms) {
        if (bms.type !== null) {
            return bms.type.protocol
        }

        return bms.protocol
    }

    def double getInverterPower(Inverter inverter) {
        if (inverter.type !== null) {
            return inverter.type.ratedPowerKW
        }

        return inverter.ratedPowerKW
    }

    def double getInverterMinVoltage(Inverter inverter) {
        if (inverter.type !== null) {
            return inverter.type.minDCVoltage
        }

        return inverter.minDCVoltage
    }

    def double getInverterMaxVoltage(Inverter inverter) {
        if (inverter.type !== null) {
            return inverter.type.maxDCVoltage
        }

        return inverter.maxDCVoltage
    }

    def double getHVACCapacity(HVAC hvac) {
        if (hvac.type !== null) {
            return hvac.type.coolingCapacityKW
        }

        return hvac.coolingCapacityKW
    }

    def CoolingType getHVACCoolingType(HVAC hvac) {
        if (hvac.type !== null) {
            return hvac.type.coolingType
        }

        return hvac.coolingType
    }


    // GENERATE OUTPUT FILES

    override void doGenerate(
        Resource resource,
        IFileSystemAccess2 fsa,
        IGeneratorContext context
    ) {

        // Only generate output for container models.
        // Equipment library files are ignored.

        for (container : resource.contents.filter(BESSContainer)) {

            fsa.generateFile(
                container.name + "_summary.txt",
                generateSummary(container)
            )

            fsa.generateFile(
                container.name + ".json",
                generateJSON(container)
            )

            val diagram = generateDiagram(container).toString

            fsa.generateFile(
                container.name + ".dot",
                diagram
            )

            generateImage(container.name, diagram, fsa)
        }
    }


    // CONTAINER SUMMARY

    def generateSummary(BESSContainer container) '''
        BESS Container Summary
        ======================

        Container: «container.name»

        Total Equipment: «container.equipment.size»
        Battery Racks: «container.equipment.filter(BatteryRack).size»
        BMS Units: «container.equipment.filter(BMS).size»
        Inverters: «container.equipment.filter(Inverter).size»
        HVAC Units: «container.equipment.filter(HVAC).size»
        Total Connections: «container.connections.size»

        Total Battery Capacity: «container.equipment.filter(BatteryRack).fold(0.0, [total, rack | total + getBatteryCapacity(rack)])» kWh
        Total Inverter Power: «container.equipment.filter(Inverter).fold(0.0, [total, inverter | total + getInverterPower(inverter)])» kW
        Total Cooling Capacity: «container.equipment.filter(HVAC).fold(0.0, [total, hvac | total + getHVACCapacity(hvac)])» kW

        Equipment
        =========

        «FOR equipment : container.equipment»
            ID: «equipment.id»
            Type: «equipment.eClass.name»
            Manufacturer: «getManufacturer(equipment)»
            Model: «getModel(equipment)»
            «IF getSpecification(equipment) !== null»
                Library Specification: «getSpecification(equipment).name»
            «ELSE»
                Library Specification: Manually defined
            «ENDIF»

        «ENDFOR»

        Connections
        ===========

        «FOR connection : container.connections»
            ID: «connection.id»
            Type: «connection.connectionType»
            Source: «connection.source?.id»
            Target: «connection.target?.id»

        «ENDFOR»
    '''


    // JSON CONFIGURATION

    def generateJSON(BESSContainer container) '''
        {
            "container": «jsonString(container.name)»,
            "equipment": [
                «FOR equipment : container.equipment SEPARATOR ','»
                    «equipmentJSON(equipment)»
                «ENDFOR»
            ],
            "connections": [
                «FOR connection : container.connections SEPARATOR ','»
                    «connectionJSON(connection)»
                «ENDFOR»
            ]
        }
    '''


    // EQUIPMENT JSON

    def equipmentJSON(Equipment equipment) '''
        {
            "id": «jsonString(equipment.id)»,
            "manufacturer": «jsonString(getManufacturer(equipment))»,
            "model": «jsonString(getModel(equipment))»,
            «switch equipment {

                BatteryRack: '''
                    "type": "BatteryRack",
                    "capacityKWh": «getBatteryCapacity(equipment)»,
                    "minVoltage": «getBatteryMinVoltage(equipment)»,
                    "maxVoltage": «getBatteryMaxVoltage(equipment)»,
                    "chemistry": «jsonString(getBatteryChemistry(equipment).toString)»,
                    "bms": «jsonString(equipment.bms?.id)»
                '''

                BMS: '''
                    "type": "BMS",
                    "protocol": «jsonString(getBMSProtocol(equipment))»
                '''

                Inverter: '''
                    "type": "Inverter",
                    "ratedPowerKW": «getInverterPower(equipment)»,
                    "minDCVoltage": «getInverterMinVoltage(equipment)»,
                    "maxDCVoltage": «getInverterMaxVoltage(equipment)»
                '''

                HVAC: '''
                    "type": "HVAC",
                    "coolingCapacityKW": «getHVACCapacity(equipment)»,
                    "coolingType": «jsonString(getHVACCoolingType(equipment).toString)»
                '''

                default: '''
                    "type": "Unknown"
                '''
            }»
        }
    '''


    // CONNECTION JSON

    def connectionJSON(Connection connection) '''
        {
            "id": «jsonString(connection.id)»,
            "connectionType": «jsonString(connection.connectionType.toString)»,
            "source": «jsonString(connection.source?.id)»,
            "target": «jsonString(connection.target?.id)»
        }
    '''


    // JSON STRING ESCAPING

    def String jsonString(String value) {

        if (value === null) {
            return "null"
        }

        val result = new StringBuilder

        result.append('"')

        for (c : value.toCharArray) {

            if (c == '"' || c == '\\') {
                result.append('\\').append(c)

            } else if (c < 32) {
                result.append(
                    String.format("\\u%04x", c as int)
                )

            } else {
                result.append(c)
            }
        }

        result.append('"')

        return result.toString
    }


    // GRAPHVIZ DIAGRAM

    def generateDiagram(BESSContainer container) '''
        digraph BESS {

            graph [
                label=«dotString(container.name)»,
                labelloc="t",
                fontsize=22,
                fontname="Arial",
                rankdir=LR,
                bgcolor="white",
                pad=0.4
            ];

            node [
                shape=box,
                style="rounded,filled",
                fontname="Arial",
                fontsize=12,
                margin=0.2
            ];

            edge [
                fontname="Arial",
                fontsize=10,
                penwidth=2
            ];

            «FOR equipment : container.equipment»

                «dotString(equipment.id)» [
                    label=«dotString(equipmentLabel(equipment))»,
                    fillcolor="«equipmentColor(equipment)»"
                ];

            «ENDFOR»

            «FOR connection : container.connections»

                «dotString(connection.source.id)» -> «dotString(connection.target.id)» [
                    label="«connection.connectionType»",
                    color="«connectionColor(connection)»",
                    dir=none
                ];

            «ENDFOR»

            «FOR rack : container.equipment.filter(BatteryRack)»

                «IF rack.bms !== null»

                    «dotString(rack.id)» -> «dotString(rack.bms.id)» [
                        label="BMS",
                        style=dashed,
                        color="gray",
                        dir=none
                    ];

                «ENDIF»

            «ENDFOR»
        }
    '''


    // EQUIPMENT DIAGRAM LABELS

    def String equipmentLabel(Equipment equipment) {

        switch equipment {

            BatteryRack:
                equipment.id + "\nBattery Rack\n" +
                getBatteryCapacity(equipment) + " kWh\n" +
                getBatteryChemistry(equipment) + "\n" +
                getBatteryMinVoltage(equipment) + " - " +
                getBatteryMaxVoltage(equipment) + " V"

            BMS:
                equipment.id + "\nBMS\n" +
                getBMSProtocol(equipment)

            Inverter:
                equipment.id + "\nInverter\n" +
                getManufacturer(equipment) + " " +
                getModel(equipment) + "\n" +
                getInverterPower(equipment) + " kW"

            HVAC:
                equipment.id + "\nHVAC\n" +
                getHVACCapacity(equipment) + " kW\n" +
                getHVACCoolingType(equipment)

            default:
                equipment.id
        }
    }


    // EQUIPMENT COLORS

    def String equipmentColor(Equipment equipment) {

        switch equipment {

            BatteryRack: "#BBF7D0"

            BMS: "#E9D5FF"

            Inverter: "#BFDBFE"

            HVAC: "#CFFAFE"

            default: "#E5E7EB"
        }
    }


    // CONNECTION COLORS

    def String connectionColor(Connection connection) {

        switch connection.connectionType.toString {

            case "DC": "#DC2626"

            case "AC": "#2563EB"

            case "COMMUNICATION": "#9333EA"

            case "CONTROL": "#EA580C"

            default: "#6B7280"
        }
    }


    // GRAPHVIZ STRING ESCAPING

    def String dotString(String value) {

        if (value === null) {
            return '""'
        }

        return '"' + value
            .replace("\\", "\\\\")
            .replace("\"", "\\\"")
            .replace("\r", "")
            .replace("\n", "\\n") + '"'
    }


    // PNG IMAGE GENERATION

    def void generateImage(
        String name,
        String diagram,
        IFileSystemAccess2 fsa
    ) {

        try {

            val process = new ProcessBuilder("dot", "-Tpng")
                .redirectError(ProcessBuilder.Redirect.INHERIT)
                .start()

            val input = process.outputStream

            try {

                input.write(
                    diagram.getBytes(StandardCharsets.UTF_8)
                )

            } finally {

                input.close()
            }

            val image = process.inputStream.readAllBytes()
            val exitCode = process.waitFor()

            if (exitCode == 0) {

                fsa.generateFile(
                    name + ".png",
                    new ByteArrayInputStream(image)
                )

            } else {

                System.err.println(
                    "Graphviz failed with exit code: " + exitCode
                )
            }

        } catch (Exception e) {

            System.err.println(
                "Image generation failed: " + e.message
            )
        }
    }
}
