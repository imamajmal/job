package com.example.jobconnect.service;

import com.example.jobconnect.entity.JobPost;
import java.util.List;

public interface JobPostService {
    JobPost saveJob(JobPost jobPost);
    List<JobPost> getAllJobs();
    JobPost getJobById(Long id);
    JobPost updateJob(Long id, JobPost jobPost);
    void deleteJob(Long id);
    List<JobPost> getJobsByEmployer(String employerUsername);
}

