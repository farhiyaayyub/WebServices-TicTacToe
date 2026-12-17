package com.svi.controller;

import com.svi.constant.ApiPaths;
import com.svi.constant.AppConstants;
import com.svi.dto.response.PlayerGamesResponse;
import com.svi.service.PlayerService;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.validation.constraints.Min;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.MediaType;
import java.util.UUID;

@RequestScoped
@Path(ApiPaths.PLAYERS)
public class PlayerController {
    private final PlayerService playerService;

    @Inject
    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }

    protected PlayerController() {
        this(null);
    }

    @GET
    @Path(ApiPaths.PLAYER_GAMES_PATH)
    @Produces(MediaType.APPLICATION_JSON)
    public PlayerGamesResponse getPlayerGames(
            @PathParam(ApiPaths.PLAYER_ID) UUID playerId,
            @QueryParam(ApiPaths.PAGE) @Min(AppConstants.MIN_PAGE_VALUE) Integer page,
            @QueryParam(ApiPaths.SIZE) @Min(AppConstants.MIN_PAGE_VALUE) Integer size) {
        return playerService.getPlayerGames(playerId, page, size);
    }
}
