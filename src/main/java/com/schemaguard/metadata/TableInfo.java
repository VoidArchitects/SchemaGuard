package com.schemaguard.metadata;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class TableInfo {
    private final String schemaName;
    private final String tableName;
    private final String objectType;
    private final List<ColumnInfo> columns = new ArrayList<>();
    private final List<ConstraintInfo> constraints = new ArrayList<>();
    private final List<IndexInfo> indexes = new ArrayList<>();
    
    public TableInfo(
        String schemaName, 
        String tableName, 
        String objectType
    ){
        this.schemaName = schemaName;
        this.tableName = tableName;
        this.objectType = objectType;
    }

    public String getSchemaName() {
        return schemaName;
    }

    public String getTableName() {
        return tableName;
    }

    public String getObjectType() {
        return objectType;
    }

    public List<ConstraintInfo> getConstraints() {
        return Collections.unmodifiableList(constraints);
    }

    public List<IndexInfo> getIndexes() {
        return Collections.unmodifiableList(indexes);
    }

    public List<ColumnInfo> getColumns(){
        return Collections.unmodifiableList(columns);
    }

    public void addColumn(ColumnInfo column){
        if(column == null) return;
        if(columns.contains(column)) return;
        columns.add(column);
    }

    public void addConstraint(ConstraintInfo constraint) {
        if (constraint == null) return;
        if (constraints.contains(constraint)) return;
        constraints.add(constraint);
    }

    public void addIndex(IndexInfo index) {
        if (index == null) return;
        if (indexes.contains(index)) return;
        indexes.add(index);
    }

    @Override
    public boolean equals(Object obj) {
        TableInfo other = (TableInfo) obj;
        if (this == obj) {
            return true;
        }

        if(obj == null || getClass() != obj.getClass()) return false;

        return Objects.equals(schemaName, other.schemaName)
        && Objects.equals(tableName, other.tableName)
        && Objects.equals(objectType, other.objectType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(schemaName, tableName, objectType);
    }
}
