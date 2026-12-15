package com.svi.tictactoe.dto;

import javax.json.bind.annotation.JsonbPropertyOrder;

/**
 * One move in the response of GET /api/v1/games/{gameid}.
 */
@JsonbPropertyOrder({"gameid", "playerid", "playerName", "symbol", "location", "datesave"})
public class MoveResponse {

    private String gameid;
    private String playerid;
    private String playerName;
    private String symbol;
    private int location;
    private String datesave;

    public MoveResponse() {
    }

    public String getGameid() {
        return gameid;
    }

    public void setGameid(String gameid) {
        this.gameid = gameid;
    }

    public String getPlayerid() {
        return playerid;
    }

    public void setPlayerid(String playerid) {
        this.playerid = playerid;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public int getLocation() {
        return location;
    }

    public void setLocation(int location) {
        this.location = location;
    }

    public String getDatesave() {
        return datesave;
    }

    public void setDatesave(String datesave) {
        this.datesave = datesave;
    }
}
