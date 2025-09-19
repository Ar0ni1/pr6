package com.footballapp.controller;

import com.footballapp.model.Transfer;
import com.footballapp.service.TransferService;
import com.footballapp.service.PlayerService;
import com.footballapp.service.TeamService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/transfers")
public class TransferController {
    @Autowired
    private TransferService transferService;

    @Autowired
    private PlayerService playerService;

    @Autowired
    private TeamService teamService;

    @GetMapping
    public String getAllTransfers(Model model) {
        model.addAttribute("transfers", transferService.getAllTransfers());
        return "transfers/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("transfer", new Transfer());
        model.addAttribute("players", playerService.getAllPlayers());
        model.addAttribute("teams", teamService.getAllTeams());
        return "transfers/create";
    }

    @PostMapping("/create")
    public String createTransfer(@Valid @ModelAttribute Transfer transfer,
                                 BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("players", playerService.getAllPlayers());
            model.addAttribute("teams", teamService.getAllTeams());
            return "transfers/create";
        }
        transferService.saveTransfer(transfer);
        return "redirect:/transfers";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Transfer transfer = transferService.getTransferById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid transfer Id:" + id));
        model.addAttribute("transfer", transfer);
        model.addAttribute("players", playerService.getAllPlayers());
        model.addAttribute("teams", teamService.getAllTeams());
        return "transfers/edit";
    }

    @PostMapping("/update/{id}")
    public String updateTransfer(@PathVariable Long id, @Valid @ModelAttribute Transfer transfer,
                                 BindingResult result, Model model) {
        if (result.hasErrors()) {
            transfer.setId(id);
            model.addAttribute("players", playerService.getAllPlayers());
            model.addAttribute("teams", teamService.getAllTeams());
            return "transfers/edit";
        }
        transferService.saveTransfer(transfer);
        return "redirect:/transfers";
    }

    @GetMapping("/delete/{id}")
    public String deleteTransfer(@PathVariable Long id) {
        transferService.deleteTransfer(id);
        return "redirect:/transfers";
    }
}