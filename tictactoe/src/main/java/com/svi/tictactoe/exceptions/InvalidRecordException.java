package com.svi.tictactoe.exceptions;

/**
 * Thrown when a request is invalid. Mapped to 400 "Record could not be saved."
 * The detail message is only logged on the server, never sent to the client.
 */
public class InvalidRecordException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public InvalidRecordException(String detail) {
        super(detail);
    }
}
