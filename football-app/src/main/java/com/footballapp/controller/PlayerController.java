package com.footballapp.controller;

import com.footballapp.model.Player;
import com.footballapp.service.PlayerService;
import com.footballapp.service.TeamService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/players")
public class PlayerController {
    @Autowired
    private PlayerService playerService;

    @Autowired
    private TeamService teamService;

    @GetMapping
    public String getAllPlayers(Model model) {
        model.addAttribute("players", playerService.getAllPlayers());
        return "players/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("player", new Player());
        model.addAttribute("teams", teamService.getAllTeams());
        return "players/create";
    }

    @PostMapping("/create")
    public String createPlayer(@Valid @ModelAttribute Player player,
                               BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("teams", teamService.getAllTeams());
            return "players/create";
        }
        playerService.savePlayer(player);
        return "redirect:/players";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Player player = playerService.getPlayerById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid player Id:" + id));
        model.addAttribute("player", player);
        model.addAttribute("teams", teamService.getAllTeams());
        return "players/edit";
    }

    @PostMapping("/update/{id}")
    public String updatePlayer(@PathVariable Long id, @Valid @ModelAttribute Player player,
                               BindingResult result, Model model) {
        if (result.hasErrors()) {
            player.setId(id);
            model.addAttribute("teams", teamService.getAllTeams());
            return "players/edit";
        }
        playerService.savePlayer(player);
        return "redirect:/players";
    }

    @GetMapping("/delete/{id}")
    public String deletePlayer(@PathVariable Long id) {
        playerService.deletePlayer(id);
        return "redirect:/players";
    }
}