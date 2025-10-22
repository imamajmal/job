package com.example.jobconnect.service.impl;

import com.example.jobconnect.entity.JobPost;
import com.example.jobconnect.repository.JobPostRepository;
import com.example.jobconnect.service.JobPostService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobPostServiceImpl implements JobPostService {

    private final JobPostRepository jobPostRepository;

    @Override
    public JobPost saveJob(JobPost jobPost) {
        return jobPostRepository.save(jobPost);
    }

    @Override
    public List<JobPost> getAllJobs() {
        return jobPostRepository.findAll();
    }

    @Override
    public JobPost getJobById(Long id) {
        return jobPostRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found with ID: " + id));
    }

    @Override
    public JobPost updateJob(Long id, JobPost updatedJob) {
        JobPost existingJob = getJobById(id);
        existingJob.setTitle(updatedJob.getTitle());
        existingJob.setDescription(updatedJob.getDescription());
        existingJob.setLocation(updatedJob.getLocation());
        existingJob.setSalary(updatedJob.getSalary());
        existingJob.setDeadline(updatedJob.getDeadline());
        return jobPostRepository.save(existingJob);
    }

    @Override
    public void deleteJob(Long id) {
        JobPost job = getJobById(id);
        jobPostRepository.delete(job);
    }
      @Override
    public List<JobPost> getJobsByEmployer(String employerUsername) {
        return jobPostRepository.findByPostedBy(employerUsername);
    }
}

