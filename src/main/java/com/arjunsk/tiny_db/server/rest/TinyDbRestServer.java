package com.arjunsk.tiny_db.server.rest;

import com.arjunsk.tiny_db.controller.SqlScriptController;
import com.arjunsk.tiny_db.server.b_query_engine.common.dto.TableDto;
import com.arjunsk.tiny_db.server.rest.dto.BatchSqlRequest;
import com.arjunsk.tiny_db.server.rest.dto.SqlRequest;
import com.arjunsk.tiny_db.server.rest.dto.SqlResponse;
import io.javalin.Javalin;
import io.javalin.http.Context;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * REST API Server for TinyDB.
 * Provides HTTP endpoints for executing SQL operations programmatically.
 * 
 * Endpoints:
 * - POST /api/query - Execute SELECT queries
 * - POST /api/update - Execute INSERT/UPDATE/DELETE/CREATE statements
 * - POST /api/batch - Execute multiple SQL statements
 * - GET /api/health - Health check
 *
 * @author Frank Mwangi
 */
public class TinyDbRestServer {

    private final SqlScriptController controller;
    private final Javalin app;
    private final int port;

    /**
     * Initialize the REST server.
     *
     * @param port        Port to listen on
     * @param dbDirectory Database directory path
 * @author Frank Mwangi
     */
    public TinyDbRestServer(int port, String dbDirectory) {
        this.port = port;
        this.controller = new SqlScriptController(dbDirectory);
        this.app = createApp();
    }

    /**
     * Create and configure the Javalin application.
 * @author Frank Mwangi
     */
    private Javalin createApp() {
        Javalin app = Javalin.create(config -> {
            config.showJavalinBanner = false;
        });

        // Health check endpoint
        app.get("/api/health", this::handleHealth);

        // SQL execution endpoints
        app.post("/api/query", this::handleQuery);
        app.post("/api/update", this::handleUpdate);
        app.post("/api/batch", this::handleBatch);

        // Global exception handler
        app.exception(Exception.class, (e, ctx) -> {
            ctx.status(500);
            ctx.json(SqlResponse.error("Internal server error: " + e.getMessage()));
        });

        return app;
    }

    /**
     * Health check endpoint handler.
 * @author Frank Mwangi
     */
    private void handleHealth(Context ctx) {
        Map<String, Object> health = new HashMap<>();
        health.put("status", "UP");
        health.put("database", controller.getDbDirectory());
        health.put("timestamp", System.currentTimeMillis());
        ctx.json(health);
    }

    /**
     * Query endpoint handler (SELECT statements).
 * @author Frank Mwangi
     */
    private void handleQuery(Context ctx) {
        try {
            SqlRequest request = ctx.bodyAsClass(SqlRequest.class);

            if (request.getSql() == null || request.getSql().trim().isEmpty()) {
                ctx.status(400);
                ctx.json(SqlResponse.error("SQL statement is required"));
                return;
            }

            TableDto result = controller.executeQuery(request.getSql());
            ctx.json(SqlResponse.success(result));

        } catch (Exception e) {
            ctx.status(400);
            ctx.json(SqlResponse.error(e.getMessage()));
        }
    }

    /**
     * Update endpoint handler (INSERT, UPDATE, DELETE, CREATE statements).
 * @author Frank Mwangi
     */
    private void handleUpdate(Context ctx) {
        try {
            SqlRequest request = ctx.bodyAsClass(SqlRequest.class);

            if (request.getSql() == null || request.getSql().trim().isEmpty()) {
                ctx.status(400);
                ctx.json(SqlResponse.error("SQL statement is required"));
                return;
            }

            TableDto result = controller.executeUpdate(request.getSql());
            ctx.json(SqlResponse.success(result));

        } catch (Exception e) {
            ctx.status(400);
            ctx.json(SqlResponse.error(e.getMessage()));
        }
    }

    /**
     * Batch endpoint handler (multiple SQL statements).
 * @author Frank Mwangi
     */
    private void handleBatch(Context ctx) {
        try {
            BatchSqlRequest request = ctx.bodyAsClass(BatchSqlRequest.class);

            if (request.getStatements() == null || request.getStatements().isEmpty()) {
                ctx.status(400);
                ctx.json(SqlResponse.error("At least one SQL statement is required"));
                return;
            }

            List<TableDto> results = controller.executeBatch(request.getStatements());
            ctx.json(SqlResponse.success(results));

        } catch (Exception e) {
            ctx.status(400);
            ctx.json(SqlResponse.error(e.getMessage()));
        }
    }

    /**
     * Start the REST server.
 * @author Frank Mwangi
     */
    public void start() {
        app.start(port);
        System.out.println("TinyDB REST Server started on port " + port);
        System.out.println("Database directory: " + controller.getDbDirectory());
        System.out.println("\nAvailable endpoints:");
        System.out.println("  GET  http://localhost:" + port + "/api/health");
        System.out.println("  POST http://localhost:" + port + "/api/query");
        System.out.println("  POST http://localhost:" + port + "/api/update");
        System.out.println("  POST http://localhost:" + port + "/api/batch");
    }

    /**
     * Stop the REST server.
 * @author Frank Mwangi
     */
    public void stop() {
        app.stop();
        controller.close();
        System.out.println("TinyDB REST Server stopped");
    }
}
