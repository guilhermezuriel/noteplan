package com.noteplan.config.exceptions;

import jakarta.ws.rs.core.Response.Status;

public interface ApplicationException {
    Status getCode();
}
