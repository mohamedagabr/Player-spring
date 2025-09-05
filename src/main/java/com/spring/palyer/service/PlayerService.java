package com.spring.palyer.service;

import com.spring.palyer.dto.PlayerDto;
import com.spring.palyer.mapper.PlayerMapper;
import com.spring.palyer.model.Player;
import com.spring.palyer.repository.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlayerService {

    private final PlayerRepository playerRepository;
    private final PlayerMapper playerMapper;

    public PlayerService(PlayerRepository playerRepository, PlayerMapper playerMapper) {
        this.playerRepository = playerRepository;
        this.playerMapper = playerMapper;
    }

    public PlayerDto addOrUpdatePlayer(PlayerDto playerDto) {
        Player player = playerMapper.toEntity(playerDto);
        Player savedPlayer = playerRepository.save(player);
        return playerMapper.toDto(savedPlayer);
    }

    public List<PlayerDto> getPlayers() {
        return playerRepository.findAll()
                .stream()
                .map(playerMapper::toDto)
                .toList();
    }

    public PlayerDto getPlayer(int id) {
        return playerRepository.findById(id)
                .map(playerMapper::toDto)
                .orElse(null);
    }
    public void deletePlayer(int id){
         playerRepository.deleteById(id);
    }
    public Player getPlayerByName(String playerName){
        return playerRepository.findByPlayerName(playerName);
    }
    public List<Player> getPlayerByNameContain(String playerName){
        return playerRepository.findByPlayerNameContaining(playerName);
    }
}

