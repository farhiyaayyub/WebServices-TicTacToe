package com.svi.dto.request;

import com.svi.constant.AppConstants;
import com.svi.validation.ValidDateTime;
import com.svi.validation.ValidPlayerName;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

public class SaveMoveRequest {
    @NotNull
    @Pattern(regexp = AppConstants.UUID_REGEX)
    private String gameid;

    @NotNull
    @Pattern(regexp = AppConstants.UUID_REGEX)
    private String playerid;

    @NotNull
    @ValidPlayerName
    private String playerName;

    @NotNull
    @Pattern(regexp = AppConstants.SYMBOL_REGEX)
    private String symbol;

    @NotNull
    @Min(AppConstants.MIN_LOCATION)
    @Max(AppConstants.MAX_LOCATION)
    private Integer location;

    @NotNull
    @ValidDateTime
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
