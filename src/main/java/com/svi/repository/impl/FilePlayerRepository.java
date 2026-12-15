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
import java.util.concurrent.locks.ReentrantLock;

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
        ReentrantLock lock = LockUtils.lockFor(AppConstants.PLAYER_LOCK_PREFIX + playerId);
        lock.lock();
        try {
            List<String> gameIds = new ArrayList<>();
            for (String line : FileUtils.readLines(fileOf(playerId))) {
                gameIds.add(line.trim());
            }
            return gameIds;
        } finally {
            lock.unlock();
        }
    }

    @Override
    public void addGameId(String playerId, String gameId) {
        ReentrantLock lock = LockUtils.lockFor(AppConstants.PLAYER_LOCK_PREFIX + playerId);
        lock.lock();
        try {
            FileUtils.appendLine(fileOf(playerId), gameId);
        } finally {
            lock.unlock();
        }
    }

    private Path fileOf(String playerId) {
        return appConfig.getRecordsPath().resolve(playerId + AppConstants.FILE_EXTENSION);
    }
}
