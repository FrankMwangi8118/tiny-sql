package com.arjunsk.tiny_db.server.rest.dto;

/**
 * Request DTO for single SQL statement execution.
 *
 * @author Frank Mwangi
 */
public class SqlRequest {
    private String sql;

    public SqlRequest() {
    }

    public SqlRequest(String sql) {
        this.sql = sql;
    }

    public String getSql() {
        return sql;
    }

    public void setSql(String sql) {
        this.sql = sql;
    }
}
