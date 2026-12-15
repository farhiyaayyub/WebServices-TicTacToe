package com.svi.tictactoe.repository.impl;

import com.svi.tictactoe.config.RecordsConfig;
import com.svi.tictactoe.constants.AppConstants;
import com.svi.tictactoe.enums.Symbol;
import com.svi.tictactoe.model.Move;
import com.svi.tictactoe.repository.GameRepository;
import com.svi.tictactoe.utils.DateUtils;
import com.svi.tictactoe.utils.FileUtils;
import com.svi.tictactoe.utils.LockUtils;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Flat-file game repository. One move per line:
 * gameid,playerid,playerName,symbol,location,datesave
 */
@ApplicationScoped
public class FileGameRepository implements GameRepository {

    @Inject
    private RecordsConfig recordsConfig;

    @Override
    public List<Move> findByGameId(String gameId) {
        ReentrantLock lock = LockUtils.lockFor(AppConstants.GAME_LOCK_PREFIX + gameId);
        lock.lock();
        try {
            List<Move> moves = new ArrayList<>();
            for (String line : FileUtils.readLines(fileOf(gameId))) {
                moves.add(toMove(line));
            }
            return moves;
        } finally {
            lock.unlock();
        }
    }

    @Override
    public void save(Move move) {
        ReentrantLock lock = LockUtils.lockFor(AppConstants.GAME_LOCK_PREFIX + move.getGameId());
        lock.lock();
        try {
            FileUtils.appendLine(fileOf(move.getGameId()), toLine(move));
        } finally {
            lock.unlock();
        }
    }

    private Path fileOf(String gameId) {
        return recordsConfig.getRecordsPath().resolve(gameId + AppConstants.FILE_EXTENSION);
    }

    private String toLine(Move move) {
        return String.join(AppConstants.DELIMITER,
                move.getGameId(),
                move.getPlayerId(),
                move.getPlayerName(),
                move.getSymbol().name(),
                String.valueOf(move.getLocation()),
                DateUtils.format(move.getDateSave()));
    }

    /** A malformed line means the file was corrupted: fail with 500 rather than hide data. */
    private Move toMove(String line) {
        String[] fields = line.split(AppConstants.DELIMITER, -1);
        if (fields.length != AppConstants.MOVE_FIELD_COUNT) {
            throw new IllegalStateException("Malformed move line: " + line);
        }
        Symbol symbol = Symbol.fromValue(fields[3]);
        LocalDateTime dateSave = DateUtils.tryParse(fields[5]);
        if (symbol == null || dateSave == null) {
            throw new IllegalStateException("Malformed move line: " + line);
        }
        int location;
        try {
            location = Integer.parseInt(fields[4]);
        } catch (NumberFormatException e) {
            throw new IllegalStateException("Malformed move line: " + line, e);
        }
        return new Move(fields[0], fields[1], fields[2], symbol, location, dateSave);
    }
}
