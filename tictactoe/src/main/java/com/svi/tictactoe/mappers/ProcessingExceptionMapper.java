package com.svi.tictactoe.mappers;

import com.svi.tictactoe.enums.ErrorMessage;
import com.svi.tictactoe.utils.ResponseUtils;

import javax.ws.rs.ProcessingException;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

/**
 * Jersey wraps JSON-B read errors in ProcessingException -> 400.
 */
@Provider
public class ProcessingExceptionMapper implements ExceptionMapper<ProcessingException> {

    @Override
    public Response toResponse(ProcessingException exception) {
        return ResponseUtils.build(ErrorMessage.RECORD_NOT_SAVED);
    }
}
