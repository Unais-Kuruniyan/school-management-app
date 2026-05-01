package com.school.management.service;

import com.school.management.dto.AdmissionApprovalRequest;
import com.school.management.dto.AdmissionRequest;
import com.school.management.entity.Admission;

public interface AdmissionService {
    Admission submitAdmission(AdmissionRequest request);
    void approveAdmission(Long admissionId, AdmissionApprovalRequest approvalRequest);
    void rejectAdmission(Long admissionId, String remarks);
}
