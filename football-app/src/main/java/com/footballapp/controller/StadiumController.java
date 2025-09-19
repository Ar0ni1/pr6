package com.footballapp.controller;

import com.footballapp.model.Stadium;
import com.footballapp.service.StadiumService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/stadiums")
public class StadiumController {
    @Autowired
    private StadiumService stadiumService;

    @GetMapping
    public String getAllStadiums(Model model) {
        model.addAttribute("stadiums", stadiumService.getAllStadiums());
        return "stadiums/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("stadium", new Stadium());
        return "stadiums/create";
    }

    @PostMapping("/create")
    public String createStadium(@Valid @ModelAttribute Stadium stadium,
                                BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "stadiums/create";
        }
        stadiumService.saveStadium(stadium);
        return "redirect:/stadiums";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Stadium stadium = stadiumService.getStadiumById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid stadium Id:" + id));
        model.addAttribute("stadium", stadium);
        return "stadiums/edit";
    }

    @PostMapping("/update/{id}")
    public String updateStadium(@PathVariable Long id, @Valid @ModelAttribute Stadium stadium,
                                BindingResult result, Model model) {
        if (result.hasErrors()) {
            stadium.setId(id);
            return "stadiums/edit";
        }
        stadiumService.saveStadium(stadium);
        return "redirect:/stadiums";
    }

    @GetMapping("/delete/{id}")
    public String deleteStadium(@PathVariable Long id) {
        stadiumService.deleteStadium(id);
        return "redirect:/stadiums";
    }
}