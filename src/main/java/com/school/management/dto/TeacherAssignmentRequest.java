package com.school.management.dto;

import lombok.Data;

@Data
public class TeacherAssignmentRequest {
    private Long teacherId;
    private Long classSectionId;
    private Long subjectId;
    private boolean isClassTeacher;
}
