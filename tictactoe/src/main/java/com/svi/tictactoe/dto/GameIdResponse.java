package com.svi.tictactoe.dto;

/**
 * One entry in the list of a player's games: {"gameid": "..."}.
 */
public class GameIdResponse {

    private String gameid;

    public GameIdResponse() {
    }

    public GameIdResponse(String gameid) {
        this.gameid = gameid;
    }

    public String getGameid() {
        return gameid;
    }

    public void setGameid(String gameid) {
        this.gameid = gameid;
    }
}
