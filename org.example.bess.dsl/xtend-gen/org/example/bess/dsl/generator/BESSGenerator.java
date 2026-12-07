package org.example.bess.dsl.generator;

import BESS_DSL.BESSContainer;
import BESS_DSL.BMS;
import BESS_DSL.BMSType;
import BESS_DSL.BatteryChemistry;
import BESS_DSL.BatteryRack;
import BESS_DSL.BatteryRackType;
import BESS_DSL.Connection;
import BESS_DSL.ConnectionType;
import BESS_DSL.CoolingType;
import BESS_DSL.Equipment;
import BESS_DSL.EquipmentType;
import BESS_DSL.HVAC;
import BESS_DSL.HVACType;
import BESS_DSL.Inverter;
import BESS_DSL.InverterType;
import com.google.common.collect.Iterables;
import java.io.ByteArrayInputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.xtend2.lib.StringConcatenation;
import org.eclipse.xtext.generator.AbstractGenerator;
import org.eclipse.xtext.generator.IFileSystemAccess2;
import org.eclipse.xtext.generator.IGeneratorContext;
import org.eclipse.xtext.xbase.lib.Exceptions;
import org.eclipse.xtext.xbase.lib.Functions.Function2;
import org.eclipse.xtext.xbase.lib.IterableExtensions;

@SuppressWarnings("all")
public class BESSGenerator extends AbstractGenerator {
  public EquipmentType getSpecification(final Equipment equipment) {
    EquipmentType _switchResult = null;
    boolean _matched = false;
    if (equipment instanceof BatteryRack) {
      _matched=true;
      _switchResult = ((BatteryRack)equipment).getType();
    }
    if (!_matched) {
      if (equipment instanceof BMS) {
        _matched=true;
        _switchResult = ((BMS)equipment).getType();
      }
    }
    if (!_matched) {
      if (equipment instanceof Inverter) {
        _matched=true;
        _switchResult = ((Inverter)equipment).getType();
      }
    }
    if (!_matched) {
      if (equipment instanceof HVAC) {
        _matched=true;
        _switchResult = ((HVAC)equipment).getType();
      }
    }
    if (!_matched) {
      _switchResult = null;
    }
    return _switchResult;
  }

  public String getManufacturer(final Equipment equipment) {
    final EquipmentType specification = this.getSpecification(equipment);
    if ((specification != null)) {
      return specification.getManufacturer();
    }
    return equipment.getManufacturer();
  }

  public String getModel(final Equipment equipment) {
    final EquipmentType specification = this.getSpecification(equipment);
    if ((specification != null)) {
      return specification.getModel();
    }
    return equipment.getModel();
  }

  public double getBatteryCapacity(final BatteryRack rack) {
    BatteryRackType _type = rack.getType();
    boolean _tripleNotEquals = (_type != null);
    if (_tripleNotEquals) {
      return rack.getType().getCapacityKWh();
    }
    return rack.getCapacityKWh();
  }

  public double getBatteryMinVoltage(final BatteryRack rack) {
    BatteryRackType _type = rack.getType();
    boolean _tripleNotEquals = (_type != null);
    if (_tripleNotEquals) {
      return rack.getType().getMinVoltage();
    }
    return rack.getMinVoltage();
  }

  public double getBatteryMaxVoltage(final BatteryRack rack) {
    BatteryRackType _type = rack.getType();
    boolean _tripleNotEquals = (_type != null);
    if (_tripleNotEquals) {
      return rack.getType().getMaxVoltage();
    }
    return rack.getMaxVoltage();
  }

  public BatteryChemistry getBatteryChemistry(final BatteryRack rack) {
    BatteryRackType _type = rack.getType();
    boolean _tripleNotEquals = (_type != null);
    if (_tripleNotEquals) {
      return rack.getType().getChemistry();
    }
    return rack.getChemistry();
  }

  public String getBMSProtocol(final BMS bms) {
    BMSType _type = bms.getType();
    boolean _tripleNotEquals = (_type != null);
    if (_tripleNotEquals) {
      return bms.getType().getProtocol();
    }
    return bms.getProtocol();
  }

  public double getInverterPower(final Inverter inverter) {
    InverterType _type = inverter.getType();
    boolean _tripleNotEquals = (_type != null);
    if (_tripleNotEquals) {
      return inverter.getType().getRatedPowerKW();
    }
    return inverter.getRatedPowerKW();
  }

  public double getInverterMinVoltage(final Inverter inverter) {
    InverterType _type = inverter.getType();
    boolean _tripleNotEquals = (_type != null);
    if (_tripleNotEquals) {
      return inverter.getType().getMinDCVoltage();
    }
    return inverter.getMinDCVoltage();
  }

  public double getInverterMaxVoltage(final Inverter inverter) {
    InverterType _type = inverter.getType();
    boolean _tripleNotEquals = (_type != null);
    if (_tripleNotEquals) {
      return inverter.getType().getMaxDCVoltage();
    }
    return inverter.getMaxDCVoltage();
  }

  public double getHVACCapacity(final HVAC hvac) {
    HVACType _type = hvac.getType();
    boolean _tripleNotEquals = (_type != null);
    if (_tripleNotEquals) {
      return hvac.getType().getCoolingCapacityKW();
    }
    return hvac.getCoolingCapacityKW();
  }

  public CoolingType getHVACCoolingType(final HVAC hvac) {
    HVACType _type = hvac.getType();
    boolean _tripleNotEquals = (_type != null);
    if (_tripleNotEquals) {
      return hvac.getType().getCoolingType();
    }
    return hvac.getCoolingType();
  }

  @Override
  public void doGenerate(final Resource resource, final IFileSystemAccess2 fsa, final IGeneratorContext context) {
    Iterable<BESSContainer> _filter = Iterables.<BESSContainer>filter(resource.getContents(), BESSContainer.class);
    for (final BESSContainer container : _filter) {
      {
        String _name = container.getName();
        String _plus = (_name + "_summary.txt");
        fsa.generateFile(_plus, 
          this.generateSummary(container));
        String _name_1 = container.getName();
        String _plus_1 = (_name_1 + ".json");
        fsa.generateFile(_plus_1, 
          this.generateJSON(container));
        final String diagram = this.generateDiagram(container).toString();
        String _name_2 = container.getName();
        String _plus_2 = (_name_2 + ".dot");
        fsa.generateFile(_plus_2, diagram);
        this.generateImage(container.getName(), diagram, fsa);
      }
    }
  }

  public CharSequence generateSummary(final BESSContainer container) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("BESS Container Summary");
    _builder.newLine();
    _builder.append("======================");
    _builder.newLine();
    _builder.newLine();
    _builder.append("Container: ");
    String _name = container.getName();
    _builder.append(_name);
    _builder.newLineIfNotEmpty();
    _builder.newLine();
    _builder.append("Total Equipment: ");
    int _size = container.getEquipment().size();
    _builder.append(_size);
    _builder.newLineIfNotEmpty();
    _builder.append("Battery Racks: ");
    int _size_1 = IterableExtensions.size(Iterables.<BatteryRack>filter(container.getEquipment(), BatteryRack.class));
    _builder.append(_size_1);
    _builder.newLineIfNotEmpty();
    _builder.append("BMS Units: ");
    int _size_2 = IterableExtensions.size(Iterables.<BMS>filter(container.getEquipment(), BMS.class));
    _builder.append(_size_2);
    _builder.newLineIfNotEmpty();
    _builder.append("Inverters: ");
    int _size_3 = IterableExtensions.size(Iterables.<Inverter>filter(container.getEquipment(), Inverter.class));
    _builder.append(_size_3);
    _builder.newLineIfNotEmpty();
    _builder.append("HVAC Units: ");
    int _size_4 = IterableExtensions.size(Iterables.<HVAC>filter(container.getEquipment(), HVAC.class));
    _builder.append(_size_4);
    _builder.newLineIfNotEmpty();
    _builder.append("Total Connections: ");
    int _size_5 = container.getConnections().size();
    _builder.append(_size_5);
    _builder.newLineIfNotEmpty();
    _builder.newLine();
    _builder.append("Total Battery Capacity: ");
    final Function2<Double, BatteryRack, Double> _function = (Double total, BatteryRack rack) -> {
      double _batteryCapacity = this.getBatteryCapacity(rack);
      return Double.valueOf(((total).doubleValue() + _batteryCapacity));
    };
    Double _fold = IterableExtensions.<BatteryRack, Double>fold(Iterables.<BatteryRack>filter(container.getEquipment(), BatteryRack.class), Double.valueOf(0.0), _function);
    _builder.append(_fold);
    _builder.append(" kWh");
    _builder.newLineIfNotEmpty();
    _builder.append("Total Inverter Power: ");
    final Function2<Double, Inverter, Double> _function_1 = (Double total, Inverter inverter) -> {
      double _inverterPower = this.getInverterPower(inverter);
      return Double.valueOf(((total).doubleValue() + _inverterPower));
    };
    Double _fold_1 = IterableExtensions.<Inverter, Double>fold(Iterables.<Inverter>filter(container.getEquipment(), Inverter.class), Double.valueOf(0.0), _function_1);
    _builder.append(_fold_1);
    _builder.append(" kW");
    _builder.newLineIfNotEmpty();
    _builder.append("Total Cooling Capacity: ");
    final Function2<Double, HVAC, Double> _function_2 = (Double total, HVAC hvac) -> {
      double _hVACCapacity = this.getHVACCapacity(hvac);
      return Double.valueOf(((total).doubleValue() + _hVACCapacity));
    };
    Double _fold_2 = IterableExtensions.<HVAC, Double>fold(Iterables.<HVAC>filter(container.getEquipment(), HVAC.class), Double.valueOf(0.0), _function_2);
    _builder.append(_fold_2);
    _builder.append(" kW");
    _builder.newLineIfNotEmpty();
    _builder.newLine();
    _builder.append("Equipment");
    _builder.newLine();
    _builder.append("=========");
    _builder.newLine();
    _builder.newLine();
    {
      EList<Equipment> _equipment = container.getEquipment();
      for(final Equipment equipment : _equipment) {
        _builder.append("ID: ");
        String _id = equipment.getId();
        _builder.append(_id);
        _builder.newLineIfNotEmpty();
        _builder.append("Type: ");
        String _name_1 = equipment.eClass().getName();
        _builder.append(_name_1);
        _builder.newLineIfNotEmpty();
        _builder.append("Manufacturer: ");
        String _manufacturer = this.getManufacturer(equipment);
        _builder.append(_manufacturer);
        _builder.newLineIfNotEmpty();
        _builder.append("Model: ");
        String _model = this.getModel(equipment);
        _builder.append(_model);
        _builder.newLineIfNotEmpty();
        {
          EquipmentType _specification = this.getSpecification(equipment);
          boolean _tripleNotEquals = (_specification != null);
          if (_tripleNotEquals) {
            _builder.append("Library Specification: ");
            String _name_2 = this.getSpecification(equipment).getName();
            _builder.append(_name_2);
            _builder.newLineIfNotEmpty();
          } else {
            _builder.append("Library Specification: Manually defined");
            _builder.newLine();
          }
        }
        _builder.newLine();
      }
    }
    _builder.newLine();
    _builder.append("Connections");
    _builder.newLine();
    _builder.append("===========");
    _builder.newLine();
    _builder.newLine();
    {
      EList<Connection> _connections = container.getConnections();
      for(final Connection connection : _connections) {
        _builder.append("ID: ");
        String _id_1 = connection.getId();
        _builder.append(_id_1);
        _builder.newLineIfNotEmpty();
        _builder.append("Type: ");
        ConnectionType _connectionType = connection.getConnectionType();
        _builder.append(_connectionType);
        _builder.newLineIfNotEmpty();
        _builder.append("Source: ");
        Equipment _source = connection.getSource();
        String _id_2 = null;
        if (_source!=null) {
          _id_2=_source.getId();
        }
        _builder.append(_id_2);
        _builder.newLineIfNotEmpty();
        _builder.append("Target: ");
        Equipment _target = connection.getTarget();
        String _id_3 = null;
        if (_target!=null) {
          _id_3=_target.getId();
        }
        _builder.append(_id_3);
        _builder.newLineIfNotEmpty();
        _builder.newLine();
      }
    }
    return _builder;
  }

  public CharSequence generateJSON(final BESSContainer container) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("{");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("\"container\": ");
    String _jsonString = this.jsonString(container.getName());
    _builder.append(_jsonString, "    ");
    _builder.append(",");
    _builder.newLineIfNotEmpty();
    _builder.append("    ");
    _builder.append("\"equipment\": [");
    _builder.newLine();
    {
      EList<Equipment> _equipment = container.getEquipment();
      boolean _hasElements = false;
      for(final Equipment equipment : _equipment) {
        if (!_hasElements) {
          _hasElements = true;
        } else {
          _builder.appendImmediate(",", "        ");
        }
        _builder.append("        ");
        CharSequence _equipmentJSON = this.equipmentJSON(equipment);
        _builder.append(_equipmentJSON, "        ");
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append("    ");
    _builder.append("],");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("\"connections\": [");
    _builder.newLine();
    {
      EList<Connection> _connections = container.getConnections();
      boolean _hasElements_1 = false;
      for(final Connection connection : _connections) {
        if (!_hasElements_1) {
          _hasElements_1 = true;
        } else {
          _builder.appendImmediate(",", "        ");
        }
        _builder.append("        ");
        CharSequence _connectionJSON = this.connectionJSON(connection);
        _builder.append(_connectionJSON, "        ");
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append("    ");
    _builder.append("]");
    _builder.newLine();
    _builder.append("}");
    _builder.newLine();
    return _builder;
  }

  public CharSequence equipmentJSON(final Equipment equipment) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("{");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("\"id\": ");
    String _jsonString = this.jsonString(equipment.getId());
    _builder.append(_jsonString, "    ");
    _builder.append(",");
    _builder.newLineIfNotEmpty();
    _builder.append("    ");
    _builder.append("\"manufacturer\": ");
    String _jsonString_1 = this.jsonString(this.getManufacturer(equipment));
    _builder.append(_jsonString_1, "    ");
    _builder.append(",");
    _builder.newLineIfNotEmpty();
    _builder.append("    ");
    _builder.append("\"model\": ");
    String _jsonString_2 = this.jsonString(this.getModel(equipment));
    _builder.append(_jsonString_2, "    ");
    _builder.append(",");
    _builder.newLineIfNotEmpty();
    _builder.append("    ");
    CharSequence _switchResult = null;
    boolean _matched = false;
    if (equipment instanceof BatteryRack) {
      _matched=true;
      StringConcatenation _builder_1 = new StringConcatenation();
      _builder_1.append("\"type\": \"BatteryRack\",");
      _builder_1.newLine();
      _builder_1.append("\"capacityKWh\": ");
      double _batteryCapacity = this.getBatteryCapacity(((BatteryRack)equipment));
      _builder_1.append(_batteryCapacity);
      _builder_1.append(",");
      _builder_1.newLineIfNotEmpty();
      _builder_1.append("\"minVoltage\": ");
      double _batteryMinVoltage = this.getBatteryMinVoltage(((BatteryRack)equipment));
      _builder_1.append(_batteryMinVoltage);
      _builder_1.append(",");
      _builder_1.newLineIfNotEmpty();
      _builder_1.append("\"maxVoltage\": ");
      double _batteryMaxVoltage = this.getBatteryMaxVoltage(((BatteryRack)equipment));
      _builder_1.append(_batteryMaxVoltage);
      _builder_1.append(",");
      _builder_1.newLineIfNotEmpty();
      _builder_1.append("\"chemistry\": ");
      String _jsonString_3 = this.jsonString(this.getBatteryChemistry(((BatteryRack)equipment)).toString());
      _builder_1.append(_jsonString_3);
      _builder_1.append(",");
      _builder_1.newLineIfNotEmpty();
      _builder_1.append("\"bms\": ");
      BMS _bms = ((BatteryRack)equipment).getBms();
      String _id = null;
      if (_bms!=null) {
        _id=_bms.getId();
      }
      String _jsonString_4 = this.jsonString(_id);
      _builder_1.append(_jsonString_4);
      _builder_1.newLineIfNotEmpty();
      _switchResult = _builder_1;
    }
    if (!_matched) {
      if (equipment instanceof BMS) {
        _matched=true;
        StringConcatenation _builder_1 = new StringConcatenation();
        _builder_1.append("\"type\": \"BMS\",");
        _builder_1.newLine();
        _builder_1.append("\"protocol\": ");
        String _jsonString_3 = this.jsonString(this.getBMSProtocol(((BMS)equipment)));
        _builder_1.append(_jsonString_3);
        _builder_1.newLineIfNotEmpty();
        _switchResult = _builder_1;
      }
    }
    if (!_matched) {
      if (equipment instanceof Inverter) {
        _matched=true;
        StringConcatenation _builder_1 = new StringConcatenation();
        _builder_1.append("\"type\": \"Inverter\",");
        _builder_1.newLine();
        _builder_1.append("\"ratedPowerKW\": ");
        double _inverterPower = this.getInverterPower(((Inverter)equipment));
        _builder_1.append(_inverterPower);
        _builder_1.append(",");
        _builder_1.newLineIfNotEmpty();
        _builder_1.append("\"minDCVoltage\": ");
        double _inverterMinVoltage = this.getInverterMinVoltage(((Inverter)equipment));
        _builder_1.append(_inverterMinVoltage);
        _builder_1.append(",");
        _builder_1.newLineIfNotEmpty();
        _builder_1.append("\"maxDCVoltage\": ");
        double _inverterMaxVoltage = this.getInverterMaxVoltage(((Inverter)equipment));
        _builder_1.append(_inverterMaxVoltage);
        _builder_1.newLineIfNotEmpty();
        _switchResult = _builder_1;
      }
    }
    if (!_matched) {
      if (equipment instanceof HVAC) {
        _matched=true;
        StringConcatenation _builder_1 = new StringConcatenation();
        _builder_1.append("\"type\": \"HVAC\",");
        _builder_1.newLine();
        _builder_1.append("\"coolingCapacityKW\": ");
        double _hVACCapacity = this.getHVACCapacity(((HVAC)equipment));
        _builder_1.append(_hVACCapacity);
        _builder_1.append(",");
        _builder_1.newLineIfNotEmpty();
        _builder_1.append("\"coolingType\": ");
        String _jsonString_3 = this.jsonString(this.getHVACCoolingType(((HVAC)equipment)).toString());
        _builder_1.append(_jsonString_3);
        _builder_1.newLineIfNotEmpty();
        _switchResult = _builder_1;
      }
    }
    if (!_matched) {
      StringConcatenation _builder_1 = new StringConcatenation();
      _builder_1.append("\"type\": \"Unknown\"");
      _builder_1.newLine();
      _switchResult = _builder_1;
    }
    _builder.append(_switchResult, "    ");
    _builder.newLineIfNotEmpty();
    _builder.append("}");
    _builder.newLine();
    return _builder;
  }

  public CharSequence connectionJSON(final Connection connection) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("{");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("\"id\": ");
    String _jsonString = this.jsonString(connection.getId());
    _builder.append(_jsonString, "    ");
    _builder.append(",");
    _builder.newLineIfNotEmpty();
    _builder.append("    ");
    _builder.append("\"connectionType\": ");
    String _jsonString_1 = this.jsonString(connection.getConnectionType().toString());
    _builder.append(_jsonString_1, "    ");
    _builder.append(",");
    _builder.newLineIfNotEmpty();
    _builder.append("    ");
    _builder.append("\"source\": ");
    Equipment _source = connection.getSource();
    String _id = null;
    if (_source!=null) {
      _id=_source.getId();
    }
    String _jsonString_2 = this.jsonString(_id);
    _builder.append(_jsonString_2, "    ");
    _builder.append(",");
    _builder.newLineIfNotEmpty();
    _builder.append("    ");
    _builder.append("\"target\": ");
    Equipment _target = connection.getTarget();
    String _id_1 = null;
    if (_target!=null) {
      _id_1=_target.getId();
    }
    String _jsonString_3 = this.jsonString(_id_1);
    _builder.append(_jsonString_3, "    ");
    _builder.newLineIfNotEmpty();
    _builder.append("}");
    _builder.newLine();
    return _builder;
  }

  public String jsonString(final String value) {
    if ((value == null)) {
      return "null";
    }
    final StringBuilder result = new StringBuilder();
    result.append("\"");
    char[] _charArray = value.toCharArray();
    for (final char c : _charArray) {
      if ((Objects.equals(Character.valueOf(c), "\"") || Objects.equals(Character.valueOf(c), "\\"))) {
        result.append("\\").append(c);
      } else {
        if ((c < 32)) {
          result.append(
            String.format("\\u%04x", Integer.valueOf(((int) c))));
        } else {
          result.append(c);
        }
      }
    }
    result.append("\"");
    return result.toString();
  }

  public CharSequence generateDiagram(final BESSContainer container) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("digraph BESS {");
    _builder.newLine();
    _builder.newLine();
    _builder.append("    ");
    _builder.append("graph [");
    _builder.newLine();
    _builder.append("        ");
    _builder.append("label=");
    String _dotString = this.dotString(container.getName());
    _builder.append(_dotString, "        ");
    _builder.append(",");
    _builder.newLineIfNotEmpty();
    _builder.append("        ");
    _builder.append("labelloc=\"t\",");
    _builder.newLine();
    _builder.append("        ");
    _builder.append("fontsize=22,");
    _builder.newLine();
    _builder.append("        ");
    _builder.append("fontname=\"Arial\",");
    _builder.newLine();
    _builder.append("        ");
    _builder.append("rankdir=LR,");
    _builder.newLine();
    _builder.append("        ");
    _builder.append("bgcolor=\"white\",");
    _builder.newLine();
    _builder.append("        ");
    _builder.append("pad=0.4");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("];");
    _builder.newLine();
    _builder.newLine();
    _builder.append("    ");
    _builder.append("node [");
    _builder.newLine();
    _builder.append("        ");
    _builder.append("shape=box,");
    _builder.newLine();
    _builder.append("        ");
    _builder.append("style=\"rounded,filled\",");
    _builder.newLine();
    _builder.append("        ");
    _builder.append("fontname=\"Arial\",");
    _builder.newLine();
    _builder.append("        ");
    _builder.append("fontsize=12,");
    _builder.newLine();
    _builder.append("        ");
    _builder.append("margin=0.2");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("];");
    _builder.newLine();
    _builder.newLine();
    _builder.append("    ");
    _builder.append("edge [");
    _builder.newLine();
    _builder.append("        ");
    _builder.append("fontname=\"Arial\",");
    _builder.newLine();
    _builder.append("        ");
    _builder.append("fontsize=10,");
    _builder.newLine();
    _builder.append("        ");
    _builder.append("penwidth=2");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("];");
    _builder.newLine();
    _builder.newLine();
    {
      EList<Equipment> _equipment = container.getEquipment();
      for(final Equipment equipment : _equipment) {
        _builder.newLine();
        _builder.append("    ");
        String _dotString_1 = this.dotString(equipment.getId());
        _builder.append(_dotString_1, "    ");
        _builder.append(" [");
        _builder.newLineIfNotEmpty();
        _builder.append("    ");
        _builder.append("    ");
        _builder.append("label=");
        String _dotString_2 = this.dotString(this.equipmentLabel(equipment));
        _builder.append(_dotString_2, "        ");
        _builder.append(",");
        _builder.newLineIfNotEmpty();
        _builder.append("    ");
        _builder.append("    ");
        _builder.append("fillcolor=\"");
        String _equipmentColor = this.equipmentColor(equipment);
        _builder.append(_equipmentColor, "        ");
        _builder.append("\"");
        _builder.newLineIfNotEmpty();
        _builder.append("    ");
        _builder.append("];");
        _builder.newLine();
        _builder.newLine();
      }
    }
    _builder.newLine();
    {
      EList<Connection> _connections = container.getConnections();
      for(final Connection connection : _connections) {
        _builder.newLine();
        _builder.append("    ");
        String _dotString_3 = this.dotString(connection.getSource().getId());
        _builder.append(_dotString_3, "    ");
        _builder.append(" -> ");
        String _dotString_4 = this.dotString(connection.getTarget().getId());
        _builder.append(_dotString_4, "    ");
        _builder.append(" [");
        _builder.newLineIfNotEmpty();
        _builder.append("    ");
        _builder.append("    ");
        _builder.append("label=\"");
        ConnectionType _connectionType = connection.getConnectionType();
        _builder.append(_connectionType, "        ");
        _builder.append("\",");
        _builder.newLineIfNotEmpty();
        _builder.append("    ");
        _builder.append("    ");
        _builder.append("color=\"");
        String _connectionColor = this.connectionColor(connection);
        _builder.append(_connectionColor, "        ");
        _builder.append("\",");
        _builder.newLineIfNotEmpty();
        _builder.append("    ");
        _builder.append("    ");
        _builder.append("dir=none");
        _builder.newLine();
        _builder.append("    ");
        _builder.append("];");
        _builder.newLine();
        _builder.newLine();
      }
    }
    _builder.newLine();
    {
      Iterable<BatteryRack> _filter = Iterables.<BatteryRack>filter(container.getEquipment(), BatteryRack.class);
      for(final BatteryRack rack : _filter) {
        _builder.newLine();
        {
          BMS _bms = rack.getBms();
          boolean _tripleNotEquals = (_bms != null);
          if (_tripleNotEquals) {
            _builder.newLine();
            _builder.append("    ");
            String _dotString_5 = this.dotString(rack.getId());
            _builder.append(_dotString_5, "    ");
            _builder.append(" -> ");
            String _dotString_6 = this.dotString(rack.getBms().getId());
            _builder.append(_dotString_6, "    ");
            _builder.append(" [");
            _builder.newLineIfNotEmpty();
            _builder.append("    ");
            _builder.append("    ");
            _builder.append("label=\"BMS\",");
            _builder.newLine();
            _builder.append("    ");
            _builder.append("    ");
            _builder.append("style=dashed,");
            _builder.newLine();
            _builder.append("    ");
            _builder.append("    ");
            _builder.append("color=\"gray\",");
            _builder.newLine();
            _builder.append("    ");
            _builder.append("    ");
            _builder.append("dir=none");
            _builder.newLine();
            _builder.append("    ");
            _builder.append("];");
            _builder.newLine();
            _builder.newLine();
          }
        }
        _builder.newLine();
      }
    }
    _builder.append("}");
    _builder.newLine();
    return _builder;
  }

  public String equipmentLabel(final Equipment equipment) {
    String _switchResult = null;
    boolean _matched = false;
    if (equipment instanceof BatteryRack) {
      _matched=true;
      String _id = ((BatteryRack)equipment).getId();
      String _plus = (_id + "\nBattery Rack\n");
      double _batteryCapacity = this.getBatteryCapacity(((BatteryRack)equipment));
      String _plus_1 = (_plus + Double.valueOf(_batteryCapacity));
      String _plus_2 = (_plus_1 + " kWh\n");
      BatteryChemistry _batteryChemistry = this.getBatteryChemistry(((BatteryRack)equipment));
      String _plus_3 = (_plus_2 + _batteryChemistry);
      String _plus_4 = (_plus_3 + "\n");
      double _batteryMinVoltage = this.getBatteryMinVoltage(((BatteryRack)equipment));
      String _plus_5 = (_plus_4 + Double.valueOf(_batteryMinVoltage));
      String _plus_6 = (_plus_5 + " - ");
      double _batteryMaxVoltage = this.getBatteryMaxVoltage(((BatteryRack)equipment));
      String _plus_7 = (_plus_6 + Double.valueOf(_batteryMaxVoltage));
      _switchResult = (_plus_7 + " V");
    }
    if (!_matched) {
      if (equipment instanceof BMS) {
        _matched=true;
        String _id = ((BMS)equipment).getId();
        String _plus = (_id + "\nBMS\n");
        String _bMSProtocol = this.getBMSProtocol(((BMS)equipment));
        _switchResult = (_plus + _bMSProtocol);
      }
    }
    if (!_matched) {
      if (equipment instanceof Inverter) {
        _matched=true;
        String _id = ((Inverter)equipment).getId();
        String _plus = (_id + "\nInverter\n");
        String _manufacturer = this.getManufacturer(equipment);
        String _plus_1 = (_plus + _manufacturer);
        String _plus_2 = (_plus_1 + " ");
        String _model = this.getModel(equipment);
        String _plus_3 = (_plus_2 + _model);
        String _plus_4 = (_plus_3 + "\n");
        double _inverterPower = this.getInverterPower(((Inverter)equipment));
        String _plus_5 = (_plus_4 + Double.valueOf(_inverterPower));
        _switchResult = (_plus_5 + " kW");
      }
    }
    if (!_matched) {
      if (equipment instanceof HVAC) {
        _matched=true;
        String _id = ((HVAC)equipment).getId();
        String _plus = (_id + "\nHVAC\n");
        double _hVACCapacity = this.getHVACCapacity(((HVAC)equipment));
        String _plus_1 = (_plus + Double.valueOf(_hVACCapacity));
        String _plus_2 = (_plus_1 + " kW\n");
        CoolingType _hVACCoolingType = this.getHVACCoolingType(((HVAC)equipment));
        _switchResult = (_plus_2 + _hVACCoolingType);
      }
    }
    if (!_matched) {
      _switchResult = equipment.getId();
    }
    return _switchResult;
  }

  public String equipmentColor(final Equipment equipment) {
    String _switchResult = null;
    boolean _matched = false;
    if (equipment instanceof BatteryRack) {
      _matched=true;
      _switchResult = "#BBF7D0";
    }
    if (!_matched) {
      if (equipment instanceof BMS) {
        _matched=true;
        _switchResult = "#E9D5FF";
      }
    }
    if (!_matched) {
      if (equipment instanceof Inverter) {
        _matched=true;
        _switchResult = "#BFDBFE";
      }
    }
    if (!_matched) {
      if (equipment instanceof HVAC) {
        _matched=true;
        _switchResult = "#CFFAFE";
      }
    }
    if (!_matched) {
      _switchResult = "#E5E7EB";
    }
    return _switchResult;
  }

  public String connectionColor(final Connection connection) {
    String _switchResult = null;
    String _string = connection.getConnectionType().toString();
    if (_string != null) {
      switch (_string) {
        case "DC":
          _switchResult = "#DC2626";
          break;
        case "AC":
          _switchResult = "#2563EB";
          break;
        case "COMMUNICATION":
          _switchResult = "#9333EA";
          break;
        case "CONTROL":
          _switchResult = "#EA580C";
          break;
        default:
          _switchResult = "#6B7280";
          break;
      }
    } else {
      _switchResult = "#6B7280";
    }
    return _switchResult;
  }

  public String dotString(final String value) {
    if ((value == null)) {
      return "\"\"";
    }
    String _replace = value.replace("\\", "\\\\").replace("\"", "\\\"").replace("\r", "").replace("\n", "\\n");
    String _plus = ("\"" + _replace);
    return (_plus + "\"");
  }

  public void generateImage(final String name, final String diagram, final IFileSystemAccess2 fsa) {
    try {
      final Process process = new ProcessBuilder("dot", "-Tpng").redirectError(ProcessBuilder.Redirect.INHERIT).start();
      final OutputStream input = process.getOutputStream();
      try {
        input.write(
          diagram.getBytes(StandardCharsets.UTF_8));
      } finally {
        input.close();
      }
      final byte[] image = process.getInputStream().readAllBytes();
      final int exitCode = process.waitFor();
      if ((exitCode == 0)) {
        ByteArrayInputStream _byteArrayInputStream = new ByteArrayInputStream(image);
        fsa.generateFile(
          (name + ".png"), _byteArrayInputStream);
      } else {
        System.err.println(
          ("Graphviz failed with exit code: " + Integer.valueOf(exitCode)));
      }
    } catch (final Throwable _t) {
      if (_t instanceof Exception) {
        final Exception e = (Exception)_t;
        String _message = e.getMessage();
        String _plus = ("Image generation failed: " + _message);
        System.err.println(_plus);
      } else {
        throw Exceptions.sneakyThrow(_t);
      }
    }
  }
}
