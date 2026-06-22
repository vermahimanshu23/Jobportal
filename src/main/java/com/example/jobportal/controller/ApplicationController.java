package com.example.jobportal.controller;
import org.springframework.ui.Model;

import com.example.jobportal.model.Application;
import com.example.jobportal.model.Job;
import com.example.jobportal.repository.ApplicationRepository;
import com.example.jobportal.repository.JobRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
public class ApplicationController {

    @Autowired
    private ApplicationRepository applicationRepo;

    @Autowired
    private JobRepository jobRepo;
@PostMapping("/apply/{id}")
public String applyJob(@PathVariable Long id) {

    System.out.println("STEP 1");

    Job job = jobRepo.findById(id).orElse(null);

    System.out.println("STEP 2");

    if(job != null){

        System.out.println("STEP 3");

        Application app = new Application();

        app.setUserName("Himanshu");
        app.setEmail("himanshu@gmail.com");

        app.setJobId(job.getId());
        app.setJobTitle(job.getTitle());
        app.setCompany(job.getCompany());

        app.setAppliedDate(LocalDate.now());
        app.setStatus("PENDING");

        applicationRepo.save(app);

        System.out.println("STEP 4 SAVED");
    }

    return "redirect:/jobs";
}
@GetMapping("/my-applications")
public String myApplications(Model model) {

    String email = "himanshu@gmail.com";

    model.addAttribute(
            "applications",
            applicationRepo.findByEmail(email)
    );

    return "my-applications";
}
}