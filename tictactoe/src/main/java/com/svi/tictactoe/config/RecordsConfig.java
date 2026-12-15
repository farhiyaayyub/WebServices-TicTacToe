package com.svi.tictactoe.config;

import javax.enterprise.context.ApplicationScoped;
import java.nio.file.Path;

/**
 * Holds the records folder. Filled once at startup by RecordsPathListener, read by the repositories.
 */
@ApplicationScoped
public class RecordsConfig {

    private volatile Path recordsPath;

    public Path getRecordsPath() {
        if (recordsPath == null) {
            throw new IllegalStateException("Records folder has not been initialised.");
        }
        return recordsPath;
    }

    public void setRecordsPath(Path recordsPath) {
        this.recordsPath = recordsPath;
    }
}
