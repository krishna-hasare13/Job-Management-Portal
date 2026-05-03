package com.example.jobmgmt.service;

import com.example.jobmgmt.dto.JobApplicationDto;
import com.example.jobmgmt.entity.Job;
import com.example.jobmgmt.entity.JobApplication;
import com.example.jobmgmt.entity.User;
import com.example.jobmgmt.exception.BadRequestException;
import com.example.jobmgmt.exception.ResourceNotFoundException;
import com.example.jobmgmt.repository.JobApplicationRepository;
import com.example.jobmgmt.repository.JobRepository;
import com.example.jobmgmt.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class JobApplicationService {

    private final JobApplicationRepository applicationRepository;
    private final JobRepository jobRepository;
    private final UserRepository userRepository;

    public JobApplicationDto applyForJob(String email, Long jobId, String resumeUrl) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found"));

        if (!"OPEN".equalsIgnoreCase(job.getStatus())) {
            throw new BadRequestException("This job is no longer open for applications.");
        }

        if (applicationRepository.findByUserAndJob(user, job).isPresent()) {
            throw new BadRequestException("You have already applied for this job.");
        }

        JobApplication application = new JobApplication();
        application.setUser(user);
        application.setJob(job);
        application.setResumeUrl(resumeUrl);

        return mapToDto(applicationRepository.save(application));
    }

    public List<JobApplicationDto> getMyApplications(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return applicationRepository.findByUser(user).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public List<JobApplicationDto> getApplicationsForJob(Long jobId) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found"));
        return applicationRepository.findByJob(job).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public JobApplicationDto updateApplicationStatus(UUID applicationId, String status) {
        JobApplication application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found"));
        application.setStatus(status);
        return mapToDto(applicationRepository.save(application));
    }

    private JobApplicationDto mapToDto(JobApplication app) {
        JobApplicationDto dto = new JobApplicationDto();
        dto.setId(app.getId());
        dto.setJobId(app.getJob().getId());
        dto.setCompanyName(app.getJob().getCompanyName());
        dto.setRole(app.getJob().getRole());
        dto.setUserId(app.getUser().getId());
        dto.setStudentName(app.getUser().getPrn() != null ? app.getUser().getPrn() : app.getUser().getEmail());
        dto.setStatus(app.getStatus());
        dto.setAppliedAt(app.getAppliedAt());
        dto.setResumeUrl(app.getResumeUrl());
        return dto;
    }
}
