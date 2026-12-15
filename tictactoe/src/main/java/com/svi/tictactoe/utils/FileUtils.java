package com.svi.tictactoe.utils;

import com.svi.tictactoe.exceptions.RecordNotFoundException;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Low-level flat-file helpers (UTF-8). Only repositories and the startup listener call these.
 */
public final class FileUtils {

    private FileUtils() {
    }

    /**
     * Creates the folder (and any parents) if it does not exist yet.
     */
    public static void createDirectories(Path folder) {
        try {
            Files.createDirectories(folder);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not create folder " + folder, e);
        }
    }

    /**
     * Reads all non-blank lines of a file.
     *
     * @throws RecordNotFoundException if the file does not exist (also when it was deleted while running)
     */
    public static List<String> readLines(Path file) {
        List<String> lines;
        try {
            lines = Files.readAllLines(file, StandardCharsets.UTF_8);
        } catch (NoSuchFileException | FileNotFoundException e) {
            throw new RecordNotFoundException("File not found: " + file.getFileName(), e);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not read " + file, e);
        }
        List<String> result = new ArrayList<>();
        for (String line : lines) {
            if (!line.trim().isEmpty()) {
                result.add(line);
            }
        }
        return result;
    }

    /**
     * Appends one line to a file, creating the file (and the folder, if it was deleted) when missing.
     * Never overwrites existing content.
     */
    public static void appendLine(Path file, String line) {
        try {
            Path parent = file.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            Files.write(file, Collections.singletonList(line), StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not write " + file, e);
        }
    }
}
