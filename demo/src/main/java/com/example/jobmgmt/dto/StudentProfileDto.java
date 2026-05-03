package com.example.jobmgmt.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentProfileDto {
    private UUID id;
    private UUID userId;
    private String email;
    private String prn;
    private String branch;
    private Double cgpa;
    private Integer graduationYear;
    private String skills;
    private String resumeUrl;
}
