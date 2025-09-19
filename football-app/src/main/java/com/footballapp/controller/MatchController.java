package com.footballapp.controller;

import com.footballapp.model.Match;
import com.footballapp.service.MatchService;
import com.footballapp.service.TeamService;
import com.footballapp.service.StadiumService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/matches")
public class MatchController {
    @Autowired
    private MatchService matchService;

    @Autowired
    private TeamService teamService;

    @Autowired
    private StadiumService stadiumService;

    @GetMapping
    public String getAllMatches(Model model) {
        model.addAttribute("matches", matchService.getAllMatches());
        return "matches/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("match", new Match());
        model.addAttribute("teams", teamService.getAllTeams());
        model.addAttribute("stadiums", stadiumService.getAllStadiums());
        return "matches/create";
    }

    @PostMapping("/create")
    public String createMatch(@Valid @ModelAttribute Match match,
                              BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("teams", teamService.getAllTeams());
            model.addAttribute("stadiums", stadiumService.getAllStadiums());
            return "matches/create";
        }
        matchService.saveMatch(match);
        return "redirect:/matches";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Match match = matchService.getMatchById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid match Id:" + id));
        model.addAttribute("match", match);
        model.addAttribute("teams", teamService.getAllTeams());
        model.addAttribute("stadiums", stadiumService.getAllStadiums());
        return "matches/edit";
    }

    @PostMapping("/update/{id}")
    public String updateMatch(@PathVariable Long id, @Valid @ModelAttribute Match match,
                              BindingResult result, Model model) {
        if (result.hasErrors()) {
            match.setId(id);
            model.addAttribute("teams", teamService.getAllTeams());
            model.addAttribute("stadiums", stadiumService.getAllStadiums());
            return "matches/edit";
        }
        matchService.saveMatch(match);
        return "redirect:/matches";
    }

    @GetMapping("/delete/{id}")
    public String deleteMatch(@PathVariable Long id) {
        matchService.deleteMatch(id);
        return "redirect:/matches";
    }
}