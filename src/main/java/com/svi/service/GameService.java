package com.svi.service;

import com.svi.dto.request.SaveMoveRequest;
import com.svi.dto.response.GameMovesResponse;
import com.svi.dto.response.MessageResponse;

import java.util.UUID;

public interface GameService {
    MessageResponse saveMove(SaveMoveRequest request);

    GameMovesResponse getGameMoves(UUID gameId);
}
