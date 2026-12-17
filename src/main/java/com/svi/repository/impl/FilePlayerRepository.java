package com.svi.repository.impl;

import com.svi.config.AppConfig;
import com.svi.constant.AppConstants;
import com.svi.exception.RecordNotFoundException;
import com.svi.repository.PlayerRepository;
import com.svi.util.FileUtils;
import com.svi.util.LockUtils;
import com.svi.util.RecordUtils;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class FilePlayerRepository implements PlayerRepository {
    private final AppConfig appConfig;

    @Inject
    public FilePlayerRepository(AppConfig appConfig) {
        this.appConfig = appConfig;
    }

    protected FilePlayerRepository() {
        this(null);
    }

    @Override
    public List<String> findGameIds(String playerId) {
        return LockUtils.withLock(playerId, () -> {
            List<String> lines = FileUtils.readLines(fileOf(playerId));
            if (RecordUtils.isGameFile(lines)) {
                throw new RecordNotFoundException(playerId + " is a game, not a player.");
            }
            List<String> gameIds = new ArrayList<>();
            for (String line : lines) {
                gameIds.add(line.trim());
            }
            return gameIds;
        });
    }

    @Override
    public boolean exists(String playerId) {
        return LockUtils.withLock(playerId,
                () -> RecordUtils.isPlayerFile(FileUtils.readLinesIfExists(fileOf(playerId))));
    }

    @Override
    public void addGameId(String playerId, String gameId) {
        LockUtils.runWithLock(playerId, () -> FileUtils.appendLine(fileOf(playerId), gameId));
    }

    private Path fileOf(String playerId) {
        return appConfig.getRecordsPath().resolve(playerId + AppConstants.FILE_EXTENSION);
    }
}
