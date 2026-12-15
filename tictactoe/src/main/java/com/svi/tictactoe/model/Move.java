package com.svi.tictactoe.model;

import com.svi.tictactoe.enums.Symbol;

import java.time.LocalDateTime;

/**
 * One move of a game, as stored in records/&lt;gameid&gt;.txt.
 */
public class Move {

    private String gameId;
    private String playerId;
    private String playerName;
    private Symbol symbol;
    private int location;
    private LocalDateTime dateSave;

    public Move() {
    }

    public Move(String gameId, String playerId, String playerName, Symbol symbol,
                int location, LocalDateTime dateSave) {
        this.gameId = gameId;
        this.playerId = playerId;
        this.playerName = playerName;
        this.symbol = symbol;
        this.location = location;
        this.dateSave = dateSave;
    }

    public String getGameId() {
        return gameId;
    }

    public void setGameId(String gameId) {
        this.gameId = gameId;
    }

    public String getPlayerId() {
        return playerId;
    }

    public void setPlayerId(String playerId) {
        this.playerId = playerId;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public Symbol getSymbol() {
        return symbol;
    }

    public void setSymbol(Symbol symbol) {
        this.symbol = symbol;
    }

    public int getLocation() {
        return location;
    }

    public void setLocation(int location) {
        this.location = location;
    }

    public LocalDateTime getDateSave() {
        return dateSave;
    }

    public void setDateSave(LocalDateTime dateSave) {
        this.dateSave = dateSave;
    }
}
