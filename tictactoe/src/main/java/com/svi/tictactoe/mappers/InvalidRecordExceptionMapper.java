package com.svi.tictactoe.mappers;

import com.svi.tictactoe.enums.ErrorMessage;
import com.svi.tictactoe.exceptions.InvalidRecordException;
import com.svi.tictactoe.utils.ResponseUtils;

import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;
import java.util.logging.Logger;

/**
 * InvalidRecordException -> 400 {"msg":"Record could not be saved."}
 */
@Provider
public class InvalidRecordExceptionMapper implements ExceptionMapper<InvalidRecordException> {

    private static final Logger LOGGER = Logger.getLogger(InvalidRecordExceptionMapper.class.getName());

    @Override
    public Response toResponse(InvalidRecordException exception) {
        LOGGER.info("Rejected request: " + exception.getMessage());
        return ResponseUtils.build(ErrorMessage.RECORD_NOT_SAVED);
    }
}
