package com.svi.tictactoe.dto;

import javax.json.bind.annotation.JsonbPropertyOrder;
import java.util.ArrayList;
import java.util.List;

@JsonbPropertyOrder({"list", "page", "size", "total", "msg"})
public class PlayerGamesResponse {
    private List<GameIdResponse> list = new ArrayList<>();
    private Integer page;
    private Integer size;
    private Integer total;
    private String msg;

    public PlayerGamesResponse() {
    }

    public List<GameIdResponse> getList() {
        return list;
    }

    public void setList(List<GameIdResponse> list) {
        this.list = list;
    }

    public Integer getPage() {
        return page;
    }

    public void setPage(Integer page) {
        this.page = page;
    }

    public Integer getSize() {
        return size;
    }

    public void setSize(Integer size) {
        this.size = size;
    }

    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }
}
