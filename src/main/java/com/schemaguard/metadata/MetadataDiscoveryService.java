package com.schemaguard.metadata;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class MetadataDiscoveryService {

    private final JdbcTemplate jdbcTemplate;

    private static final String TABLE_DISCOVERY_SQL = """
        SELECT
            schemaname AS table_schema,
            tablename AS table_name,
            'BASE TABLE' AS table_type
            FROM pg_catalog.pg_tables
            WHERE schemaname NOT IN ('pg_catalog', 'information_schema')
            ORDER BY schemaname, tablename
            """;

    private static final String COLUMN_DISCOVERY_SQL = """
        SELECT
            n.nspname AS table_schema,
            c.relname AS table_name,
            a.attname AS column_name,
            format_type(a.atttypid, a.atttypmod) AS data_type,
            NOT a.attnotnull AS is_nullable,
            a.attnum AS ordinal_position
        FROM pg_catalog.pg_attribute a
        JOIN pg_catalog.pg_class c
            ON a.attrelid = c.oid
        JOIN pg_catalog.pg_namespace n
            ON c.relnamespace = n.oid
        WHERE a.attnum > 0
            AND NOT a.attisdropped
            AND c.relkind IN ('r', 'p')
            AND n.nspname NOT IN ('pg_catalog', 'information_schema')
        ORDER BY n.nspname, c.relname, a.attnum
        """;

    private static final String CONSTRAINT_DISCOVERY_SQL = """
        SELECT
            n.nspname AS table_schema,
            t.relname AS table_name,
            con.conname AS constraint_name,
            con.contype AS constraint_type,
            pg_get_constraintdef(con.oid) AS definition
        FROM pg_catalog.pg_constraint con
        JOIN pg_catalog.pg_class t
            ON con.conrelid = t.oid
        JOIN pg_catalog.pg_namespace n
            ON t.relnamespace = n.oid
        WHERE n.nspname NOT IN ('pg_catalog', 'information_schema')
        ORDER BY n.nspname, t.relname, con.conname
        """;

    private static final String INDEX_DISCOVERY_SQL = """
        SELECT
            schemaname AS table_schema,
            tablename AS table_name,
            indexname AS index_name,
            indexdef AS definition
        FROM pg_catalog.pg_indexes
        WHERE schemaname NOT IN ('pg_catalog', 'information_schema')
        ORDER BY schemaname, tablename, indexname
        """;
    

    public MetadataDiscoveryService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public DatabaseMetadata discoverTables() {
        DatabaseMetadata metadata = new DatabaseMetadata();

        List<TableInfo> tables = jdbcTemplate.query(
            TABLE_DISCOVERY_SQL,
            (rs, rowNum) -> new TableInfo(
                rs.getString("table_schema"),
                rs.getString("table_name"),
                rs.getString("table_type")
            )
        );

        for (TableInfo table : tables) {
            metadata.addTable(table);
        }

        List<DiscoveredColumn> columns = jdbcTemplate.query(
            COLUMN_DISCOVERY_SQL,
            (rs, rowNum) -> new DiscoveredColumn(
                rs.getString("table_schema"),
                rs.getString("table_name"),
                new ColumnInfo(
                    rs.getString("column_name"),
                    rs.getString("data_type"),
                    rs.getBoolean("is_nullable"),
                    rs.getInt("ordinal_position")
                )
            )
        );

        for (DiscoveredColumn discovered : columns) {
            for (TableInfo table : metadata.getTables()) {

                if (table.getSchemaName().equals(discovered.schemaName())
                        && table.getTableName().equals(discovered.tableName())) {

                    table.addColumn(discovered.column());
                    break;
                }
            }
        }

        List<ConstraintInfo> constraints = jdbcTemplate.query(
            CONSTRAINT_DISCOVERY_SQL,
            (rs, rowNum) -> new ConstraintInfo(
                rs.getString("table_schema"),
                rs.getString("table_name"),
                rs.getString("constraint_name"),
                rs.getString("constraint_type"),
                rs.getString("definition")
            )
        );

        for (ConstraintInfo discovered : constraints) {
            for (TableInfo table : metadata.getTables()) {

                if (table.getSchemaName().equals(discovered.getSchemaName())
                        && table.getTableName().equals(discovered.getTableName())) {

                    table.addConstraint(discovered);
                    break;
                }
            }
        }

        List<IndexInfo> indexes = jdbcTemplate.query(
                INDEX_DISCOVERY_SQL,
                (rs, rowNum) -> new IndexInfo(
                        rs.getString("table_schema"),
                        rs.getString("table_name"),
                        rs.getString("index_name"),
                        rs.getString("definition")
                )
        );

        for (IndexInfo discovered : indexes) {
            for (TableInfo table : metadata.getTables()) {
                if (table.getSchemaName().equals(discovered.getSchemaName())
                        && table.getTableName().equals(discovered.getTableName())) {
                    table.addIndex(discovered);
                    break;
                }
            }
        }
        return metadata;
    }

    private record DiscoveredColumn(
        String schemaName,
        String tableName,
        ColumnInfo column
    ) {}
}