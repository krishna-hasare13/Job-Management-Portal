package com.example.jobmgmt.repository;

import com.example.jobmgmt.entity.StudentProfile;
import com.example.jobmgmt.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface StudentProfileRepository extends JpaRepository<StudentProfile, UUID> {
    Optional<StudentProfile> findByUser(User user);
    Optional<StudentProfile> findByUserId(UUID userId);
}
