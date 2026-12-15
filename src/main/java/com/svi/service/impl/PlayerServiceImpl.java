package com.svi.service.impl;

import com.svi.constant.AppConstants;
import com.svi.dto.response.PlayerGamesResponse;
import com.svi.enums.ResponseMessage;
import com.svi.mapper.PlayerGamesMapper;
import com.svi.repository.PlayerRepository;
import com.svi.service.PlayerService;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class PlayerServiceImpl implements PlayerService {
    private final PlayerRepository playerRepository;
    private final PlayerGamesMapper playerGamesMapper;

    @Inject
    public PlayerServiceImpl(PlayerRepository playerRepository, PlayerGamesMapper playerGamesMapper) {
        this.playerRepository = playerRepository;
        this.playerGamesMapper = playerGamesMapper;
    }

    protected PlayerServiceImpl() {
        this(null, null);
    }

    @Override
    public PlayerGamesResponse getPlayerGames(UUID playerId, Integer page, Integer size) {
        List<String> gameIds = new ArrayList<>(new LinkedHashSet<>(
                playerRepository.findGameIds(playerId.toString())));
        String msg = ResponseMessage.RECORDS_FOUND.getMessage();

        if (page == null && size == null) {
            return playerGamesMapper.toPlayerGamesResponse(gameIds, null, null, null, msg);
        }

        int pageNumber = page == null ? AppConstants.DEFAULT_PAGE : page;
        int pageSize = size == null ? AppConstants.DEFAULT_SIZE : size;
        int total = gameIds.size();
        long from = (long) (pageNumber - 1) * pageSize;
        List<String> pageIds = from >= total
                ? Collections.<String>emptyList()
                : gameIds.subList((int) from, (int) Math.min(from + pageSize, total));
        return playerGamesMapper.toPlayerGamesResponse(pageIds, pageNumber, pageSize, total, msg);
    }
}
