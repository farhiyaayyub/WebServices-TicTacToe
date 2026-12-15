package com.svi.tictactoe.utils;

import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.locks.ReentrantLock;

/**
 * One lock per record file, so writes to the same file never interleave
 * while different files can still be written in parallel.
 */
public final class LockUtils {

    private static final ConcurrentMap<String, ReentrantLock> LOCKS = new ConcurrentHashMap<>();

    private LockUtils() {
    }

    /**
     * Returns the lock for a key such as "game:&lt;gameid&gt;". Keys are lower-cased because
     * Windows file names are case-insensitive (ABC.txt and abc.txt are the same file).
     */
    public static ReentrantLock lockFor(String key) {
        return LOCKS.computeIfAbsent(key.toLowerCase(Locale.ROOT), k -> new ReentrantLock());
    }
}
