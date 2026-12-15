package com.svi.tictactoe.repository;

import java.util.List;

/**
 * Storage of a player's game IDs (records/&lt;playerid&gt;.txt).
 */
public interface PlayerRepository {

    /**
     * Returns the game IDs in file order.
     *
     * @throws com.svi.tictactoe.exceptions.RecordNotFoundException if the player file does not exist
     */
    List<String> findGameIds(String playerId);

    /** Appends one game ID to the player file, creating the file if needed. */
    void addGameId(String playerId, String gameId);
}
