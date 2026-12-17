package com.svi.util;

import com.svi.exception.RecordNotFoundException;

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

public final class FileUtils {
    private FileUtils() {
    }

    public static void createDirectories(Path folder) {
        try {
            Files.createDirectories(folder);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not create folder " + folder, e);
        }
    }

    public static List<String> readLinesIfExists(Path file) {
        if (!Files.exists(file)) {
            return Collections.emptyList();
        }
        try {
            return readLines(file);
        } catch (RecordNotFoundException e) {
            return Collections.emptyList();
        }
    }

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
