package com.svi.tictactoe.config;

import com.svi.tictactoe.constants.AppConstants;
import com.svi.tictactoe.utils.FileUtils;

import javax.inject.Inject;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.logging.Logger;

/**
 * Runs at startup: reads the records.path context-param from web.xml,
 * creates the folder if it is missing, and hands the path to RecordsConfig.
 */
@WebListener
public class RecordsPathListener implements ServletContextListener {

    private static final Logger LOGGER = Logger.getLogger(RecordsPathListener.class.getName());

    @Inject
    private RecordsConfig recordsConfig;

    @Override
    public void contextInitialized(ServletContextEvent event) {
        String value = event.getServletContext().getInitParameter(AppConstants.RECORDS_PATH_PARAM);
        if (value == null || value.trim().isEmpty()) {
            value = AppConstants.DEFAULT_RECORDS_PATH;
        }
        Path recordsPath = Paths.get(value.trim()).toAbsolutePath().normalize();
        FileUtils.createDirectories(recordsPath);
        recordsConfig.setRecordsPath(recordsPath);
        LOGGER.info("Tic Tac Toe records folder: " + recordsPath);
    }

    @Override
    public void contextDestroyed(ServletContextEvent event) {
        // nothing to clean up
    }
}
