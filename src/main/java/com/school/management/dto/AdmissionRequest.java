package com.school.management.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class AdmissionRequest {
    private String studentName;
    private LocalDate dateOfBirth;
    private String gender;
    private String parentName;
    private String parentEmail;
    private String parentPhone;
    private Long targetClassId;
}
