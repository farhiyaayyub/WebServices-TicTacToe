package com.svi.service.impl;

import com.svi.dto.request.SaveMoveRequest;
import com.svi.dto.response.GameMovesResponse;
import com.svi.dto.response.MessageResponse;
import com.svi.enums.ResponseMessage;
import com.svi.exception.InvalidRecordException;
import com.svi.exception.RecordNotFoundException;
import com.svi.mapper.MoveMapper;
import com.svi.model.Move;
import com.svi.repository.GameRepository;
import com.svi.repository.PlayerRepository;
import com.svi.service.GameService;
import com.svi.util.LockUtils;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class GameServiceImpl implements GameService {
    private final GameRepository gameRepository;
    private final PlayerRepository playerRepository;
    private final MoveMapper moveMapper;

    @Inject
    public GameServiceImpl(GameRepository gameRepository, PlayerRepository playerRepository,
                           MoveMapper moveMapper) {
        this.gameRepository = gameRepository;
        this.playerRepository = playerRepository;
        this.moveMapper = moveMapper;
    }

    protected GameServiceImpl() {
        this(null, null, null);
    }

    @Override
    public MessageResponse saveMove(SaveMoveRequest request) {
        Move move = moveMapper.toMove(request);
        String gameId = move.getGameId();
        String playerId = move.getPlayerId();
        if (gameId.equals(playerId)) {
            throw new InvalidRecordException("gameid and playerid must be different.");
        }

        LockUtils.runWithLocks(Arrays.asList(gameId, playerId), () -> {
            ensureIdsKeepTheirKind(gameId, playerId);
            ensureCellIsFree(move);
            addGameToPlayer(playerId, gameId);
            gameRepository.save(move);
        });
        return new MessageResponse(ResponseMessage.RECORD_SAVED.getMessage());
    }

    @Override
    public GameMovesResponse getGameMoves(UUID gameId) {
        List<Move> moves = new ArrayList<>(gameRepository.findByGameId(gameId.toString()));
        moves.sort(Comparator.comparing(Move::getDateSave));
        return moveMapper.toGameMovesResponse(moves, ResponseMessage.RECORDS_FOUND.getMessage());
    }

    /**
     * Game files and player files live in the same folder and are named after their id, so an id
     * that already names one kind of file must never be written as the other kind.
     */
    private void ensureIdsKeepTheirKind(String gameId, String playerId) {
        if (playerRepository.exists(gameId)) {
            throw new InvalidRecordException("gameid " + gameId + " is already used by a player.");
        }
        if (gameRepository.exists(playerId)) {
            throw new InvalidRecordException("playerid " + playerId + " is already used by a game.");
        }
    }

    private void ensureCellIsFree(Move move) {
        for (Move existing : findMovesOrEmpty(move.getGameId())) {
            if (existing.getLocation() == move.getLocation()) {
                throw new InvalidRecordException("Cell " + move.getLocation() + " is already taken.");
            }
        }
    }

    private void addGameToPlayer(String playerId, String gameId) {
        if (!findGameIdsOrEmpty(playerId).contains(gameId)) {
            playerRepository.addGameId(playerId, gameId);
        }
    }

    private List<Move> findMovesOrEmpty(String gameId) {
        try {
            return gameRepository.findByGameId(gameId);
        } catch (RecordNotFoundException e) {
            return Collections.emptyList();
        }
    }

    private List<String> findGameIdsOrEmpty(String playerId) {
        try {
            return playerRepository.findGameIds(playerId);
        } catch (RecordNotFoundException e) {
            return Collections.emptyList();
        }
    }
}
