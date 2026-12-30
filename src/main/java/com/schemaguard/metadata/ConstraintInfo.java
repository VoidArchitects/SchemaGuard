
package com.schemaguard.metadata;

import java.util.Objects;

public class ConstraintInfo {

    private final String schemaName;
    private final String tableName;
    private final String constraintName;
    private final String constraintType;
    private final String definition;

    public ConstraintInfo(
            String schemaName,
            String tableName,
            String constraintName,
            String constraintType,
            String definition
    ) {
        this.schemaName = schemaName;
        this.tableName = tableName;
        this.constraintName = constraintName;
        this.constraintType = constraintType;
        this.definition = definition;
    }

    public String getSchemaName() {
        return schemaName;
    }

    public String getTableName() {
        return tableName;
    }

    public String getConstraintName() {
        return constraintName;
    }

    public String getConstraintType() {
        return constraintType;
    }

    public String getDefinition() {
        return definition;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        ConstraintInfo other = (ConstraintInfo) obj;

        return Objects.equals(schemaName, other.schemaName)
                && Objects.equals(tableName, other.tableName)
                && Objects.equals(constraintName, other.constraintName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(schemaName, tableName, constraintName);
    }
}
