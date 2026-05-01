package com.school.management.dto;

import lombok.Data;

@Data
public class SchoolOnboardingRequest {
    // School Details
    private String schoolName;
    private String registrationNumber;
    private String address;
    
    // Admin User Details
    private String adminUsername;
    private String adminPassword;
    private String adminEmail;
    private String adminFullName;
}
