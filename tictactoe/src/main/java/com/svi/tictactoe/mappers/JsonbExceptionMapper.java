package com.svi.tictactoe.mappers;

import com.svi.tictactoe.enums.ErrorMessage;
import com.svi.tictactoe.utils.ResponseUtils;

import javax.json.bind.JsonbException;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

/**
 * JSON-B could not read the body (malformed JSON, wrong type such as "location":"abc") -> 400.
 */
@Provider
public class JsonbExceptionMapper implements ExceptionMapper<JsonbException> {

    @Override
    public Response toResponse(JsonbException exception) {
        return ResponseUtils.build(ErrorMessage.RECORD_NOT_SAVED);
    }
}
