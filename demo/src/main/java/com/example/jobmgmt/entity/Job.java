package com.example.jobmgmt.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "jobs")
@Data
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String companyName;
    private String role;
    private String description;
    private Double packageLpa;
    private String location;
    
    private String status = "OPEN"; // OPEN, CLOSED
    
    @Column(columnDefinition = "TEXT")
    private String skillsRequired;
    
    private LocalDateTime deadline;
    
    private String experienceRequired;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
