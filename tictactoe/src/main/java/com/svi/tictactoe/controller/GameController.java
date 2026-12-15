package com.svi.tictactoe.controller;

import com.svi.tictactoe.constants.ApiPaths;
import com.svi.tictactoe.dto.GameMovesResponse;
import com.svi.tictactoe.dto.MessageResponse;
import com.svi.tictactoe.dto.SaveMoveRequest;
import com.svi.tictactoe.service.GameService;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

/**
 * POST /api/v1/games/save     -> save one move
 * GET  /api/v1/games/{gameid} -> moves of a game
 */
@RequestScoped
@Path(ApiPaths.V1_GAMES)
@Produces(MediaType.APPLICATION_JSON)
public class GameController {

    @Inject
    private GameService gameService;

    @POST
    @Path(ApiPaths.SAVE)
    @Consumes(MediaType.APPLICATION_JSON)
    public MessageResponse saveMove(SaveMoveRequest request) {
        return gameService.saveMove(request);
    }

    @GET
    @Path(ApiPaths.GAME_ID_PATH)
    public GameMovesResponse getGameMoves(@PathParam(ApiPaths.GAME_ID) String gameId) {
        return gameService.getGameMoves(gameId);
    }
}
