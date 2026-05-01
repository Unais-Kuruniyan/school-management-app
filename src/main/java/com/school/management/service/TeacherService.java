package com.school.management.service;

import com.school.management.dto.TeacherAssignmentRequest;
import com.school.management.entity.TeacherAssignment;

import java.util.List;

public interface TeacherService {
    TeacherAssignment assignTeacher(TeacherAssignmentRequest request);
    List<TeacherAssignment> getClassSectionAssignments(Long classSectionId);
    List<TeacherAssignment> getTeacherAssignments(Long teacherId);
}
