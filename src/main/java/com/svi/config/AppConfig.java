package com.svi.config;

import com.svi.constant.AppConstants;
import com.svi.util.FileUtils;

import javax.enterprise.context.ApplicationScoped;
import javax.enterprise.context.Initialized;
import javax.enterprise.event.Observes;
import javax.servlet.ServletContext;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@ApplicationScoped
public class AppConfig {
    private static final Logger LOGGER = Logger.getLogger(AppConfig.class.getName());
    private static final Pattern PLACEHOLDER = Pattern.compile("\\$\\{([^}]+)}");

    private volatile Path recordsPath;
    private volatile Set<String> allowedOrigins = Collections.emptySet();

    void onStartup(@Observes @Initialized(ApplicationScoped.class) ServletContext context) {
        String path = resolve(context, AppConstants.RECORDS_PATH_PROPERTY,
                AppConstants.RECORDS_PATH_ENV, AppConstants.RECORDS_PATH_PARAM);
        if (path == null) {
            path = expandPlaceholders(AppConstants.DEFAULT_RECORDS_PATH);
        }
        recordsPath = Paths.get(path).toAbsolutePath().normalize();
        FileUtils.createDirectories(recordsPath);

        String origins = resolve(context, AppConstants.CORS_ORIGINS_PROPERTY,
                AppConstants.CORS_ORIGINS_ENV, AppConstants.CORS_ORIGINS_PARAM);
        allowedOrigins = parseList(origins);

        LOGGER.info("Tic Tac Toe records folder: " + recordsPath);
        LOGGER.info("Tic Tac Toe allowed CORS origins: " + allowedOrigins);
    }

    public Path getRecordsPath() {
        if (recordsPath == null) {
            throw new IllegalStateException("Records folder has not been initialised.");
        }
        return recordsPath;
    }

    public Set<String> getAllowedOrigins() {
        return allowedOrigins;
    }

    private static String resolve(ServletContext context, String property, String env, String param) {
        String[] candidates = {System.getProperty(property), System.getenv(env), context.getInitParameter(param)};
        for (String value : candidates) {
            if (value != null && !value.trim().isEmpty()) {
                return expandPlaceholders(value.trim());
            }
        }
        return null;
    }

    private static String expandPlaceholders(String value) {
        Matcher matcher = PLACEHOLDER.matcher(value);
        StringBuffer result = new StringBuffer();
        while (matcher.find()) {
            String name = matcher.group(1);
            String replacement = System.getProperty(name, System.getenv(name));
            matcher.appendReplacement(result, Matcher.quoteReplacement(
                    replacement == null ? matcher.group() : replacement));
        }
        matcher.appendTail(result);
        return result.toString();
    }

    private static Set<String> parseList(String value) {
        Set<String> items = new LinkedHashSet<>();
        if (value != null) {
            for (String item : value.split(AppConstants.DELIMITER)) {
                if (!item.trim().isEmpty()) {
                    items.add(item.trim());
                }
            }
        }
        return Collections.unmodifiableSet(items);
    }
}
