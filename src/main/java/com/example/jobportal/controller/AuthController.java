package com.example.jobportal.controller;

import com.example.jobportal.model.User;
import com.example.jobportal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // LOGIN PAGE
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // REGISTER PAGE
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    // REGISTER USER
    @PostMapping("/register")
    public String register(User user) {

        // 🔥 FIX ROLE PROPERLY
        if (user.getRole() == null) {
            user.setRole("ROLE_USER");
        } 
        else if (!user.getRole().startsWith("ROLE_")) {
            user.setRole("ROLE_" + user.getRole().toUpperCase());
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        userRepo.save(user);

        return "redirect:/login";
    }

    // FORGOT PASSWORD PAGE
    @GetMapping("/forgot-password")
    public String forgotPasswordPage() {
        return "forgot-password";
    }

    // PROCESS FORGOT PASSWORD
    @PostMapping("/forgot-password")
    public String processForgotPassword(@RequestParam String email) {

        User user = userRepo.findByEmail(email);

        if (user != null) {
            user.setPassword(passwordEncoder.encode("12345"));
            userRepo.save(user);
        }

        return "redirect:/login";
    }
}