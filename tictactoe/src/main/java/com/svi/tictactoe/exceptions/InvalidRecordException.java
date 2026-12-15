package com.svi.tictactoe.exceptions;

public class InvalidRecordException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public InvalidRecordException(String detail) {
        super(detail);
    }
}
