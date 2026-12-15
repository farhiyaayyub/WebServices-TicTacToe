package com.svi.tictactoe.service;

import com.svi.tictactoe.dto.PlayerGamesResponse;

public interface PlayerService {
    PlayerGamesResponse getPlayerGames(String playerId, String page, String size);
}
