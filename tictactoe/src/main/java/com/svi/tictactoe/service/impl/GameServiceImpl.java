package com.svi.tictactoe.service.impl;

import com.svi.tictactoe.constants.AppConstants;
import com.svi.tictactoe.dto.GameMovesResponse;
import com.svi.tictactoe.dto.MessageResponse;
import com.svi.tictactoe.dto.SaveMoveRequest;
import com.svi.tictactoe.enums.ErrorMessage;
import com.svi.tictactoe.enums.Symbol;
import com.svi.tictactoe.exceptions.InvalidRecordException;
import com.svi.tictactoe.exceptions.RecordNotFoundException;
import com.svi.tictactoe.mappers.MoveMapper;
import com.svi.tictactoe.model.Move;
import com.svi.tictactoe.repository.GameRepository;
import com.svi.tictactoe.repository.PlayerRepository;
import com.svi.tictactoe.service.GameService;
import com.svi.tictactoe.utils.DateUtils;
import com.svi.tictactoe.utils.LockUtils;
import com.svi.tictactoe.utils.ValidationUtils;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;
import javax.validation.Validator;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

@ApplicationScoped
public class GameServiceImpl implements GameService {
    @Inject
    private GameRepository gameRepository;

    @Inject
    private PlayerRepository playerRepository;

    @Inject
    private Validator validator;

    @Inject
    private MoveMapper moveMapper;

    @Override
    public MessageResponse saveMove(SaveMoveRequest request) {
        validateBean(request);
        Move move = toValidMove(request);

        ReentrantLock gameLock = LockUtils.lockFor(AppConstants.GAME_LOCK_PREFIX + move.getGameId());
        gameLock.lock();
        try {
            ensureCellIsFree(move);
            addGameToPlayer(move.getPlayerId(), move.getGameId());
            gameRepository.save(move);
        } finally {
            gameLock.unlock();
        }
        return new MessageResponse(ErrorMessage.RECORD_SAVED.getMessage());
    }

    @Override
    public GameMovesResponse getGameMoves(String gameId) {
        if (!ValidationUtils.isValidUuid(gameId)) {
            throw new RecordNotFoundException("Invalid game ID: " + gameId);
        }
        List<Move> moves = new ArrayList<>(gameRepository.findByGameId(ValidationUtils.normalizeUuid(gameId)));

        Collections.sort(moves, Comparator.comparing(Move::getDateSave));

        return moveMapper.toGameMovesResponse(moves, ErrorMessage.RECORDS_FOUND.getMessage());
    }

    private void validateBean(SaveMoveRequest request) {
        if (request == null) {
            throw new InvalidRecordException("Request body is missing.");
        }
        Set<ConstraintViolation<SaveMoveRequest>> violations = validator.validate(request);
        if (!violations.isEmpty()) {
            throw new ConstraintViolationException(violations);
        }
    }

    private Move toValidMove(SaveMoveRequest request) {
        if (!ValidationUtils.isValidUuid(request.getGameid())) {
            throw new InvalidRecordException("gameid is not a valid UUID.");
        }
        if (!ValidationUtils.isValidUuid(request.getPlayerid())) {
            throw new InvalidRecordException("playerid is not a valid UUID.");
        }
        if (!ValidationUtils.isValidPlayerName(request.getPlayerName())) {
            throw new InvalidRecordException("playerName must be 1-20 characters with no comma or line break.");
        }
        Symbol symbol = Symbol.fromValue(request.getSymbol());
        if (symbol == null) {
            throw new InvalidRecordException("symbol must be X or O.");
        }
        if (!ValidationUtils.isValidLocation(request.getLocation())) {
            throw new InvalidRecordException("location must be a number 0-8.");
        }
        LocalDateTime dateSave = DateUtils.tryParse(request.getDatesave());
        if (dateSave == null) {
            throw new InvalidRecordException("datesave must be in the format yyyy-MM-dd HH:mm:ss.");
        }
        return new Move(ValidationUtils.normalizeUuid(request.getGameid()),
                ValidationUtils.normalizeUuid(request.getPlayerid()),
                request.getPlayerName().trim(), symbol, request.getLocation(), dateSave);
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
