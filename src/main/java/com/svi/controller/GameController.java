package com.svi.controller;

import com.svi.constant.ApiPaths;
import com.svi.dto.request.SaveMoveRequest;
import com.svi.dto.response.GameMovesResponse;
import com.svi.dto.response.MessageResponse;
import com.svi.service.GameService;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import java.util.UUID;

@RequestScoped
@Path(ApiPaths.GAMES)
public class GameController {
    private final GameService gameService;

    @Inject
    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    protected GameController() {
        this(null);
    }

    @POST
    @Path(ApiPaths.SAVE)
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public MessageResponse saveMove(@NotNull @Valid SaveMoveRequest request) {
        return gameService.saveMove(request);
    }

    @GET
    @Path(ApiPaths.GAME_ID_PATH)
    @Produces(MediaType.APPLICATION_JSON)
    public GameMovesResponse getGameMoves(@PathParam(ApiPaths.GAME_ID) UUID gameId) {
        return gameService.getGameMoves(gameId);
    }
}
