package com.svi.tictactoe.mappers;

import com.svi.tictactoe.enums.ErrorMessage;
import com.svi.tictactoe.utils.ResponseUtils;

import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;
import java.util.logging.Level;
import java.util.logging.Logger;

@Provider
public class GenericExceptionMapper implements ExceptionMapper<Exception> {
    private static final Logger LOGGER = Logger.getLogger(GenericExceptionMapper.class.getName());

    @Override
    public Response toResponse(Exception exception) {
        LOGGER.log(Level.SEVERE, "Unexpected exception", exception);
        return ResponseUtils.build(ErrorMessage.SERVER_ERROR);
    }
}
