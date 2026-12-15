package com.svi.tictactoe.mappers;

import com.svi.tictactoe.enums.ErrorMessage;
import com.svi.tictactoe.exceptions.RecordNotFoundException;
import com.svi.tictactoe.utils.ResponseUtils;

import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

/**
 * RecordNotFoundException -> 404 {"msg":"Record not found."}
 */
@Provider
public class RecordNotFoundExceptionMapper implements ExceptionMapper<RecordNotFoundException> {

    @Override
    public Response toResponse(RecordNotFoundException exception) {
        return ResponseUtils.build(ErrorMessage.RECORD_NOT_FOUND);
    }
}
