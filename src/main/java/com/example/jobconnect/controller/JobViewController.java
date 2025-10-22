package com.example.jobconnect.controller;

import com.example.jobconnect.entity.JobPost;
import com.example.jobconnect.service.JobPostService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/jobs")
public class JobViewController {

    private final JobPostService jobPostService;

    // ✅ View all job listings
    @GetMapping
    public String listJobs(Model model) {
        List<JobPost> jobs = jobPostService.getAllJobs();
        model.addAttribute("jobs", jobs);
        return "job-list";
    }

    // ✅ Show form to add job
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("jobPost", new JobPost());
        return "job-form";
    }

    // ✅ Add new job
    @PostMapping("/add")
    public String addJob(@ModelAttribute("job_posts") JobPost jobPost) {
        jobPostService.saveJob(jobPost);
        return "redirect:/jobs";
    }

    // ✅ Show edit form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        JobPost job = jobPostService.getJobById(id);
        model.addAttribute("jobPost", job);
        return "job-form";
    }

    // ✅ Update job
    @PostMapping("/edit/{id}")
    public String updateJob(@PathVariable Long id, @ModelAttribute("job_posts") JobPost jobPost) {
        jobPostService.updateJob(id, jobPost);
        return "redirect:/jobs";
    }

    // ✅ Delete job
    @GetMapping("/delete/{id}")
    public String deleteJob(@PathVariable Long id) {
        jobPostService.deleteJob(id);
        return "redirect:/jobs";
    }
}

