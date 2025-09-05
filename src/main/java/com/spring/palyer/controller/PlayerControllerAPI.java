//package com.spring.palyer.controller;
//import com.spring.palyer.dto.PlayerDto;
//import com.spring.palyer.model.Player;
//import com.spring.palyer.service.PlayerService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import java.util.List;
//@RestController
//@RequestMapping("/api/players")
//public class PlayerController {
//
//    private final PlayerService playerService ;
//
//    public PlayerController(PlayerService playerService) {
//        this.playerService = playerService;
//    }
//    // GET all players
//    @GetMapping()
//    public ResponseEntity<List<PlayerDto>> getPlayers(){
//        return ResponseEntity.ok(playerService.getPlayers());
//    }
//
//  @GetMapping("/{id}")
//  public ResponseEntity<PlayerDto> getPlayer(@PathVariable int id){
//    PlayerDto playerDto = playerService.getPlayer(id);
//    if (playerDto != null){
//        return ResponseEntity.ok(playerDto);
//    }else{
//        return ResponseEntity.notFound().build();
//    }
//  }
//
//    // Use DTO   data transfer object
//
//    @PostMapping
//    public ResponseEntity<PlayerDto> addPlayer(@RequestBody  PlayerDto playerDto){
//        return ResponseEntity.ok(playerService.addOrUpdatePlayer(playerDto));
//    }
//
//    @PutMapping("/{id}")
//    public ResponseEntity<PlayerDto> updatePlayer(@PathVariable int id ,@RequestBody PlayerDto playerDto){
//        playerDto.setPlayerId(id);
//        return ResponseEntity.ok(playerService.addOrUpdatePlayer(playerDto));
//    }
//
//    // DELETE player
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deletePlayer(@PathVariable int id) {
//        playerService.deletePlayer(id);
//        return ResponseEntity.noContent().build(); // HTTP 204
//    }
//    @GetMapping("/getplayer")
//    public Player getPlayerByName(@RequestParam String playerName){
//        return playerService.getPlayerByName(playerName);
//    }
//    @GetMapping("/getplayercon")
//    public List<Player> getPlayerByNameCon(@RequestParam String playerName){
//        return playerService.getPlayerByNameContain(playerName);
//    }
//
//
//}
