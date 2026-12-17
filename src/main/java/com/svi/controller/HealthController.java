package com.svi.controller;

import com.svi.constant.ApiPaths;
import com.svi.dto.response.MessageResponse;
import com.svi.enums.ResponseMessage;

import javax.enterprise.context.RequestScoped;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@RequestScoped
@Path(ApiPaths.HEALTH)
public class HealthController {
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public MessageResponse health() {
        return new MessageResponse(ResponseMessage.OK.getMessage());
    }
}
