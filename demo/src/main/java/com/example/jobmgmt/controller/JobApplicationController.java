package com.example.jobmgmt.controller;

import com.example.jobmgmt.dto.JobApplicationDto;
import com.example.jobmgmt.service.JobApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
public class JobApplicationController {

    private final JobApplicationService applicationService;

    @PostMapping("/job/{jobId}")
    public ResponseEntity<JobApplicationDto> applyForJob(
            Authentication authentication, 
            @PathVariable Long jobId, 
            @RequestBody Map<String, String> requestBody) {
        String email = authentication.getName();
        String resumeUrl = requestBody.get("resumeUrl");
        return new ResponseEntity<>(applicationService.applyForJob(email, jobId, resumeUrl), HttpStatus.CREATED);
    }

    @GetMapping("/my")
    public ResponseEntity<List<JobApplicationDto>> getMyApplications(Authentication authentication) {
        String email = authentication.getName();
        return ResponseEntity.ok(applicationService.getMyApplications(email));
    }

    @GetMapping("/job/{jobId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<JobApplicationDto>> getApplicationsForJob(@PathVariable Long jobId) {
        return ResponseEntity.ok(applicationService.getApplicationsForJob(jobId));
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<JobApplicationDto> updateApplicationStatus(
            @PathVariable UUID id, 
            @RequestBody Map<String, String> requestBody) {
        String status = requestBody.get("status");
        return ResponseEntity.ok(applicationService.updateApplicationStatus(id, status));
    }
}
