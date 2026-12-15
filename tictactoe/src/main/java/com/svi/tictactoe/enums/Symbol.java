package com.svi.tictactoe.enums;

public enum Symbol {
    X,
    O;

    public static Symbol fromValue(String value) {
        for (Symbol symbol : values()) {
            if (symbol.name().equals(value)) {
                return symbol;
            }
        }
        return null;
    }
}
