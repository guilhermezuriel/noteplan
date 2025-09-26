package com.noteplan.config.exceptions.http;

import com.noteplan.config.exceptions.NoStackTraceException;
import jakarta.ws.rs.core.Response;

public class ResourceNotFoundException extends NoStackTraceException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

    @Override
    public Response.Status getCode() {
        return Response.Status.NOT_FOUND;
    }
}
