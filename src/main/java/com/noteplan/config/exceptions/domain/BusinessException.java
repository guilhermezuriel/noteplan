package com.noteplan.config.exceptions.domain;

import com.noteplan.config.exceptions.NoStackTraceException;
import jakarta.ws.rs.core.Response;

public class BusinessException extends NoStackTraceException {

    public BusinessException(String message) {
        super(message);
    }

    @Override
    public Response.Status getCode() {
        return Response.Status.BAD_REQUEST;
    }

}
