package com.svi.tictactoe.service;

import com.svi.tictactoe.dto.GameMovesResponse;
import com.svi.tictactoe.dto.MessageResponse;
import com.svi.tictactoe.dto.SaveMoveRequest;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

public interface GameService {
    MessageResponse saveMove(@Valid @NotNull SaveMoveRequest request);

    GameMovesResponse getGameMoves(String gameId);
}
