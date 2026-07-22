package com.spring.amin.core.amin_spring.controller;

import com.spring.amin.core.amin_spring.model.Player;
//http://lacalhost:8080/players

import com.spring.amin.core.amin_spring.service.PlayerService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PlayerController {


    private PlayerService playerService;

    @Autowired
    public PlayerController (PlayerService playerService){
        this.playerService = playerService;

    }
    @GetMapping("/player")
    public List<Player> getPlayers()
    {
        return playerService.getPlayers();
    }
    @PostMapping("/player")
    public Player addPlayer(Player player){
        return playerService.addPlayer(player);
    }

    @PutMapping("/player")
    public Player modifyPlayer(Player player){
        return playerService.modifyPlayer(player);
    }

    @GetMapping("/player")
    public Player getPlayerById(Long id){
        return playerService.getPlayerById(id);
    }

    @DeleteMapping("/player")
    public void removePlayerById(Long id){
        playerService.removePlayerById(id);
    }

}
