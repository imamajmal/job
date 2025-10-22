package com.example.jobconnect.service.impl;

import com.example.jobconnect.entity.JobPost;
import com.example.jobconnect.repository.JobSearchRepository;
import com.example.jobconnect.service.JobSearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobSearchServiceImpl implements JobSearchService {

    private final JobSearchRepository jobSearchRepository;

    @Override
    public List<JobPost> getAllJobs() {
        return jobSearchRepository.findAll();
    }

    @Override
    public List<JobPost> searchByKeyword(String keyword) {
        return jobSearchRepository.searchByKeyword(keyword);
    }

    @Override
    public List<JobPost> searchByLocation(String location) {
        return jobSearchRepository.findByLocationIgnoreCase(location);
    }

    @Override
    public JobPost getJobById(Long id) {
        return jobSearchRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found with ID: " + id));
    }
}

