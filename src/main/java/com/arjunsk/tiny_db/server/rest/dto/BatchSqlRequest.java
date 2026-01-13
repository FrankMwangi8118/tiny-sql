package com.arjunsk.tiny_db.server.rest.dto;

import java.util.List;

/**
 * Request DTO for batch SQL statement execution.
 *
 * @author Frank Mwangi
 */
public class BatchSqlRequest {
    private List<String> statements;

    public BatchSqlRequest() {
    }

    public BatchSqlRequest(List<String> statements) {
        this.statements = statements;
    }

    public List<String> getStatements() {
        return statements;
    }

    public void setStatements(List<String> statements) {
        this.statements = statements;
    }
}
