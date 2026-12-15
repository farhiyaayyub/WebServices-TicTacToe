package com.svi.tictactoe.service;

import com.svi.tictactoe.dto.GameMovesResponse;
import com.svi.tictactoe.dto.MessageResponse;
import com.svi.tictactoe.dto.SaveMoveRequest;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

/**
 * Business logic for game moves.
 */
public interface GameService {

    /**
     * Validates and saves one move. A null body or a blank field fails Bean Validation (400).
     * The implementation also runs the Validator explicitly, because Payara 5 does not
     * apply CDI method validation to this bean.
     */
    MessageResponse saveMove(@Valid @NotNull SaveMoveRequest request);

    /**
     * Returns the moves of a game sorted by datesave ascending.
     */
    GameMovesResponse getGameMoves(String gameId);
}
