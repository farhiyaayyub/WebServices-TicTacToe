package com.svi.tictactoe.dto;

import javax.json.bind.annotation.JsonbPropertyOrder;
import java.util.ArrayList;
import java.util.List;

/**
 * Response of GET /api/v1/games/{gameid}: {"list": [...moves], "msg": "..."}.
 */
@JsonbPropertyOrder({"list", "msg"})
public class GameMovesResponse {

    private List<MoveResponse> list = new ArrayList<>();
    private String msg;

    public GameMovesResponse() {
    }

    public List<MoveResponse> getList() {
        return list;
    }

    public void setList(List<MoveResponse> list) {
        this.list = list;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }
}
