
package org.example.bess.dsl;

import org.eclipse.xtext.naming.DefaultDeclarativeQualifiedNameProvider;
import org.eclipse.xtext.naming.QualifiedName;

import BESS_DSL.Equipment;
import BESS_DSL.Connection;

public class BESSQualifiedNameProvider
        extends DefaultDeclarativeQualifiedNameProvider {

    public QualifiedName qualifiedName(Equipment equipment) {
        return QualifiedName.create(equipment.getId());
    }

    public QualifiedName qualifiedName(Connection connection) {
        return QualifiedName.create(connection.getId());
    }
}
