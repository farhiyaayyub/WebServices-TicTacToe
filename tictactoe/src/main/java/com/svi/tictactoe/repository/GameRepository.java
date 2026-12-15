package com.svi.tictactoe.repository;

import com.svi.tictactoe.model.Move;

import java.util.List;

public interface GameRepository {
    List<Move> findByGameId(String gameId);

    void save(Move move);
}
