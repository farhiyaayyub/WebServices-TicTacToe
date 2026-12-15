package com.svi.exception.handler;

import com.svi.enums.ResponseMessage;
import com.svi.util.ResponseUtils;

import javax.ws.rs.ProcessingException;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

@Provider
public class ProcessingExceptionMapper implements ExceptionMapper<ProcessingException> {
    @Override
    public Response toResponse(ProcessingException exception) {
        return ResponseUtils.build(ResponseMessage.RECORD_NOT_SAVED);
    }
}
