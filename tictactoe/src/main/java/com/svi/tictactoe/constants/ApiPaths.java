package com.svi.tictactoe.constants;

public final class ApiPaths {
    private ApiPaths() {
    }

    private static final String SLASH = "/";

    public static final String REST = "rest";
    public static final String GAME = "game";
    public static final String PLAYER = "player";
    public static final String GAMES = "games";
    public static final String SAVE = "save";
    public static final String HEALTH = "health";

    public static final String GAME_ID = "gameid";
    public static final String PLAYER_ID = "playerid";
    public static final String PAGE = "page";
    public static final String SIZE = "size";

    public static final String GAME_ID_PATH = "{" + GAME_ID + "}";
    public static final String PLAYER_GAMES_PATH =
            "{" + PLAYER_ID + "}" + SLASH + GAMES;
}
