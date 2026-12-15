package com.svi.tictactoe.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * Request body of POST /api/v1/games/save.
 * Format rules (UUID, X/O, 0-8, date, name) are checked in the service layer.
 */
public class SaveMoveRequest {

    @NotBlank
    private String gameid;

    @NotBlank
    private String playerid;

    @NotBlank
    private String playerName;

    @NotBlank
    private String symbol;

    @NotNull
    private Integer location;

    @NotBlank
    private String datesave;

    public SaveMoveRequest() {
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

    public Integer getLocation() {
        return location;
    }

    public void setLocation(Integer location) {
        this.location = location;
    }

    public String getDatesave() {
        return datesave;
    }

    public void setDatesave(String datesave) {
        this.datesave = datesave;
    }
}
