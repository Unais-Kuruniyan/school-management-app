package com.school.management.controller;

import com.school.management.dto.ApiResponse;
import com.school.management.dto.SchoolOnboardingRequest;
import com.school.management.entity.School;
import com.school.management.service.SchoolService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/schools")
@RequiredArgsConstructor
public class SchoolController {

    private final SchoolService schoolService;

    @PostMapping("/onboard")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public ResponseEntity<ApiResponse<School>> onboardSchool(@RequestBody SchoolOnboardingRequest request) {
        return ResponseEntity.ok(ApiResponse.success(schoolService.onboardSchool(request), "School and Admin created successfully"));
    }
}
