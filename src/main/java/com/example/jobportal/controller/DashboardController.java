package com.example.jobportal.controller;

import com.example.jobportal.repository.JobRepository;
import com.example.jobportal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private JobRepository jobRepo;

    @GetMapping("/dashboard")
    public String dashboard(Authentication auth) {

        String role = auth.getAuthorities()
                .iterator()
                .next()
                .getAuthority();

        switch (role) {
            case "ROLE_ADMIN":
                return "redirect:/admin/dashboard";

            case "ROLE_COMPANY":
                return "redirect:/company/dashboard";

            default:
                return "redirect:/user/dashboard";
        }
    }

    @GetMapping("/user/dashboard")
    public String userDashboard() {
        return "user-dashboard";
    }

    @GetMapping("/company/dashboard")
    public String companyDashboard() {
        return "company-dashboard";
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard(Model model) {

        model.addAttribute("totalUsers",
                userRepo.countByRole("ROLE_USER"));

        model.addAttribute("totalCompanies",
                userRepo.countByRole("ROLE_COMPANY"));

        model.addAttribute("totalAdmins",
                userRepo.countByRole("ROLE_ADMIN"));

        model.addAttribute("totalJobs",
                jobRepo.count());

        return "admin-dashboard";
    }
}