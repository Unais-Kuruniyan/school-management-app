package com.school.management.controller;

import com.school.management.dto.AdmissionApprovalRequest;
import com.school.management.dto.AdmissionRequest;
import com.school.management.dto.ApiResponse;
import com.school.management.entity.Admission;
import com.school.management.service.AdmissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admissions")
@RequiredArgsConstructor
public class AdmissionController {

    private final AdmissionService admissionService;

    @PostMapping
    public ResponseEntity<ApiResponse<Admission>> submitAdmission(@RequestBody AdmissionRequest request) {
        return ResponseEntity.ok(ApiResponse.success(admissionService.submitAdmission(request), "Admission submitted successfully"));
    }

    @PostMapping("/{id}/approve")
    @PreAuthorize("hasAnyRole('SCHOOL_ADMIN', 'SUPER_ADMIN')")
    public ResponseEntity<ApiResponse<Void>> approveAdmission(@PathVariable Long id, @RequestBody AdmissionApprovalRequest request) {
        admissionService.approveAdmission(id, request);
        return ResponseEntity.ok(ApiResponse.success(null, "Admission approved and student enrolled"));
    }

    @PostMapping("/{id}/reject")
    @PreAuthorize("hasAnyRole('SCHOOL_ADMIN', 'SUPER_ADMIN')")
    public ResponseEntity<ApiResponse<Void>> rejectAdmission(@PathVariable Long id, @RequestParam String remarks) {
        admissionService.rejectAdmission(id, remarks);
        return ResponseEntity.ok(ApiResponse.success(null, "Admission rejected"));
    }
}
