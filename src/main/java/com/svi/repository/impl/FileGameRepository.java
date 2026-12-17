package com.svi.repository.impl;

import com.svi.config.AppConfig;
import com.svi.constant.AppConstants;
import com.svi.enums.Symbol;
import com.svi.exception.RecordNotFoundException;
import com.svi.model.Move;
import com.svi.repository.GameRepository;
import com.svi.util.DateUtils;
import com.svi.util.FileUtils;
import com.svi.util.LockUtils;
import com.svi.util.RecordUtils;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class FileGameRepository implements GameRepository {
    private final AppConfig appConfig;

    @Inject
    public FileGameRepository(AppConfig appConfig) {
        this.appConfig = appConfig;
    }

    protected FileGameRepository() {
        this(null);
    }

    @Override
    public List<Move> findByGameId(String gameId) {
        return LockUtils.withLock(gameId, () -> {
            List<String> lines = FileUtils.readLines(fileOf(gameId));
            if (RecordUtils.isPlayerFile(lines)) {
                throw new RecordNotFoundException(gameId + " is a player, not a game.");
            }
            List<Move> moves = new ArrayList<>();
            for (String line : lines) {
                moves.add(toMove(line));
            }
            return moves;
        });
    }

    @Override
    public boolean exists(String gameId) {
        return LockUtils.withLock(gameId,
                () -> RecordUtils.isGameFile(FileUtils.readLinesIfExists(fileOf(gameId))));
    }

    @Override
    public void save(Move move) {
        LockUtils.runWithLock(move.getGameId(),
                () -> FileUtils.appendLine(fileOf(move.getGameId()), toLine(move)));
    }

    private Path fileOf(String gameId) {
        return appConfig.getRecordsPath().resolve(gameId + AppConstants.FILE_EXTENSION);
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
