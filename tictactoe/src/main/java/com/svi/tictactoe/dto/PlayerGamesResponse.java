package com.svi.tictactoe.dto;

import javax.json.bind.annotation.JsonbPropertyOrder;
import java.util.ArrayList;
import java.util.List;

/**
 * Response of GET /api/v1/players/{playerid}/games:
 * {"list": [{"gameid": "..."}], "page": 1, "size": 10, "total": N, "msg": "..."}.
 */
@JsonbPropertyOrder({"list", "page", "size", "total", "msg"})
public class PlayerGamesResponse {

    private List<GameIdResponse> list = new ArrayList<>();
    private int page;
    private int size;
    private int total;
    private String msg;

    public PlayerGamesResponse() {
    }

    public List<GameIdResponse> getList() {
        return list;
    }

    public void setList(List<GameIdResponse> list) {
        this.list = list;
    }

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }
}
