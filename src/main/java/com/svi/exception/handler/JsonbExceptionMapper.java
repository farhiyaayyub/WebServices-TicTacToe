package com.svi.exception.handler;

import com.svi.enums.ResponseMessage;
import com.svi.util.ResponseUtils;

import javax.json.bind.JsonbException;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

@Provider
public class JsonbExceptionMapper implements ExceptionMapper<JsonbException> {
    @Override
    public Response toResponse(JsonbException exception) {
        return ResponseUtils.build(ResponseMessage.RECORD_NOT_SAVED);
    }
}
