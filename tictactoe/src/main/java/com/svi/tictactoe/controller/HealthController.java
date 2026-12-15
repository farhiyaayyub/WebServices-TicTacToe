package com.svi.tictactoe.controller;

import com.svi.tictactoe.constants.ApiPaths;
import com.svi.tictactoe.dto.MessageResponse;
import com.svi.tictactoe.enums.ErrorMessage;

import javax.enterprise.context.RequestScoped;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

/**
 * GET /api/v1/health -> 200 {"msg":"OK"}
 */
@RequestScoped
@Path(ApiPaths.V1_HEALTH)
@Produces(MediaType.APPLICATION_JSON)
public class HealthController {

    @GET
    public MessageResponse health() {
        return new MessageResponse(ErrorMessage.OK.getMessage());
    }
}
