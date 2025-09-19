package com.footballapp.controller;

import com.footballapp.model.Goal;
import com.footballapp.service.GoalService;
import com.footballapp.service.MatchService;
import com.footballapp.service.PlayerService;
import com.footballapp.service.TeamService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/goals")
public class GoalController {
    @Autowired
    private GoalService goalService;

    @Autowired
    private MatchService matchService;

    @Autowired
    private PlayerService playerService;

    @Autowired
    private TeamService teamService;

    @GetMapping
    public String getAllGoals(Model model) {
        model.addAttribute("goals", goalService.getAllGoals());
        return "goals/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("goal", new Goal());
        model.addAttribute("matches", matchService.getAllMatches());
        model.addAttribute("players", playerService.getAllPlayers());
        model.addAttribute("teams", teamService.getAllTeams());
        return "goals/create";
    }

    @PostMapping("/create")
    public String createGoal(@Valid @ModelAttribute Goal goal,
                             BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("matches", matchService.getAllMatches());
            model.addAttribute("players", playerService.getAllPlayers());
            model.addAttribute("teams", teamService.getAllTeams());
            return "goals/create";
        }
        goalService.saveGoal(goal);
        return "redirect:/goals";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Goal goal = goalService.getGoalById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid goal Id:" + id));
        model.addAttribute("goal", goal);
        model.addAttribute("matches", matchService.getAllMatches());
        model.addAttribute("players", playerService.getAllPlayers());
        model.addAttribute("teams", teamService.getAllTeams());
        return "goals/edit";
    }

    @PostMapping("/update/{id}")
    public String updateGoal(@PathVariable Long id, @Valid @ModelAttribute Goal goal,
                             BindingResult result, Model model) {
        if (result.hasErrors()) {
            goal.setId(id);
            model.addAttribute("matches", matchService.getAllMatches());
            model.addAttribute("players", playerService.getAllPlayers());
            model.addAttribute("teams", teamService.getAllTeams());
            return "goals/edit";
        }
        goalService.saveGoal(goal);
        return "redirect:/goals";
    }

    @GetMapping("/delete/{id}")
    public String deleteGoal(@PathVariable Long id) {
        goalService.deleteGoal(id);
        return "redirect:/goals";
    }
}