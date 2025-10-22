package com.example.jobconnect.service;

import com.example.jobconnect.entity.JobPost;
import java.util.List;

public interface JobSearchService {
    List<JobPost> getAllJobs();
    List<JobPost> searchByKeyword(String keyword);
    List<JobPost> searchByLocation(String location);
    JobPost getJobById(Long id);
}

