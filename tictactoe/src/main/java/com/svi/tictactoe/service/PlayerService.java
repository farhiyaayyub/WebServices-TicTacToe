package com.svi.tictactoe.service;

import com.svi.tictactoe.dto.PlayerGamesResponse;

/**
 * Business logic for a player's game history.
 */
public interface PlayerService {

    /**
     * Returns the player's game IDs. page and size are the raw query values (null when absent);
     * with neither given, every game is returned.
     */
    PlayerGamesResponse getPlayerGames(String playerId, String page, String size);
}
