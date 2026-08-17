package com.ahmed.payment_platform.payment;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Map;

/**
 * Stable error contract for API clients.
 * Keep this shape consistent across 400/404/... so merchants can parse one format.
 */
public class ApiErrorResponse {

    private final int status;
    private final String message;

    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private final Map<String, String> errors;

    public ApiErrorResponse(int status, String message, Map<String, String> errors) {
        this.status = status;
        this.message = message;
        this.errors = errors;
    }

    public int getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public Map<String, String> getErrors() {
        return errors;
    }
}
