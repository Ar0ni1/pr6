package com.footballapp.controller;

import com.footballapp.model.Team;
import com.footballapp.service.LeagueService;
import com.footballapp.service.TeamService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/teams")
public class TeamController {
    @Autowired
    private TeamService teamService;

    @Autowired
    private LeagueService leagueService;

    @GetMapping
    public String getAllTeams(Model model) {
        model.addAttribute("teams", teamService.getAllTeams());
        return "teams/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("team", new Team());
        model.addAttribute("leagues", leagueService.getAllLeagues());
        return "teams/create";
    }

    @PostMapping("/create")
    public String createTeam(@Valid @ModelAttribute Team team,
                             BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("leagues", leagueService.getAllLeagues());
            return "teams/create";
        }
        teamService.saveTeam(team);
        return "redirect:/teams";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Team team = teamService.getTeamById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid team Id:" + id));
        model.addAttribute("team", team);
        model.addAttribute("leagues", leagueService.getAllLeagues());
        return "teams/edit";
    }

    @PostMapping("/update/{id}")
    public String updateTeam(@PathVariable Long id, @Valid @ModelAttribute Team team,
                             BindingResult result, Model model) {
        if (result.hasErrors()) {
            team.setId(id);
            model.addAttribute("leagues", leagueService.getAllLeagues());
            return "teams/edit";
        }
        teamService.saveTeam(team);
        return "redirect:/teams";
    }

    @GetMapping("/delete/{id}")
    public String deleteTeam(@PathVariable Long id) {
        teamService.deleteTeam(id);
        return "redirect:/teams";
    }
}