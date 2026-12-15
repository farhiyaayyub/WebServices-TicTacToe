package com.svi.exception.handler;

import com.svi.enums.ResponseMessage;
import com.svi.util.ResponseUtils;

import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

@Provider
public class WebApplicationExceptionMapper implements ExceptionMapper<WebApplicationException> {

    @Override
    public Response toResponse(WebApplicationException exception) {
        Response.StatusType status = exception.getResponse().getStatusInfo();
        switch (status.getFamily()) {
            case SERVER_ERROR:
                return ResponseUtils.build(ResponseMessage.SERVER_ERROR);
            case CLIENT_ERROR:
                return clientError(status);
            default:
                return ResponseUtils.build(status.getStatusCode(), status.getReasonPhrase());
        }
    }

    private Response clientError(Response.StatusType status) {
        int code = status.getStatusCode();
        if (code == Response.Status.NOT_FOUND.getStatusCode()) {
            return ResponseUtils.build(ResponseMessage.RECORD_NOT_FOUND);
        }
        if (code == Response.Status.BAD_REQUEST.getStatusCode()) {
            return ResponseUtils.build(ResponseMessage.RECORD_NOT_SAVED);
        }
        if (code == Response.Status.UNSUPPORTED_MEDIA_TYPE.getStatusCode()) {
            return ResponseUtils.build(ResponseMessage.UNSUPPORTED_MEDIA_TYPE);
        }
        return ResponseUtils.build(code, status.getReasonPhrase());
    }
}
