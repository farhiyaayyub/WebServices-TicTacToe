package com.svi.tictactoe.service.impl;

import com.svi.tictactoe.constants.AppConstants;
import com.svi.tictactoe.dto.PlayerGamesResponse;
import com.svi.tictactoe.enums.ErrorMessage;
import com.svi.tictactoe.exceptions.InvalidRecordException;
import com.svi.tictactoe.exceptions.RecordNotFoundException;
import com.svi.tictactoe.mappers.PlayerGamesMapper;
import com.svi.tictactoe.repository.PlayerRepository;
import com.svi.tictactoe.service.PlayerService;
import com.svi.tictactoe.utils.ValidationUtils;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

@ApplicationScoped
public class PlayerServiceImpl implements PlayerService {
    @Inject
    private PlayerRepository playerRepository;

    @Inject
    private PlayerGamesMapper playerGamesMapper;

    @Override
    public PlayerGamesResponse getPlayerGames(String playerId, String page, String size) {
        if (!ValidationUtils.isValidUuid(playerId)) {
            throw new RecordNotFoundException("Invalid player ID: " + playerId);
        }
        boolean paginated = page != null || size != null;
        int pageNumber = parsePositive(page, AppConstants.DEFAULT_PAGE);
        int pageSize = parsePositive(size, AppConstants.DEFAULT_SIZE);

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
            pageIds = gameIds;
            pageNumber = AppConstants.DEFAULT_PAGE;
            pageSize = total;
        }

        return playerGamesMapper.toPlayerGamesResponse(pageIds, pageNumber, pageSize, total,
                ErrorMessage.RECORDS_FOUND.getMessage());
    }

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
