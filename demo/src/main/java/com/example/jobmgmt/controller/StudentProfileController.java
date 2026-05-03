package com.example.jobmgmt.controller;

import com.example.jobmgmt.dto.StudentProfileDto;
import com.example.jobmgmt.service.StudentProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profile")
@RequiredArgsConstructor
public class StudentProfileController {

    private final StudentProfileService profileService;

    @GetMapping
    public ResponseEntity<StudentProfileDto> getMyProfile(Authentication authentication) {
        String email = authentication.getName();
        return ResponseEntity.ok(profileService.getProfileByEmail(email));
    }

    @PutMapping
    public ResponseEntity<StudentProfileDto> updateMyProfile(Authentication authentication, @RequestBody StudentProfileDto dto) {
        String email = authentication.getName();
        return ResponseEntity.ok(profileService.updateProfile(email, dto));
    }
}
