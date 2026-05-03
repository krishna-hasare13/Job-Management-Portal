package com.example.jobmgmt.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class JobApplicationDto {
    private UUID id;
    private Long jobId;
    private String companyName;
    private String role;
    private UUID userId;
    private String studentName; // Or email/prn
    private String status;
    private LocalDateTime appliedAt;
    private String resumeUrl;
}
