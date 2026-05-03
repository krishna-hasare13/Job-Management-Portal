package com.example.jobmgmt.service;

import com.example.jobmgmt.dto.StudentProfileDto;
import com.example.jobmgmt.entity.StudentProfile;
import com.example.jobmgmt.entity.User;
import com.example.jobmgmt.exception.ResourceNotFoundException;
import com.example.jobmgmt.repository.StudentProfileRepository;
import com.example.jobmgmt.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StudentProfileService {

    private final StudentProfileRepository profileRepository;
    private final UserRepository userRepository;

    public StudentProfileDto getProfileByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        
        StudentProfile profile = profileRepository.findByUser(user)
                .orElseGet(() -> {
                    StudentProfile newProfile = new StudentProfile();
                    newProfile.setUser(user);
                    return profileRepository.save(newProfile);
                });
                
        return mapToDto(profile);
    }

    public StudentProfileDto updateProfile(String email, StudentProfileDto dto) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
                
        StudentProfile profile = profileRepository.findByUser(user)
                .orElseGet(() -> {
                    StudentProfile newProfile = new StudentProfile();
                    newProfile.setUser(user);
                    return newProfile;
                });
                
        profile.setBranch(dto.getBranch());
        profile.setCgpa(dto.getCgpa());
        profile.setGraduationYear(dto.getGraduationYear());
        profile.setSkills(dto.getSkills());
        if(dto.getResumeUrl() != null) {
            profile.setResumeUrl(dto.getResumeUrl());
        }
        
        StudentProfile updatedProfile = profileRepository.save(profile);
        return mapToDto(updatedProfile);
    }
    
    private StudentProfileDto mapToDto(StudentProfile profile) {
        StudentProfileDto dto = new StudentProfileDto();
        dto.setId(profile.getId());
        dto.setUserId(profile.getUser().getId());
        dto.setEmail(profile.getUser().getEmail());
        dto.setPrn(profile.getUser().getPrn());
        dto.setBranch(profile.getBranch());
        dto.setCgpa(profile.getCgpa());
        dto.setGraduationYear(profile.getGraduationYear());
        dto.setSkills(profile.getSkills());
        dto.setResumeUrl(profile.getResumeUrl());
        return dto;
    }
}
