package com.svi.tictactoe.utils;

import com.svi.tictactoe.dto.MessageResponse;
import com.svi.tictactoe.enums.ErrorMessage;

import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

public final class ResponseUtils {
    private ResponseUtils() {
    }

    public static Response build(ErrorMessage message) {
        return build(message.getStatus(), message);
    }

    public static Response build(int status, ErrorMessage message) {
        return Response.status(status)
                .entity(new MessageResponse(message.getMessage()))
                .type(MediaType.APPLICATION_JSON)
                .build();
    }
}
