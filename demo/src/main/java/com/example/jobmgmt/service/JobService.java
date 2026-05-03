package com.example.jobmgmt.service;

import com.example.jobmgmt.entity.Job;
import com.example.jobmgmt.exception.ResourceNotFoundException;
import com.example.jobmgmt.repository.JobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobService {

    private final JobRepository jobRepository;

    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    public Job getJobById(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + id));
    }

    public Job createJob(Job job) {
        job.setStatus("OPEN");
        return jobRepository.save(job);
    }

    public Job updateJob(Long id, Job jobDetails) {
        Job job = getJobById(id);
        
        job.setCompanyName(jobDetails.getCompanyName());
        job.setRole(jobDetails.getRole());
        job.setDescription(jobDetails.getDescription());
        job.setPackageLpa(jobDetails.getPackageLpa());
        job.setLocation(jobDetails.getLocation());
        job.setStatus(jobDetails.getStatus());
        job.setSkillsRequired(jobDetails.getSkillsRequired());
        job.setDeadline(jobDetails.getDeadline());
        job.setExperienceRequired(jobDetails.getExperienceRequired());
        
        return jobRepository.save(job);
    }

    public void deleteJob(Long id) {
        Job job = getJobById(id);
        jobRepository.delete(job);
    }
}
