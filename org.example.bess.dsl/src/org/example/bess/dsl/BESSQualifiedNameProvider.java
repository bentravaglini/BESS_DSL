package org.example.bess.dsl;

import org.eclipse.xtext.naming.DefaultDeclarativeQualifiedNameProvider;
import org.eclipse.xtext.naming.QualifiedName;

import BESS_DSL.Equipment;
import BESS_DSL.Connection;
import BESS_DSL.EquipmentType;

public class BESSQualifiedNameProvider
        extends DefaultDeclarativeQualifiedNameProvider {

    public QualifiedName qualifiedName(Equipment equipment) {
        if (equipment.getId() == null) {
            return null;
        }

        return QualifiedName.create(equipment.getId());
    }

    public QualifiedName qualifiedName(Connection connection) {
        if (connection.getId() == null) {
            return null;
        }

        return QualifiedName.create(connection.getId());
    }

    public QualifiedName qualifiedName(EquipmentType equipmentType) {
        if (equipmentType.getName() == null) {
            return null;
        }

        return QualifiedName.create(equipmentType.getName());
    }
}