package com.spring.amin.core.amin_spring.service;

import com.spring.amin.core.amin_spring.model.Player;

import java.util.List;

public interface PlayerService {
     List<Player> getPlayers();
     Player addPlayer(Player player);
    Player modifyPlayer(Player player);
    Player getPlayerById(Long id);
    void removePlayerById(Long id);

}
