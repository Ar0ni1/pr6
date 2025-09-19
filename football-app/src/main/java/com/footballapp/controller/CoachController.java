package com.footballapp.controller;

import com.footballapp.model.Coach;
import com.footballapp.service.CoachService;
import com.footballapp.service.TeamService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/coaches")
public class CoachController {
    @Autowired
    private CoachService coachService;

    @Autowired
    private TeamService teamService;

    @GetMapping
    public String getAllCoaches(Model model) {
        model.addAttribute("coaches", coachService.getAllCoaches());
        return "coaches/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("coach", new Coach());
        model.addAttribute("teams", teamService.getAllTeams());
        return "coaches/create";
    }

    @PostMapping("/create")
    public String createCoach(@Valid @ModelAttribute Coach coach,
                              BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("teams", teamService.getAllTeams());
            return "coaches/create";
        }
        coachService.saveCoach(coach);
        return "redirect:/coaches";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Coach coach = coachService.getCoachById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid coach Id:" + id));
        model.addAttribute("coach", coach);
        model.addAttribute("teams", teamService.getAllTeams());
        return "coaches/edit";
    }

    @PostMapping("/update/{id}")
    public String updateCoach(@PathVariable Long id, @Valid @ModelAttribute Coach coach,
                              BindingResult result, Model model) {
        if (result.hasErrors()) {
            coach.setId(id);
            model.addAttribute("teams", teamService.getAllTeams());
            return "coaches/edit";
        }
        coachService.saveCoach(coach);
        return "redirect:/coaches";
    }

    @GetMapping("/delete/{id}")
    public String deleteCoach(@PathVariable Long id) {
        coachService.deleteCoach(id);
        return "redirect:/coaches";
    }
}