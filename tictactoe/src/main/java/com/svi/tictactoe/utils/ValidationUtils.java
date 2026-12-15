package com.svi.tictactoe.utils;

import com.svi.tictactoe.constants.AppConstants;

import java.util.Locale;
import java.util.regex.Pattern;

public final class ValidationUtils {
    private static final Pattern UUID_PATTERN = Pattern.compile(AppConstants.UUID_REGEX);

    private ValidationUtils() {
    }

    public static boolean isValidUuid(String value) {
        return value != null && UUID_PATTERN.matcher(value).matches();
    }

    public static String normalizeUuid(String value) {
        return value == null ? null : value.toLowerCase(Locale.ROOT);
    }

    public static boolean isValidLocation(Integer location) {
        return location != null
                && location >= AppConstants.MIN_LOCATION
                && location <= AppConstants.MAX_LOCATION;
    }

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
