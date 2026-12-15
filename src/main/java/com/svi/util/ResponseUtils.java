package com.svi.util;

import com.svi.dto.response.MessageResponse;
import com.svi.enums.ResponseMessage;

import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

public final class ResponseUtils {
    private ResponseUtils() {
    }

    public static Response build(ResponseMessage message) {
        return build(message.getStatus(), message.getMessage());
    }

    public static Response build(int status, String message) {
        return Response.status(status)
                .entity(new MessageResponse(message))
                .type(MediaType.APPLICATION_JSON)
                .build();
    }
}
