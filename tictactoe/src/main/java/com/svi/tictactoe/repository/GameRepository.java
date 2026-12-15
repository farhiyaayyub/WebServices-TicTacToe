package com.svi.tictactoe.repository;

import com.svi.tictactoe.model.Move;

import java.util.List;

/**
 * Storage of game moves (records/&lt;gameid&gt;.txt).
 */
public interface GameRepository {

    /**
     * Returns the moves in file order.
     *
     * @throws com.svi.tictactoe.exceptions.RecordNotFoundException if the game file does not exist
     */
    List<Move> findByGameId(String gameId);

    /** Appends one move to the game file, creating the file if needed. */
    void save(Move move);
}
