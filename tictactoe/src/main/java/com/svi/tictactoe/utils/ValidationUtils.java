package com.svi.tictactoe.utils;

import com.svi.tictactoe.constants.AppConstants;

import java.util.Locale;
import java.util.regex.Pattern;

/**
 * Format checks for request fields. All methods are null-safe.
 */
public final class ValidationUtils {

    private static final Pattern UUID_PATTERN = Pattern.compile(AppConstants.UUID_REGEX);

    private ValidationUtils() {
    }

    /** True if the value is a UUID in the standard 8-4-4-4-12 hex form. */
    public static boolean isValidUuid(String value) {
        return value != null && UUID_PATTERN.matcher(value).matches();
    }

    /**
     * UUIDs are case-insensitive, and so are Windows file names; storing them lower-case
     * keeps "ABC..." and "abc..." from becoming two entries for the same game.
     */
    public static String normalizeUuid(String value) {
        return value == null ? null : value.toLowerCase(Locale.ROOT);
    }

    /** True if the location is a grid cell 0-8. */
    public static boolean isValidLocation(Integer location) {
        return location != null
                && location >= AppConstants.MIN_LOCATION
                && location <= AppConstants.MAX_LOCATION;
    }

    /**
     * True if the name has no comma or line break (they would break the comma-delimited file)
     * and is 1-20 characters long after trimming.
     */
    public static boolean isValidPlayerName(String name) {
        if (name == null
                || name.contains(AppConstants.COMMA)
                || name.contains(AppConstants.LINE_FEED)
                || name.contains(AppConstants.CARRIAGE_RETURN)) {
            return false;
        }
        int length = name.trim().length();
        return length >= AppConstants.PLAYER_NAME_MIN_LENGTH
                && length <= AppConstants.PLAYER_NAME_MAX_LENGTH;
    }
}
