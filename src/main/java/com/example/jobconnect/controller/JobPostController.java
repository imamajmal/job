package com.example.jobconnect.controller;

import com.example.jobconnect.entity.JobPost;
import com.example.jobconnect.service.JobPostService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobPostController {

    private final JobPostService jobPostService;

    // ✅ Create Job
    @PostMapping("/create")
    public ResponseEntity<JobPost> createJob(@RequestBody JobPost jobPost) {
        return ResponseEntity.ok(jobPostService.saveJob(jobPost));
    }

    // ✅ Get all Jobs
    @GetMapping("/all")
    public ResponseEntity<List<JobPost>> getAllJobs() {
        return ResponseEntity.ok(jobPostService.getAllJobs());
    }

    // ✅ Get Job by ID
    @GetMapping("/{id}")
    public ResponseEntity<JobPost> getJobById(@PathVariable Long id) {
        return ResponseEntity.ok(jobPostService.getJobById(id));
    }

    // ✅ Update Job
    @PutMapping("/update/{id}")
    public ResponseEntity<JobPost> updateJob(@PathVariable Long id, @RequestBody JobPost jobPost) {
        return ResponseEntity.ok(jobPostService.updateJob(id, jobPost));
    }

    // ✅ Delete Job
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteJob(@PathVariable Long id) {
        jobPostService.deleteJob(id);
        return ResponseEntity.ok("Job deleted successfully!");
    }
}

