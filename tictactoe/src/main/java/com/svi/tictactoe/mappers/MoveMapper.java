package com.svi.tictactoe.mappers;

import com.svi.tictactoe.dto.GameMovesResponse;
import com.svi.tictactoe.dto.MoveResponse;
import com.svi.tictactoe.model.Move;
import com.svi.tictactoe.utils.DateUtils;

import javax.enterprise.context.ApplicationScoped;
import java.util.List;

@ApplicationScoped
public class MoveMapper {

    public MoveResponse toMoveResponse(Move move) {
        MoveResponse response = new MoveResponse();
        response.setGameid(move.getGameId());
        response.setPlayerid(move.getPlayerId());
        response.setPlayerName(move.getPlayerName());
        response.setSymbol(move.getSymbol().name());
        response.setLocation(move.getLocation());
        response.setDatesave(DateUtils.format(move.getDateSave()));
        return response;
    }

    public GameMovesResponse toGameMovesResponse(List<Move> moves, String msg) {
        GameMovesResponse response = new GameMovesResponse();
        for (Move move : moves) {
            response.getList().add(toMoveResponse(move));
        }
        response.setMsg(msg);
        return response;
    }
}
