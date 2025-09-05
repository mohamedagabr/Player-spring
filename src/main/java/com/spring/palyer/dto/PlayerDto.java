package com.spring.palyer.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PlayerDto {
    private  int playerId;
    private String playerName ;
    private String playerAddress ;
    private String playerNumber ;
    private String playerPhone ;
}
