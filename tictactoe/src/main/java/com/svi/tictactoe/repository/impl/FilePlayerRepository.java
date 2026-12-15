package com.svi.tictactoe.repository.impl;

import com.svi.tictactoe.config.RecordsConfig;
import com.svi.tictactoe.constants.AppConstants;
import com.svi.tictactoe.repository.PlayerRepository;
import com.svi.tictactoe.utils.FileUtils;
import com.svi.tictactoe.utils.LockUtils;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Flat-file player repository. One game ID per line.
 */
@ApplicationScoped
public class FilePlayerRepository implements PlayerRepository {

    @Inject
    private RecordsConfig recordsConfig;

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
        return recordsConfig.getRecordsPath().resolve(playerId + AppConstants.FILE_EXTENSION);
    }
}
