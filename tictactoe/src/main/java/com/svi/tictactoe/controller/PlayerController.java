package com.svi.tictactoe.controller;

import com.svi.tictactoe.constants.ApiPaths;
import com.svi.tictactoe.dto.PlayerGamesResponse;
import com.svi.tictactoe.service.PlayerService;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.MediaType;

/**
 * GET /api/v1/players/{playerid}/games[?page=&amp;size=] -> games of a player
 */
@RequestScoped
@Path(ApiPaths.V1_PLAYERS)
@Produces(MediaType.APPLICATION_JSON)
public class PlayerController {

    @Inject
    private PlayerService playerService;

    // page/size are taken as text so a non-number gives 400 from the service, not a JAX-RS 404
    @GET
    @Path(ApiPaths.PLAYER_GAMES_PATH)
    public PlayerGamesResponse getPlayerGames(@PathParam(ApiPaths.PLAYER_ID) String playerId,
                                              @QueryParam(ApiPaths.PAGE) String page,
                                              @QueryParam(ApiPaths.SIZE) String size) {
        return playerService.getPlayerGames(playerId, page, size);
    }
}
