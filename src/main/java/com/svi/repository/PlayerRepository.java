package com.svi.repository;

import java.util.List;

public interface PlayerRepository {
    List<String> findGameIds(String playerId);

    void addGameId(String playerId, String gameId);
}
