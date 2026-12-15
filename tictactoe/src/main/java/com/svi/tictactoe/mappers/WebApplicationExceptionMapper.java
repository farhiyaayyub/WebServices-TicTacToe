package com.svi.tictactoe.mappers;

import com.svi.tictactoe.enums.ErrorMessage;
import com.svi.tictactoe.utils.ResponseUtils;

import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

@Provider
public class WebApplicationExceptionMapper implements ExceptionMapper<WebApplicationException> {
    private static final int BAD_REQUEST = 400;
    private static final int NOT_FOUND = 404;
    private static final int UNSUPPORTED_MEDIA_TYPE = 415;
    private static final int SERVER_ERROR_FROM = 500;

    @Override
    public Response toResponse(WebApplicationException exception) {
        int status = exception.getResponse().getStatus();
        if (status == NOT_FOUND) {
            return ResponseUtils.build(ErrorMessage.RECORD_NOT_FOUND);
        }
        if (status == BAD_REQUEST || status == UNSUPPORTED_MEDIA_TYPE) {
            return ResponseUtils.build(ErrorMessage.RECORD_NOT_SAVED);
        }
        if (status >= SERVER_ERROR_FROM) {
            return ResponseUtils.build(ErrorMessage.SERVER_ERROR);
        }
        return ResponseUtils.build(status, ErrorMessage.RECORD_NOT_SAVED);
    }
}
