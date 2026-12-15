package com.svi.exception;

public class InvalidRecordException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public InvalidRecordException(String detail) {
        super(detail);
    }
}
