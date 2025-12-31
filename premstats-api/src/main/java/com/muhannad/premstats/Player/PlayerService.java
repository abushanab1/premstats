package com.muhannad.premstats.Player;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.transaction.Transactional;

@Component
public class PlayerService {
    private final PlayerRepository playerRepository;

    @Autowired
    public PlayerService(PlayerRepository playerRepository){
        this.playerRepository = playerRepository;
    }

    public List<Player> getPlayers(){
        return playerRepository.findAll();
    }

    public List<Player> getPlayersFromTeam(String teamName){
        return playerRepository.findAll().stream().filter(player -> teamName.equals(player.getTeam())).collect(Collectors.toList());
    }

    public List<Player> getPlayersByName(String searchText){
        return playerRepository.findAll().stream().filter(player -> player.getName().toLowerCase().contains(searchText.toLowerCase())).collect(Collectors.toList());
    }
    
    public List<Player> getPlayerByPos(String serachText){
        return playerRepository.findAll().stream().filter(player -> player.getPos().toLowerCase().contains(serachText.toLowerCase())).collect(Collectors.toList());
    }
    public List<Player> getPlayersByNation(String serachText){
        return playerRepository.findAll().stream().filter(player -> player.getNation().toLowerCase().contains(serachText.toLowerCase())).collect(Collectors.toList());
    }
    public List<Player> getPlayersByTeamAndPosistion(String team, String position){
        return playerRepository.findAll().stream().filter(player -> team.equals(player.getTeam()) && position.equals(player.getPos())).collect(Collectors.toList());
    }

    public Player addPlayer(Player player){
        playerRepository.save(player);
        return player;
    }

    public Player updatePlayer (Player updatPlayer){
        Optional<Player> existingPlayer = playerRepository.findByName(updatPlayer.getName());

        if (existingPlayer.isPresent()){
            Player playerToUpdate = existingPlayer.get();
            playerToUpdate.setName(updatPlayer.getName());
            playerToUpdate.setTeam(updatPlayer.getTeam());
            playerToUpdate.setPos(updatPlayer.getPos());
            playerToUpdate.setNation(updatPlayer.getNation());

            playerRepository.save(playerToUpdate);
            return playerToUpdate;
        }
        return null;

    }

    @Transactional
    public void deleteByName (String playerName){
        playerRepository.deleteByName(playerName);
    }
        

}
