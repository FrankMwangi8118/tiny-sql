package com.arjunsk.tiny_db.controller;

import com.arjunsk.tiny_db.server.b_query_engine.IQueryEngine;
import com.arjunsk.tiny_db.server.b_query_engine.common.dto.TableDto;
import com.arjunsk.tiny_db.server.b_query_engine.impl.basic.BasicQueryEngine;
import com.arjunsk.tiny_db.server.e_error_engine.ErrorEngine;
import com.arjunsk.tiny_db.server.e_error_engine.dto.ErrorResponse;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Controller/Middleware layer that allows external services to execute SQL
 * operations
 * programmatically on TinyDB without requiring TCP connections or CLI
 * interaction.
 * 
 * This controller provides a clean API for:
 * - Executing single SQL queries (SELECT)
 * - Executing single SQL updates (INSERT, UPDATE, DELETE, CREATE, etc.)
 * - Executing batch SQL scripts (multiple statements)
 * 
 * Each controller instance manages its own database connection and is
 * independent
 * of the CLI implementation.
 *
 * @author Frank Mwangi
 */
public class SqlScriptController {

    private final IQueryEngine queryEngine;
    private final ErrorEngine errorEngine;
    private final String dbDirectory;

    /**
     * Initialize the SQL Script Controller with a database directory.
     *
     * @param dbDirectory The directory path where the database files are stored
 * @author Frank Mwangi
     */
    public SqlScriptController(String dbDirectory) {
        this.dbDirectory = dbDirectory;
        this.queryEngine = new BasicQueryEngine(dbDirectory);
        this.errorEngine = new ErrorEngine();
    }

    /**
     * Execute a single SQL query (SELECT statement).
     * 
     * @param sql The SQL query to execute
     * @return TableDto containing the query results with column names and row
     *         values
     * @throws RuntimeException if the SQL execution fails
 * @author Frank Mwangi
     */
    public TableDto executeQuery(String sql) {
        try {
            return queryEngine.doQuery(sql);
        } catch (Exception e) {
            ErrorResponse errorResponse = errorEngine.handle(e);
            throw new RuntimeException("Query execution failed: " + errorResponse.message, e);
        }
    }

    /**
     * Execute a single SQL update statement (INSERT, UPDATE, DELETE, CREATE, etc.).
     * 
     * @param sql The SQL update statement to execute
     * @return TableDto containing a message with the number of rows affected
     * @throws RuntimeException if the SQL execution fails
 * @author Frank Mwangi
     */
    public TableDto executeUpdate(String sql) {
        try {
            return queryEngine.doUpdate(sql);
        } catch (Exception e) {
            ErrorResponse errorResponse = errorEngine.handle(e);
            throw new RuntimeException("Update execution failed: " + errorResponse.message, e);
        }
    }

    /**
     * Execute multiple SQL statements as a batch.
     * Each statement is executed in its own transaction.
     * If any statement fails, execution stops and returns results up to that point.
     * 
     * @param sqlStatements Variable number of SQL statements to execute
     * @return List of TableDto results, one for each successfully executed
     *         statement
 * @author Frank Mwangi
     */
    public List<TableDto> executeBatch(String... sqlStatements) {
        return executeBatch(Arrays.asList(sqlStatements));
    }

    /**
     * Execute multiple SQL statements as a batch.
     * Each statement is executed in its own transaction.
     * If any statement fails, execution stops and returns results up to that point.
     * 
     * @param sqlStatements List of SQL statements to execute
     * @return List of TableDto results, one for each successfully executed
     *         statement
 * @author Frank Mwangi
     */
    public List<TableDto> executeBatch(List<String> sqlStatements) {
        List<TableDto> results = new ArrayList<>();

        for (String sql : sqlStatements) {
            try {
                String trimmedSql = sql.trim();
                if (trimmedSql.isEmpty()) {
                    continue; // Skip empty statements
                }

                TableDto result;
                if (trimmedSql.toLowerCase().startsWith("select")) {
                    result = executeQuery(trimmedSql);
                } else {
                    result = executeUpdate(trimmedSql);
                }
                results.add(result);

            } catch (Exception e) {
                // Add error result and stop batch execution
                ErrorResponse errorResponse = errorEngine.handle(e);
                TableDto errorResult = new TableDto("Batch execution failed at statement " +
                        (results.size() + 1) + ": " + errorResponse.message);
                results.add(errorResult);
                break;
            }
        }

        return results;
    }

    /**
     * Get the database directory path.
     * 
     * @return The database directory path
 * @author Frank Mwangi
     */
    public String getDbDirectory() {
        return dbDirectory;
    }

    /**
     * Close the controller and release resources.
     * Should be called when the controller is no longer needed.
 * @author Frank Mwangi
     */
    public void close() {
        queryEngine.close();
    }
}
