package com.noteplan.config.exceptions;

import java.time.Instant;

public class ErrorResponse {
    public String code;
    public String message;
    public Instant timestamp;

    public ErrorResponse(String code, String message) {
        this.code = code;
        this.message = message;
        this.timestamp = Instant.now();
    }
}
