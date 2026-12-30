
package com.schemaguard.metadata;

import java.util.Objects;

public class IndexInfo {

    private final String schemaName;
    private final String tableName;
    private final String indexName;
    private final String definition;

    public IndexInfo(
            String schemaName,
            String tableName,
            String indexName,
            String definition
    ) {
        this.schemaName = schemaName;
        this.tableName = tableName;
        this.indexName = indexName;
        this.definition = definition;
    }

    public String getSchemaName() {
        return schemaName;
    }

    public String getTableName() {
        return tableName;
    }

    public String getIndexName() {
        return indexName;
    }

    public String getDefinition() {
        return definition;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        IndexInfo other = (IndexInfo) obj;

        return Objects.equals(schemaName, other.schemaName)
                && Objects.equals(tableName, other.tableName)
                && Objects.equals(indexName, other.indexName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(schemaName, tableName, indexName);
    }
}
