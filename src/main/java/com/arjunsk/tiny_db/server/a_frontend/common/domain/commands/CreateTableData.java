package com.arjunsk.tiny_db.server.a_frontend.common.domain.commands;

import com.arjunsk.tiny_db.server.b_query_engine.common.catalog.table.TableDefinition;
import lombok.ToString;

/**
 * Data for the SQL <i>create table</i> statement.
 *
 * @author Frank Mwangi
 */
@ToString
public class CreateTableData {
    private String tblname;
    private TableDefinition sch;

    /**
     * Saves the table name and schema.
 * @author Frank Mwangi
     */
    public CreateTableData(String tblname, TableDefinition sch) {
        this.tblname = tblname;
        this.sch = sch;
    }

    /**
     * Returns the name of the new table.
     *
     * @return the name of the new table
 * @author Frank Mwangi
     */
    public String tableName() {
        return tblname;
    }

    /**
     * Returns the schema of the new table.
     *
     * @return the schema of the new table
 * @author Frank Mwangi
     */
    public TableDefinition newSchema() {
        return sch;
    }
}

