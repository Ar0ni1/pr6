package com.footballapp.controller;

import com.footballapp.model.League;
import com.footballapp.service.LeagueService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/leagues")
public class LeagueController {
    @Autowired
    private LeagueService leagueService;

    @GetMapping
    public String getAllLeagues(Model model) {
        model.addAttribute("leagues", leagueService.getAllLeagues());
        return "leagues/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("league", new League());
        return "leagues/create";
    }

    @PostMapping("/create")
    public String createLeague(@Valid @ModelAttribute League league,
                               BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "leagues/create";
        }
        leagueService.saveLeague(league);
        return "redirect:/leagues";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        League league = leagueService.getLeagueById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid league Id:" + id));
        model.addAttribute("league", league);
        return "leagues/edit";
    }

    @PostMapping("/update/{id}")
    public String updateLeague(@PathVariable Long id, @Valid @ModelAttribute League league,
                               BindingResult result, Model model) {
        if (result.hasErrors()) {
            league.setId(id);
            return "leagues/edit";
        }
        leagueService.saveLeague(league);
        return "redirect:/leagues";
    }

    @GetMapping("/delete/{id}")
    public String deleteLeague(@PathVariable Long id) {
        leagueService.deleteLeague(id);
        return "redirect:/leagues";
    }
}