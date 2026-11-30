package org.example.bess.dsl.generator

import org.eclipse.emf.ecore.resource.Resource
import org.eclipse.xtext.generator.AbstractGenerator
import org.eclipse.xtext.generator.IFileSystemAccess2
import org.eclipse.xtext.generator.IGeneratorContext

import java.io.ByteArrayInputStream
import java.nio.charset.StandardCharsets

import BESS_DSL.BESSContainer
import BESS_DSL.Equipment
import BESS_DSL.BatteryRack
import BESS_DSL.BMS
import BESS_DSL.Inverter
import BESS_DSL.HVAC
import BESS_DSL.Connection

class BESSGenerator extends AbstractGenerator {

    // Generate all output files when the model is saved
    override void doGenerate(Resource resource, IFileSystemAccess2 fsa, IGeneratorContext context) {
        for (container : resource.contents.filter(BESSContainer)) {

            fsa.generateFile(container.name + "_summary.txt", generateSummary(container))
            fsa.generateFile(container.name + ".json", generateJSON(container))

            val diagram = generateDiagram(container).toString

            fsa.generateFile(container.name + ".dot", diagram)

            generateImage(container.name, diagram, fsa)
        }
    }

    // Generate a human-readable container summary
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

        Total Battery Capacity: «container.equipment.filter(BatteryRack).fold(0.0, [total, rack | total + rack.capacityKWh])» kWh
        Total Inverter Power: «container.equipment.filter(Inverter).fold(0.0, [total, inverter | total + inverter.ratedPowerKW])» kW
        Total Cooling Capacity: «container.equipment.filter(HVAC).fold(0.0, [total, hvac | total + hvac.coolingCapacityKW])» kW

        Equipment
        =========

        «FOR equipment : container.equipment»
            ID: «equipment.id»
            Type: «equipment.eClass.name»
            Manufacturer: «equipment.manufacturer»
            Model: «equipment.model»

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

    // Generate the overall JSON configuration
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

    // Generate JSON properties for each equipment type
    def equipmentJSON(Equipment equipment) '''
        {
            "id": «jsonString(equipment.id)»,
            "manufacturer": «jsonString(equipment.manufacturer)»,
            "model": «jsonString(equipment.model)»,
            «switch equipment {
                BatteryRack: '''
                    "type": "BatteryRack",
                    "capacityKWh": «equipment.capacityKWh»,
                    "minVoltage": «equipment.minVoltage»,
                    "maxVoltage": «equipment.maxVoltage»,
                    "chemistry": «jsonString(equipment.chemistry.toString)»,
                    "bms": «jsonString(equipment.bms?.id)»
                '''
                BMS: '''
                    "type": "BMS",
                    "protocol": «jsonString(equipment.protocol)»
                '''
                Inverter: '''
                    "type": "Inverter",
                    "ratedPowerKW": «equipment.ratedPowerKW»,
                    "minDCVoltage": «equipment.minDCVoltage»,
                    "maxDCVoltage": «equipment.maxDCVoltage»
                '''
                HVAC: '''
                    "type": "HVAC",
                    "coolingCapacityKW": «equipment.coolingCapacityKW»,
                    "coolingType": «jsonString(equipment.coolingType.toString)»
                '''
                default: '''
                    "type": "Unknown"
                '''
            }»
        }
    '''

    // Generate JSON properties for each connection
    def connectionJSON(Connection connection) '''
        {
            "id": «jsonString(connection.id)»,
            "connectionType": «jsonString(connection.connectionType.toString)»,
            "source": «jsonString(connection.source?.id)»,
            "target": «jsonString(connection.target?.id)»
        }
    '''

    // Escape special characters in JSON strings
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
                result.append(String.format("\\u%04x", c as int))
            } else {
                result.append(c)
            }
        }

        result.append('"')
        return result.toString
    }

    // Generate a Graphviz equipment diagram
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

    // Generate equipment labels for the diagram
    def String equipmentLabel(Equipment equipment) {
        switch equipment {
            BatteryRack:
                equipment.id + "\nBattery Rack\n" +
                equipment.capacityKWh + " kWh\n" +
                equipment.chemistry + "\n" +
                equipment.minVoltage + " - " +
                equipment.maxVoltage + " V"

            BMS:
                equipment.id + "\nBMS\n" +
                equipment.protocol

            Inverter:
                equipment.id + "\nInverter\n" +
                equipment.manufacturer + " " +
                equipment.model + "\n" +
                equipment.ratedPowerKW + " kW"

            HVAC:
                equipment.id + "\nHVAC\n" +
                equipment.coolingCapacityKW + " kW\n" +
                equipment.coolingType

            default:
                equipment.id
        }
    }

    // Assign colors to equipment types
    def String equipmentColor(Equipment equipment) {
        switch equipment {
            BatteryRack: "#BBF7D0"
            BMS: "#E9D5FF"
            Inverter: "#BFDBFE"
            HVAC: "#CFFAFE"
            default: "#E5E7EB"
        }
    }

    // Assign colors to connection types
    def String connectionColor(Connection connection) {
        switch connection.connectionType.toString {
            case "DC": "#DC2626"
            case "AC": "#2563EB"
            case "COMMUNICATION": "#9333EA"
            case "CONTROL": "#EA580C"
            default: "#6B7280"
        }
    }

    // Escape special characters and line breaks for Graphviz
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

    // Automatically convert the DOT diagram into a PNG image
    def void generateImage(String name, String diagram, IFileSystemAccess2 fsa) {
        try {
            val process = new ProcessBuilder("dot", "-Tpng")
                .redirectError(ProcessBuilder.Redirect.INHERIT)
                .start()

            val input = process.outputStream

            try {
                input.write(diagram.getBytes(StandardCharsets.UTF_8))
            } finally {
                input.close()
            }

            val image = process.inputStream.readAllBytes()
            val exitCode = process.waitFor()

            if (exitCode == 0) {
                fsa.generateFile(name + ".png", new ByteArrayInputStream(image))
            } else {
                System.err.println("Graphviz failed with exit code: " + exitCode)
            }

        } catch (Exception e) {
            System.err.println("Image generation failed: " + e.message)
        }
    }
}