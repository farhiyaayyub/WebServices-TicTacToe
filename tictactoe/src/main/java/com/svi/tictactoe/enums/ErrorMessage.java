package com.svi.tictactoe.enums;

/**
 * Every HTTP status code and "msg" text the web service returns.
 */
public enum ErrorMessage {
    OK(200, "OK"),
    RECORD_SAVED(200, "Record saved."),
    RECORDS_FOUND(200, "Records found."),
    RECORD_NOT_SAVED(400, "Record could not be saved."),
    RECORD_NOT_FOUND(404, "Record not found."),
    SERVER_ERROR(500, "The server ran into an unexpected exception.");

    private final int status;
    private final String message;

    ErrorMessage(int status, String message) {
        this.status = status;
        this.message = message;
    }

    public int getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}
