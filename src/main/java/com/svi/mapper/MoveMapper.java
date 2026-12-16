package com.svi.mapper;

import com.svi.dto.request.SaveMoveRequest;
import com.svi.dto.response.GameMovesResponse;
import com.svi.dto.response.MoveResponse;
import com.svi.enums.Symbol;
import com.svi.model.Move;
import com.svi.util.DateUtils;

import javax.enterprise.context.ApplicationScoped;
import java.util.List;
import java.util.Locale;

@ApplicationScoped
public class MoveMapper {

    public Move toMove(SaveMoveRequest request) {
        return new Move(
                request.getGameid().toLowerCase(Locale.ROOT),
                request.getPlayerid().toLowerCase(Locale.ROOT),
                request.getPlayerName().trim(),
                Symbol.valueOf(request.getSymbol()),
                request.getLocation(),
                DateUtils.tryParse(request.getDatesave()));
    }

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
