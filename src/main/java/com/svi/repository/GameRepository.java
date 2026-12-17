package com.svi.repository;

import com.svi.model.Move;

import java.util.List;

public interface GameRepository {
    List<Move> findByGameId(String gameId);

    boolean exists(String gameId);

    void save(Move move);
}
