package com.spring.palyer.repository;
import com.spring.palyer.model.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PlayerRepository extends JpaRepository<Player,Integer> {
    Player findByPlayerName (String playerName);
    List<Player> findByPlayerNameContaining (String playerName);
}
