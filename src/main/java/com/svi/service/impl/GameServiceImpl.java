package com.svi.service.impl;

import com.svi.constant.AppConstants;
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
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.locks.ReentrantLock;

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

        ReentrantLock gameLock = LockUtils.lockFor(AppConstants.GAME_LOCK_PREFIX + move.getGameId());
        gameLock.lock();
        try {
            ensureCellIsFree(move);
            addGameToPlayer(move.getPlayerId(), move.getGameId());
            gameRepository.save(move);
        } finally {
            gameLock.unlock();
        }
        return new MessageResponse(ResponseMessage.RECORD_SAVED.getMessage());
    }

    @Override
    public GameMovesResponse getGameMoves(UUID gameId) {
        List<Move> moves = new ArrayList<>(gameRepository.findByGameId(gameId.toString()));
        moves.sort(Comparator.comparing(Move::getDateSave));
        return moveMapper.toGameMovesResponse(moves, ResponseMessage.RECORDS_FOUND.getMessage());
    }

    private void ensureCellIsFree(Move move) {
        for (Move existing : findMovesOrEmpty(move.getGameId())) {
            if (existing.getLocation() == move.getLocation()) {
                throw new InvalidRecordException("Cell " + move.getLocation() + " is already taken.");
            }
        }
    }

    private void addGameToPlayer(String playerId, String gameId) {
        ReentrantLock playerLock = LockUtils.lockFor(AppConstants.PLAYER_LOCK_PREFIX + playerId);
        playerLock.lock();
        try {
            if (!findGameIdsOrEmpty(playerId).contains(gameId)) {
                playerRepository.addGameId(playerId, gameId);
            }
        } finally {
            playerLock.unlock();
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
