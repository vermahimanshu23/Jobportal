package com.example.jobportal.controller;

import com.example.jobportal.model.Job;
import com.example.jobportal.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
public class JobController {
    @Autowired
    private JobRepository jobRepo;

    // Show Add Job Page
    @GetMapping("/company/add-job")
    public String showAddJobForm(Model model) {
        model.addAttribute("job", new Job());
        return "add-job";
    }

    // Save Job
    @PostMapping("/company/save-job")
    public String saveJob(@ModelAttribute Job job) {
        job.setPostedDate(LocalDate.now());

        if (job.getStatus() == null || job.getStatus().isEmpty()) {
            job.setStatus("ACTIVE");
        }

        jobRepo.save(job);
        return "redirect:/company/jobs";
    }

    // Company View Jobs
    @GetMapping("/company/jobs")
    public String companyJobs(Model model) {
        model.addAttribute("jobs", jobRepo.findAll());
        return "company-jobs";
    }

    // User View Jobs
    @GetMapping("/jobs")
    public String allJobs(Model model) {
        model.addAttribute("jobs", jobRepo.findAll());
        return "job-list";
    }

    // Delete Job
    @GetMapping("/company/delete-job/{id}")
    public String deleteJob(@PathVariable Long id) {
        jobRepo.deleteById(id);
        return "redirect:/company/jobs";
    }

}
