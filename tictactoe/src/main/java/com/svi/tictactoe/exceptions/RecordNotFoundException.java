package com.svi.tictactoe.exceptions;

/**
 * Thrown when a game or player file does not exist. Mapped to 404 "Record not found."
 */
public class RecordNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public RecordNotFoundException(String detail) {
        super(detail);
    }

    public RecordNotFoundException(String detail, Throwable cause) {
        super(detail, cause);
    }
}
