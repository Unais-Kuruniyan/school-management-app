package com.school.management.dto;

import lombok.Data;

@Data
public class AdmissionApprovalRequest {
    private Long sectionId;
    private String admissionNumber;
}
