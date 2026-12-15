package com.svi.tictactoe.constants;

/**
 * Application-wide constant values (records folder, file format, validation limits, CORS).
 */
public final class AppConstants {

    private AppConstants() {
        // constants only
    }

    // Records folder (context-param in WEB-INF/web.xml)
    public static final String RECORDS_PATH_PARAM = "records.path";
    public static final String DEFAULT_RECORDS_PATH = "C:/tictactoe/records";

    // Flat-file format
    public static final String FILE_EXTENSION = ".txt";
    public static final String DELIMITER = ",";
    public static final int MOVE_FIELD_COUNT = 6; // gameid,playerid,playerName,symbol,location,datesave

    // Date format of datesave: yyyy-MM-dd HH:mm:ss ("uuuu" is the year field that works with STRICT parsing)
    public static final String DATE_PATTERN = "uuuu-MM-dd HH:mm:ss";

    // Validation limits
    public static final String UUID_REGEX =
            "^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$";
    public static final int MIN_LOCATION = 0;
    public static final int MAX_LOCATION = 8;
    public static final int PLAYER_NAME_MIN_LENGTH = 1;
    public static final int PLAYER_NAME_MAX_LENGTH = 20;
    public static final String COMMA = ",";
    public static final String LINE_FEED = "\n";
    public static final String CARRIAGE_RETURN = "\r";

    // Pagination defaults for GET /players/{playerid}/games
    public static final int DEFAULT_PAGE = 1;
    public static final int DEFAULT_SIZE = 10;

    // Lock keys (one lock per game file / player file)
    public static final String GAME_LOCK_PREFIX = "game:";
    public static final String PLAYER_LOCK_PREFIX = "player:";

    // CORS
    public static final String CORS_ORIGIN_FRONTEND = "http://localhost:8080";
    public static final String CORS_ORIGIN_LIVE_SERVER = "http://127.0.0.1:5500";
    public static final String CORS_ALLOWED_METHODS = "GET, POST, OPTIONS";
    public static final String CORS_ALLOWED_HEADERS = "Content-Type";
    public static final String HEADER_ORIGIN = "Origin";
    public static final String HEADER_VARY = "Vary";
    public static final String HEADER_ALLOW_ORIGIN = "Access-Control-Allow-Origin";
    public static final String HEADER_ALLOW_METHODS = "Access-Control-Allow-Methods";
    public static final String HEADER_ALLOW_HEADERS = "Access-Control-Allow-Headers";
}
