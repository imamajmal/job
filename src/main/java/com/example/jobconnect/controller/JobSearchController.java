package com.example.jobconnect.controller;

import com.example.jobconnect.entity.JobPost;
import com.example.jobconnect.service.JobSearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobsearch")
@RequiredArgsConstructor
public class JobSearchController {

    private final JobSearchService jobSearchService;

    // ✅ 1. Get all job listings
    @GetMapping("/all")
    public ResponseEntity<List<JobPost>> getAllJobs() {
        return ResponseEntity.ok(jobSearchService.getAllJobs());
    }

    // ✅ 2. Search jobs by keyword
    @GetMapping("/keyword/{keyword}")
    public ResponseEntity<List<JobPost>> searchByKeyword(@PathVariable String keyword) {
        return ResponseEntity.ok(jobSearchService.searchByKeyword(keyword));
    }

    // ✅ 3. Search jobs by location
    @GetMapping("/location/{location}")
    public ResponseEntity<List<JobPost>> searchByLocation(@PathVariable String location) {
        return ResponseEntity.ok(jobSearchService.searchByLocation(location));
    }

    // ✅ 4. Get specific job by ID
    @GetMapping("/{id}")
    public ResponseEntity<JobPost> getJobById(@PathVariable Long id) {
        return ResponseEntity.ok(jobSearchService.getJobById(id));
    }
}

