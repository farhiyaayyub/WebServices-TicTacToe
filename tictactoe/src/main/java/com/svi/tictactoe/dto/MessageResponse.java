package com.svi.tictactoe.dto;

/**
 * Response body that only carries a message: {"msg": "..."}.
 */
public class MessageResponse {

    private String msg;

    public MessageResponse() {
    }

    public MessageResponse(String msg) {
        this.msg = msg;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }
}
