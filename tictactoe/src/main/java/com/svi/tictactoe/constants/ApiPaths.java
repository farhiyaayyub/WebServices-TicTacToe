package com.svi.tictactoe.constants;

/**
 * Every URL path segment and parameter name used by the REST API.
 * Base URL: http://localhost:8081/api/v1
 */
public final class ApiPaths {

    private ApiPaths() {
        // constants only
    }

    private static final String SLASH = "/";

    // Path segments
    public static final String API = "api";
    public static final String V1 = "v1";
    public static final String PLAYERS = "players";
    public static final String GAMES = "games";
    public static final String SAVE = "save";
    public static final String HEALTH = "health";

    // Path and query parameter names
    public static final String GAME_ID = "gameid";
    public static final String PLAYER_ID = "playerid";
    public static final String PAGE = "page";
    public static final String SIZE = "size";

    // Combined paths used by the controllers
    public static final String V1_HEALTH = V1 + SLASH + HEALTH;           // v1/health
    public static final String V1_GAMES = V1 + SLASH + GAMES;             // v1/games
    public static final String V1_PLAYERS = V1 + SLASH + PLAYERS;         // v1/players
    public static final String GAME_ID_PATH = "{" + GAME_ID + "}";        // {gameid}
    public static final String PLAYER_GAMES_PATH =
            "{" + PLAYER_ID + "}" + SLASH + GAMES;                        // {playerid}/games
}
