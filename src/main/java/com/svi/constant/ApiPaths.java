package com.svi.constant;

public final class ApiPaths {
    private ApiPaths() {
    }

    private static final String SLASH = "/";

    public static final String API_V1 = "api/v1";
    public static final String GAMES = "games";
    public static final String PLAYERS = "players";
    public static final String SAVE = "save";
    public static final String HEALTH = "health";

    public static final String GAME_ID = "gameid";
    public static final String PLAYER_ID = "playerid";
    public static final String PAGE = "page";
    public static final String SIZE = "size";

    public static final String GAME_ID_PATH = "{" + GAME_ID + "}";
    public static final String PLAYER_GAMES_PATH = "{" + PLAYER_ID + "}" + SLASH + GAMES;
}
