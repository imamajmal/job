package com.example.jobconnect.controller;

import com.example.jobconnect.entity.JobPost;
import com.example.jobconnect.service.JobSearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/search")
public class JobSearchViewController {

    private final JobSearchService jobSearchService;

    // ✅ View all jobs or search results
    @GetMapping
    public String searchJobs(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        List<JobPost> jobs = jobSearchService.searchByKeyword(keyword);
        model.addAttribute("jobs", jobs);
        model.addAttribute("keyword", keyword);
        return "job-search";
    }

    // ✅ View job details
    @GetMapping("/{id}")
    public String viewJobDetails(@PathVariable Long id, Model model) {
        JobPost job = jobSearchService.getJobById(id);
        model.addAttribute("job", job);
        return "job-details";
    }
}

