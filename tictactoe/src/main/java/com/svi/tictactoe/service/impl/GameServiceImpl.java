package com.svi.tictactoe.service.impl;

import com.svi.tictactoe.constants.AppConstants;
import com.svi.tictactoe.dto.GameMovesResponse;
import com.svi.tictactoe.dto.MessageResponse;
import com.svi.tictactoe.dto.MoveResponse;
import com.svi.tictactoe.dto.SaveMoveRequest;
import com.svi.tictactoe.enums.ErrorMessage;
import com.svi.tictactoe.enums.Symbol;
import com.svi.tictactoe.exceptions.InvalidRecordException;
import com.svi.tictactoe.exceptions.RecordNotFoundException;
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

/**
 * Validates and saves moves, and returns the moves of a game.
 */
@ApplicationScoped
public class GameServiceImpl implements GameService {

    @Inject
    private GameRepository gameRepository;

    @Inject
    private PlayerRepository playerRepository;

    @Inject
    private Validator validator;

    @Override
    public MessageResponse saveMove(SaveMoveRequest request) {
        validateBean(request);
        Move move = toValidMove(request);

        // Hold the game lock across "is the cell free?" and "append", so two
        // simultaneous saves can never both take the same cell.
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
        // A non-UUID can never be a file name we wrote; this also blocks paths like "../x".
        if (!ValidationUtils.isValidUuid(gameId)) {
            throw new RecordNotFoundException("Invalid game ID: " + gameId);
        }
        List<Move> moves = new ArrayList<>(gameRepository.findByGameId(ValidationUtils.normalizeUuid(gameId)));
        // Stable sort: moves with the same datesave keep their file order.
        Collections.sort(moves, Comparator.comparing(Move::getDateSave));

        GameMovesResponse response = new GameMovesResponse();
        for (Move move : moves) {
            response.getList().add(toResponse(move));
        }
        response.setMsg(ErrorMessage.RECORDS_FOUND.getMessage());
        return response;
    }

    /**
     * Runs the DTO's Bean Validation constraints (@NotBlank / @NotNull) explicitly.
     * Payara 5 does not apply CDI method validation to this bean, so @Valid on the
     * interface alone is not enough (verified at runtime).
     */
    private void validateBean(SaveMoveRequest request) {
        if (request == null) {
            throw new InvalidRecordException("Request body is missing.");
        }
        Set<ConstraintViolation<SaveMoveRequest>> violations = validator.validate(request);
        if (!violations.isEmpty()) {
            throw new ConstraintViolationException(violations);
        }
    }

    /** Checks every field format and builds the Move; throws 400 on the first invalid field. */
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

    /** Rejects the move if that cell already has a move in this game. Turn order is NOT checked. */
    private void ensureCellIsFree(Move move) {
        for (Move existing : findMovesOrEmpty(move.getGameId())) {
            if (existing.getLocation() == move.getLocation()) {
                throw new InvalidRecordException("Cell " + move.getLocation() + " is already taken.");
            }
        }
    }

    /** Adds the game to the player's file only once, however many moves the game has. */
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

    /** A new game has no file yet. */
    private List<Move> findMovesOrEmpty(String gameId) {
        try {
            return gameRepository.findByGameId(gameId);
        } catch (RecordNotFoundException e) {
            return Collections.emptyList();
        }
    }

    /** A new player has no file yet. */
    private List<String> findGameIdsOrEmpty(String playerId) {
        try {
            return playerRepository.findGameIds(playerId);
        } catch (RecordNotFoundException e) {
            return Collections.emptyList();
        }
    }

    private MoveResponse toResponse(Move move) {
        MoveResponse response = new MoveResponse();
        response.setGameid(move.getGameId());
        response.setPlayerid(move.getPlayerId());
        response.setPlayerName(move.getPlayerName());
        response.setSymbol(move.getSymbol().name());
        response.setLocation(move.getLocation());
        response.setDatesave(DateUtils.format(move.getDateSave()));
        return response;
    }
}
