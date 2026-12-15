package com.svi.tictactoe.constants;

public final class AppConstants {
    private AppConstants() {
    }

    public static final String RECORDS_PATH_PARAM = "records.path";
    public static final String DEFAULT_RECORDS_PATH = "C:/tictactoe/records";

    public static final String FILE_EXTENSION = ".txt";
    public static final String DELIMITER = ",";
    public static final int MOVE_FIELD_COUNT = 6;

    public static final String DATE_PATTERN = "uuuu-MM-dd HH:mm:ss";

    public static final String UUID_REGEX =
            "^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$";
    public static final int MIN_LOCATION = 0;
    public static final int MAX_LOCATION = 8;
    public static final int PLAYER_NAME_MIN_LENGTH = 1;
    public static final int PLAYER_NAME_MAX_LENGTH = 20;
    public static final String COMMA = ",";
    public static final String LINE_FEED = "\n";
    public static final String CARRIAGE_RETURN = "\r";

    public static final int DEFAULT_PAGE = 1;
    public static final int DEFAULT_SIZE = 10;

    public static final String GAME_LOCK_PREFIX = "game:";
    public static final String PLAYER_LOCK_PREFIX = "player:";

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
