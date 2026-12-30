package com.schemaguard.metadata;

import java.util.Objects;

public class ColumnInfo {
    private final String columnName;
    private final String dataType;
    private final Boolean isNullable;
    private final Integer ordinalPosition;

    public ColumnInfo(String columnName,
        String dataType,
        Boolean isNullable,
        Integer ordinalPosition
    ){
        this.columnName = columnName;
        this.dataType = dataType;
        this.isNullable = isNullable;
        this.ordinalPosition = ordinalPosition;
    }

    public String getColumnName() {
        return columnName;
    }

    public String getDataType() {
        return dataType;
    }

    public boolean isNullable() {
        return isNullable;
    }

    public int getOrdinalPosition() {
        return ordinalPosition;
    }

    @Override
    public boolean equals(Object obj){
        if(this == obj) return true;
        if(obj == null || getClass() != obj.getClass()) return false;
        ColumnInfo col = (ColumnInfo) obj;

        return Objects.equals(col.columnName , columnName);
    }

    @Override
    public int hashCode(){
        return Objects.hash(columnName);
    }
}
