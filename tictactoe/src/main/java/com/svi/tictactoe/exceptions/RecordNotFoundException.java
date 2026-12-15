package com.svi.tictactoe.exceptions;

public class RecordNotFoundException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public RecordNotFoundException(String detail) {
        super(detail);
    }

    public RecordNotFoundException(String detail, Throwable cause) {
        super(detail, cause);
    }
}
