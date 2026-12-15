package com.svi.exception.handler;

import com.svi.enums.ResponseMessage;
import com.svi.util.ResponseUtils;

import javax.validation.ConstraintViolationException;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;
import java.util.logging.Logger;

@Provider
public class ConstraintViolationExceptionMapper implements ExceptionMapper<ConstraintViolationException> {
    private static final Logger LOGGER = Logger.getLogger(ConstraintViolationExceptionMapper.class.getName());

    @Override
    public Response toResponse(ConstraintViolationException exception) {
        LOGGER.info("Validation failed: " + exception.getMessage());
        return ResponseUtils.build(ResponseMessage.RECORD_NOT_SAVED);
    }
}
