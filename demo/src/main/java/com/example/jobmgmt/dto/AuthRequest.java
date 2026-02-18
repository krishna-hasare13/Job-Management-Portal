package com.example.jobmgmt.dto;
import lombok.Data;

@Data
public class AuthRequest {
    private String email;
    private String password;
    private String prn;
    private String role;
}