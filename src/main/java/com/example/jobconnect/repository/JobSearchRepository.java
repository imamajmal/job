package com.example.jobconnect.repository;

import com.example.jobconnect.entity.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface JobSearchRepository extends JpaRepository<JobPost, Long> {

    // ✅ Search by title or description (keyword)
    @Query("SELECT j FROM JobPost j WHERE LOWER(j.title) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(j.description) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<JobPost> searchByKeyword(@Param("keyword") String keyword);

    // ✅ Search by location
    List<JobPost> findByLocationIgnoreCase(String location);

      // Search by title or location (case-insensitive)
    @Query("SELECT j FROM JobPost j WHERE LOWER(j.title) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(j.location) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<JobPost> searchJobs(@Param("keyword") String keyword);
}

