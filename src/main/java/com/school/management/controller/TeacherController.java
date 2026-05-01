package com.school.management.controller;

import com.school.management.dto.ApiResponse;
import com.school.management.dto.TeacherAssignmentRequest;
import com.school.management.entity.TeacherAssignment;
import com.school.management.service.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/teachers")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;

    @PostMapping("/assignments")
    @PreAuthorize("hasRole('SCHOOL_ADMIN')")
    public ResponseEntity<ApiResponse<TeacherAssignment>> assignTeacher(@RequestBody TeacherAssignmentRequest request) {
        return ResponseEntity.ok(ApiResponse.success(teacherService.assignTeacher(request), "Teacher assigned successfully"));
    }

    @GetMapping("/sections/{sectionId}/assignments")
    @PreAuthorize("hasAnyRole('SCHOOL_ADMIN', 'TEACHER')")
    public ResponseEntity<ApiResponse<List<TeacherAssignment>>> getSectionAssignments(@PathVariable Long sectionId) {
        return ResponseEntity.ok(ApiResponse.success(teacherService.getClassSectionAssignments(sectionId), "Assignments retrieved"));
    }

    @GetMapping("/{teacherId}/assignments")
    @PreAuthorize("hasAnyRole('SCHOOL_ADMIN', 'TEACHER')")
    public ResponseEntity<ApiResponse<List<TeacherAssignment>>> getTeacherAssignments(@PathVariable Long teacherId) {
        return ResponseEntity.ok(ApiResponse.success(teacherService.getTeacherAssignments(teacherId), "Teacher assignments retrieved"));
    }
}
