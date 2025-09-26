package com.noteplan.config.exceptions;

public class WithStackTraceException extends RuntimeException {
    public WithStackTraceException(String message) {
        super(message);
    }

    public WithStackTraceException(String message, Throwable cause) {
        super(message, cause);
    }

}
