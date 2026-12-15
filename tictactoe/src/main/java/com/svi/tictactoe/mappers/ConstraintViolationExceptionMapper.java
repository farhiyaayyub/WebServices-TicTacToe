package com.svi.tictactoe.mappers;

import com.svi.tictactoe.enums.ErrorMessage;
import com.svi.tictactoe.utils.ResponseUtils;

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
        return ResponseUtils.build(ErrorMessage.RECORD_NOT_SAVED);
    }
}
