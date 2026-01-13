package com.arjunsk.tiny_db.server.e_error_engine.dto;

public class ErrorResponse {
    public final String message;
    public final ErrorCodes errorCode;

    public ErrorResponse(String message, ErrorCodes errorCode) {
        this.message = message;
        this.errorCode = errorCode;
    }

    public ErrorResponse(String message) {
        this.message = message;
        this.errorCode = ErrorCodes.UNKNOWN;
    }

    public enum ErrorCodes {
        UNSUPPORTED_COMMAND,
        INTERNAL_ERROR,
        SYNTAX_ERROR,
        UNKNOWN
    }
}
