package com.svi.repository.impl;

import com.svi.config.AppConfig;
import com.svi.constant.AppConstants;
import com.svi.repository.PlayerRepository;
import com.svi.util.FileUtils;
import com.svi.util.LockUtils;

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
        return LockUtils.withLock(AppConstants.PLAYER_LOCK_PREFIX + playerId, () -> {
            List<String> gameIds = new ArrayList<>();
            for (String line : FileUtils.readLines(fileOf(playerId))) {
                gameIds.add(line.trim());
            }
            return gameIds;
        });
    }

    @Override
    public void addGameId(String playerId, String gameId) {
        LockUtils.runWithLock(AppConstants.PLAYER_LOCK_PREFIX + playerId,
                () -> FileUtils.appendLine(fileOf(playerId), gameId));
    }

    private Path fileOf(String playerId) {
        return appConfig.getRecordsPath().resolve(playerId + AppConstants.FILE_EXTENSION);
    }
}
