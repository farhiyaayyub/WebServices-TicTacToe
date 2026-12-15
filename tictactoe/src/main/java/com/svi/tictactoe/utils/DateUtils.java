package com.svi.tictactoe.utils;

import com.svi.tictactoe.constants.AppConstants;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

/**
 * Parses and formats datesave values (yyyy-MM-dd HH:mm:ss).
 */
public final class DateUtils {

    // STRICT rejects impossible dates such as 2021-02-30 or 25:00:00
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern(AppConstants.DATE_PATTERN).withResolverStyle(ResolverStyle.STRICT);

    private DateUtils() {
    }

    /**
     * Returns the parsed date, or null if the value is null or not in the exact format.
     */
    public static LocalDateTime tryParse(String value) {
        if (value == null) {
            return null;
        }
        try {
            return LocalDateTime.parse(value, FORMATTER);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    public static String format(LocalDateTime dateTime) {
        return dateTime.format(FORMATTER);
    }
}
