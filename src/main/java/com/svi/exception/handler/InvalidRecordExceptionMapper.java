package com.svi.exception.handler;

import com.svi.enums.ResponseMessage;
import com.svi.exception.InvalidRecordException;
import com.svi.util.ResponseUtils;

import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;
import java.util.logging.Logger;

@Provider
public class InvalidRecordExceptionMapper implements ExceptionMapper<InvalidRecordException> {
    private static final Logger LOGGER = Logger.getLogger(InvalidRecordExceptionMapper.class.getName());

    @Override
    public Response toResponse(InvalidRecordException exception) {
        LOGGER.info("Rejected request: " + exception.getMessage());
        return ResponseUtils.build(ResponseMessage.RECORD_NOT_SAVED);
    }
}
