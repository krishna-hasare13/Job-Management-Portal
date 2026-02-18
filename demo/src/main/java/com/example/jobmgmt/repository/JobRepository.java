package com.example.jobmgmt.repository;

import com.example.jobmgmt.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {
}
