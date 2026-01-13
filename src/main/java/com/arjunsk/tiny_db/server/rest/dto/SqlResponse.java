package com.arjunsk.tiny_db.server.rest.dto;

/**
 * Response DTO for SQL operations via REST API.
 *
 * @author Frank Mwangi
 */
public class SqlResponse {
    private boolean success;
    private Object data;
    private String error;

    public SqlResponse() {
    }

    public SqlResponse(boolean success, Object data, String error) {
        this.success = success;
        this.data = data;
        this.error = error;
    }

    public static SqlResponse success(Object data) {
        return new SqlResponse(true, data, null);
    }

    public static SqlResponse error(String error) {
        return new SqlResponse(false, null, error);
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }
}
