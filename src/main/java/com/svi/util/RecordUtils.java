package com.svi.util;

import com.svi.constant.AppConstants;

import java.util.List;
import java.util.regex.Pattern;

/**
 * Game files and player files share the records folder, so a file name alone does not say which
 * kind a file is. Its first line does: a player file holds one gameid per line, a game file holds
 * comma-separated moves.
 */
public final class RecordUtils {
    private static final Pattern ID_LINE = Pattern.compile(AppConstants.UUID_REGEX);

    private RecordUtils() {
    }

    public static boolean isPlayerFile(List<String> lines) {
        return !lines.isEmpty() && ID_LINE.matcher(lines.get(0).trim()).matches();
    }

    public static boolean isGameFile(List<String> lines) {
        return !lines.isEmpty() && !isPlayerFile(lines);
    }
}
