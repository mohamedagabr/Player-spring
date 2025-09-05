package com.spring.palyer.controller;
import com.spring.palyer.dto.PlayerDto;
import com.spring.palyer.model.Player;
import com.spring.palyer.service.PlayerService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PlayerController {
    private final PlayerService playerService ;

    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }
    @GetMapping("/players")
    public String getAllPlayers(Model model){
        model.addAttribute("players",playerService.getPlayers());
        return "home";
    }
    @GetMapping("/player-form")
    public String playerForm(Model model){
        model.addAttribute("player",new Player());
        return "playerform";
    }
    @PostMapping("/savePlayer")
    public String savePlayer(@ModelAttribute PlayerDto player){
        playerService.addOrUpdatePlayer(player) ;
        return "redirect:/players";
    }
    @GetMapping("/getPlayer")
    public String getPlayer(@RequestParam("playerId") int id , Model model){
        model.addAttribute("player",playerService.getPlayer(id));
        return "playerform";
    }
    @GetMapping("/removePlayer")
    public String removePlayer(@RequestParam("playerId") int id ){
        playerService.deletePlayer(id);
        return "redirect:/players";
    }
}
