package com.noteplan.config.exceptions;

public abstract class NoStackTraceException extends RuntimeException implements ApplicationException {

    public NoStackTraceException(String message) {
        super(message, null, false, false);
    }


}
