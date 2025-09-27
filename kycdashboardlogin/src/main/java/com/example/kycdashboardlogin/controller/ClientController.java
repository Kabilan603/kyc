package com.example.kycdashboardlogin.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.kycdashboardlogin.entity.Client;
import com.example.kycdashboardlogin.repository.ClientRepository;

import java.util.List;

@Controller
@RequestMapping("/clients")
public class ClientController {

    private final ClientRepository clientRepository;

    public ClientController(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("clients", clientRepository.findAll());
        model.addAttribute("client", new Client());
        return "dashboard";
    }

    // List clients with optional search
    @GetMapping
    public String listClients(@RequestParam(value="search", required=false) String search, Model model) {
        List<Client> clients;
        if(search != null && !search.isEmpty()) {
            clients = clientRepository.searchClients(search);
        } else {
            clients = clientRepository.findAll();
        }
        model.addAttribute("clients", clients);
        model.addAttribute("search", search);
        model.addAttribute("client", new Client());
        return "dashboard"; // your HTML template name
    }

    // Save client
    @PostMapping("/save")
    public String saveClient(@ModelAttribute Client client, RedirectAttributes redirectAttributes) {
        clientRepository.save(client);
        redirectAttributes.addFlashAttribute("successMessage", "Data Updated successfully");
        return "redirect:/clients";
    }

    // Edit client
    @GetMapping("/edit/{id}")
    public String editClient(@PathVariable Long id, Model model) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid client Id:" + id));
        model.addAttribute("client", client);
        model.addAttribute("clients", clientRepository.findAll());
        return "dashboard";
    }

    // Delete client
    @GetMapping("/delete/{id}")
    public String deleteClient(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid client Id:" + id));
        clientRepository.delete(client);
        redirectAttributes.addFlashAttribute("successMessage", "Client deleted successfully");
        return "redirect:/clients";
    }

    // New client
    @GetMapping("/new")
    public String newClient(Model model) {
        model.addAttribute("client", new Client());
        model.addAttribute("clients", clientRepository.findAll());
        return "dashboard";
    }
}
