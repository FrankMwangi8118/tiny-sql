package com.arjunsk.tiny_db.server.e_error_engine;

import com.arjunsk.tiny_db.server.e_error_engine.dto.ErrorResponse;

public class ErrorEngine {

    public ErrorResponse handle(Exception e) {
        // Handle the specific Visitor NPE (The specific bug we found)
        if (e instanceof NullPointerException) {

            // We try to infer if it is the specific known bug based on stack trace or
            // message
            // Since the message is "Cannot invoke ... because ... is null", checking
            // typical NPE patterns
            StackTraceElement[] stack = e.getStackTrace();
            if (stack.length > 0) {
                String topClass = stack[0].getClassName();
                if (topClass.contains("MySqlStatementVisitor") && stack[0].getMethodName().equals("getValue")) {
                    return new ErrorResponse("This command is not currently supported by TinyDB.",
                            ErrorResponse.ErrorCodes.UNSUPPORTED_COMMAND);
                }
            }
        }

        if (e instanceof com.arjunsk.tiny_db.server.a_frontend.common.exception.BadSyntaxException) {
            return new ErrorResponse("SQL Syntax Error.", ErrorResponse.ErrorCodes.SYNTAX_ERROR);
        }

        // General Analysis
        String msg = e.getMessage();
        if (msg != null) {
            if (msg.contains("syntax")) {
                return new ErrorResponse("SQL Syntax Error: " + msg, ErrorResponse.ErrorCodes.SYNTAX_ERROR);
            }
        }

        // Default Fallback
        return new ErrorResponse(
                "Internal System Error: " + (e.getMessage() != null ? e.getMessage() : e.getClass().getSimpleName()),
                ErrorResponse.ErrorCodes.INTERNAL_ERROR);
    }
}
