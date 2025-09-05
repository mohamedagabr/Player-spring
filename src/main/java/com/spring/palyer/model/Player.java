package com.spring.palyer.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "players")
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "player_id")
    private int playerId ;
    @Column(name = "player_name")
    private String playerName ;
    @Column(name = "player_address")
    private String playerAddress ;
    @Column(name = "player_number")
    private String playerNumber ;
    @Column(name = "player_phone")
    private String playerPhone ;


}
