package com.example.jobmgmt.controller;

import com.example.jobmgmt.entity.Job;
import com.example.jobmgmt.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {
    @Autowired private JobRepository jobRepository;

    @GetMapping
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    @PostMapping
    public Job createJob(@RequestBody Job job) {
        // In real app, check if user is ADMIN before allowing this!
        return jobRepository.save(job);
    }
}