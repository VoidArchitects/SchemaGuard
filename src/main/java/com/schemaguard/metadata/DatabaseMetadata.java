package com.schemaguard.metadata;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DatabaseMetadata {
    private final List<TableInfo> tables = new ArrayList<>();

    public void addTable(TableInfo table) {
        if(table == null || tables.contains(table)) return;
        tables.add(table);
    }

    public List<TableInfo> getTables() {
        return Collections.unmodifiableList(tables);
    }
}
