package com.svi.tictactoe.service.impl;

import com.svi.tictactoe.constants.AppConstants;
import com.svi.tictactoe.dto.GameIdResponse;
import com.svi.tictactoe.dto.PlayerGamesResponse;
import com.svi.tictactoe.enums.ErrorMessage;
import com.svi.tictactoe.exceptions.InvalidRecordException;
import com.svi.tictactoe.exceptions.RecordNotFoundException;
import com.svi.tictactoe.repository.PlayerRepository;
import com.svi.tictactoe.service.PlayerService;
import com.svi.tictactoe.utils.ValidationUtils;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

/**
 * Returns a player's games, optionally paginated.
 */
@ApplicationScoped
public class PlayerServiceImpl implements PlayerService {

    @Inject
    private PlayerRepository playerRepository;

    @Override
    public PlayerGamesResponse getPlayerGames(String playerId, String page, String size) {
        if (!ValidationUtils.isValidUuid(playerId)) {
            throw new RecordNotFoundException("Invalid player ID: " + playerId);
        }
        boolean paginated = page != null || size != null;
        int pageNumber = parsePositive(page, AppConstants.DEFAULT_PAGE);
        int pageSize = parsePositive(size, AppConstants.DEFAULT_SIZE);

        // LinkedHashSet keeps file order and drops duplicates, so each game is listed once.
        List<String> gameIds = new ArrayList<>(new LinkedHashSet<>(
                playerRepository.findGameIds(ValidationUtils.normalizeUuid(playerId))));
        int total = gameIds.size();

        List<String> pageIds;
        if (paginated) {
            long from = (long) (pageNumber - 1) * pageSize;
            if (from >= total) {
                pageIds = new ArrayList<>();
            } else {
                int to = (int) Math.min(from + pageSize, total);
                pageIds = gameIds.subList((int) from, to);
            }
        } else {
            // No paging parameters: return every game as one page.
            pageIds = gameIds;
            pageNumber = AppConstants.DEFAULT_PAGE;
            pageSize = total;
        }

        PlayerGamesResponse response = new PlayerGamesResponse();
        for (String gameId : pageIds) {
            response.getList().add(new GameIdResponse(gameId));
        }
        response.setPage(pageNumber);
        response.setSize(pageSize);
        response.setTotal(total);
        response.setMsg(ErrorMessage.RECORDS_FOUND.getMessage());
        return response;
    }

    /** Returns the default when the parameter is absent; 400 when it is not a whole number >= 1. */
    private int parsePositive(String value, int defaultValue) {
        if (value == null) {
            return defaultValue;
        }
        int number;
        try {
            number = Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            throw new InvalidRecordException("Not a whole number: " + value);
        }
        if (number < 1) {
            throw new InvalidRecordException("page and size must be at least 1.");
        }
        return number;
    }
}
