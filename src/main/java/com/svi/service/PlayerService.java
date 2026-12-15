package com.svi.service;

import com.svi.dto.response.PlayerGamesResponse;

import java.util.UUID;

public interface PlayerService {
    PlayerGamesResponse getPlayerGames(UUID playerId, Integer page, Integer size);
}
