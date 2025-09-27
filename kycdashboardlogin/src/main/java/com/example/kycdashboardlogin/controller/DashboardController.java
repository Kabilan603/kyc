package com.example.kycdashboardlogin.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.kycdashboardlogin.entity.Client;
import com.example.kycdashboardlogin.repository.ClientRepository;

import java.util.List;

@Controller
public class DashboardController {

    private final ClientRepository clientRepository;

    public DashboardController(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @GetMapping("/dashboard")
    public String showDashboard(Model model) {
        List<Client> clients = clientRepository.findAll();
        model.addAttribute("clients", clients);
        model.addAttribute("client", new Client()); // for the form
        model.addAttribute("search", "");
        return "dashboard"; // this loads dashboard.html from templates
    }
}
