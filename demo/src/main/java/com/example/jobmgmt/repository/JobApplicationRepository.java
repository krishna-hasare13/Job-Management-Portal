package com.example.jobmgmt.repository;

import com.example.jobmgmt.entity.Job;
import com.example.jobmgmt.entity.JobApplication;
import com.example.jobmgmt.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface JobApplicationRepository extends JpaRepository<JobApplication, UUID> {
    List<JobApplication> findByUser(User user);
    List<JobApplication> findByJob(Job job);
    Optional<JobApplication> findByUserAndJob(User user, Job job);
}
