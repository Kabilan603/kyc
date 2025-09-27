package com.example.kycdashboardlogin.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.kycdashboardlogin.entity.User;
import com.example.kycdashboardlogin.repository.UserRepository;

@Controller
public class AuthController {

    private final UserRepository userRepository;

    
    
    
    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/login")
    public String showLogin(Model model) {
        model.addAttribute("user", new User()); // Bind directly to User entity
 
        return "login"; // Thymeleaf template login.html
    }

    @PostMapping("/login")
    public String login(@ModelAttribute User user, Model model) {
        if (user.getLoginKey() == null || user.getLoginKey().isBlank()) {
            model.addAttribute("error", "Login key cannot be empty");
            return "login";
        }

        User foundUser = userRepository.findByLoginKey(user.getLoginKey());
        if (foundUser != null) {
            return "redirect:/dashboard"; // Successful login
        } else {
            model.addAttribute("error", "Invalid login key");
            return "login"; // Failed login
        }
    }
}
