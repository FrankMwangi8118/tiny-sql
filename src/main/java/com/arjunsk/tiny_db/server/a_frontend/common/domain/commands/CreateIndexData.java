package com.arjunsk.tiny_db.server.a_frontend.common.domain.commands;

import lombok.ToString;

/**
 * The parser for the <i>create index</i> statement.
 *
 * @author Frank Mwangi
 */
@ToString
public class CreateIndexData {
    private String idxname, tblname, fldname;

    /**
     * Saves the table and field names of the specified index.
 * @author Frank Mwangi
     */
    public CreateIndexData(String idxname, String tblname, String fldname) {
        this.idxname = idxname;
        this.tblname = tblname;
        this.fldname = fldname;
    }

    /**
     * Returns the name of the index.
     *
     * @return the name of the index
 * @author Frank Mwangi
     */
    public String indexName() {
        return idxname;
    }

    /**
     * Returns the name of the indexed table.
     *
     * @return the name of the indexed table
 * @author Frank Mwangi
     */
    public String tableName() {
        return tblname;
    }

    /**
     * Returns the name of the indexed field.
     *
     * @return the name of the indexed field
 * @author Frank Mwangi
     */
    public String fieldName() {
        return fldname;
    }
}
