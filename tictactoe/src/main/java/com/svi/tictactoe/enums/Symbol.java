package com.svi.tictactoe.enums;

/**
 * Symbol a player places on the grid.
 */
public enum Symbol {
    X,
    O;

    /**
     * Returns the symbol whose name is exactly the given value ("X" or "O"), or null if none matches.
     */
    public static Symbol fromValue(String value) {
        for (Symbol symbol : values()) {
            if (symbol.name().equals(value)) {
                return symbol;
            }
        }
        return null;
    }
}
