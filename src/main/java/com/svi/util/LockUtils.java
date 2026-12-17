package com.svi.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Supplier;

/**
 * One lock per record file. A lock exists only while a thread holds it or waits for it, so the
 * map never keeps a lock for a file that nobody is using.
 */
public final class LockUtils {
    private static final ConcurrentMap<String, CountedLock> LOCKS = new ConcurrentHashMap<>();

    private LockUtils() {
    }

    public static <T> T withLock(String key, Supplier<T> action) {
        return withLocks(Collections.singletonList(key), action);
    }

    public static void runWithLock(String key, Runnable action) {
        runWithLocks(Collections.singletonList(key), action);
    }

    public static void runWithLocks(Collection<String> keys, Runnable action) {
        withLocks(keys, () -> {
            action.run();
            return null;
        });
    }

    /**
     * Takes the locks of all keys, always in the same (sorted) order so that two requests that
     * need the same two files can never wait for each other forever.
     */
    public static <T> T withLocks(Collection<String> keys, Supplier<T> action) {
        TreeSet<String> ordered = new TreeSet<>();
        for (String key : keys) {
            ordered.add(key.toLowerCase(Locale.ROOT));
        }
        List<String> held = new ArrayList<>();
        try {
            for (String key : ordered) {
                acquire(key);
                held.add(key);
            }
            return action.get();
        } finally {
            for (int i = held.size() - 1; i >= 0; i--) {
                release(held.get(i));
            }
        }
    }

    private static void acquire(String key) {
        CountedLock counted = LOCKS.compute(key, (name, existing) -> {
            CountedLock lock = existing == null ? new CountedLock() : existing;
            lock.users++;
            return lock;
        });
        counted.lock.lock();
    }

    private static void release(String key) {
        CountedLock counted = LOCKS.get(key);
        counted.lock.unlock();
        LOCKS.computeIfPresent(key, (name, existing) -> --existing.users == 0 ? null : existing);
    }

    private static final class CountedLock {
        private final ReentrantLock lock = new ReentrantLock();
        private int users;
    }
}
