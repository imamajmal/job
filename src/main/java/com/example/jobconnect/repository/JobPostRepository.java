package com.example.jobconnect.repository;

import com.example.jobconnect.entity.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface JobPostRepository extends JpaRepository<JobPost, Long> {
    List<JobPost> findByPostedBy(String postedBy);
}

