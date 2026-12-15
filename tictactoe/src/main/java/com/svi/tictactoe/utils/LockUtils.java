package com.svi.tictactoe.utils;

import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.locks.ReentrantLock;

public final class LockUtils {
    private static final ConcurrentMap<String, ReentrantLock> LOCKS = new ConcurrentHashMap<>();

    private LockUtils() {
    }

    public static ReentrantLock lockFor(String key) {
        return LOCKS.computeIfAbsent(key.toLowerCase(Locale.ROOT), k -> new ReentrantLock());
    }
}
