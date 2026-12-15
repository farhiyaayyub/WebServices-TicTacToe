package com.svi.mapper;

import com.svi.dto.response.GameIdResponse;
import com.svi.dto.response.PlayerGamesResponse;

import javax.enterprise.context.ApplicationScoped;
import java.util.List;

@ApplicationScoped
public class PlayerGamesMapper {

    public GameIdResponse toGameIdResponse(String gameId) {
        return new GameIdResponse(gameId);
    }

    public PlayerGamesResponse toPlayerGamesResponse(List<String> gameIds, Integer page, Integer size,
                                                     Integer total, String msg) {
        PlayerGamesResponse response = new PlayerGamesResponse();
        for (String gameId : gameIds) {
            response.getList().add(toGameIdResponse(gameId));
        }
        response.setPage(page);
        response.setSize(size);
        response.setTotal(total);
        response.setMsg(msg);
        return response;
    }
}
