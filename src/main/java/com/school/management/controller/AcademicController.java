package com.school.management.controller;

import com.school.management.dto.ApiResponse;
import com.school.management.dto.AttendanceBatchRequest;
import com.school.management.dto.MarkBatchRequest;
import com.school.management.entity.Attendance;
import com.school.management.entity.Mark;
import com.school.management.service.AcademicService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/academic")
@RequiredArgsConstructor
public class AcademicController {

    private final AcademicService academicService;

    @PostMapping("/attendance")
    @PreAuthorize("hasAnyRole('SCHOOL_ADMIN', 'TEACHER')")
    public ResponseEntity<ApiResponse<Void>> saveAttendance(@RequestBody AttendanceBatchRequest request) {
        academicService.saveAttendance(request);
        return ResponseEntity.ok(ApiResponse.success(null, "Attendance saved successfully"));
    }

    @PostMapping("/marks")
    @PreAuthorize("hasAnyRole('SCHOOL_ADMIN', 'TEACHER')")
    public ResponseEntity<ApiResponse<Void>> saveMarks(@RequestBody MarkBatchRequest request) {
        academicService.saveMarks(request);
        return ResponseEntity.ok(ApiResponse.success(null, "Marks saved successfully"));
    }

    @GetMapping("/students/{studentId}/attendance")
    @PreAuthorize("hasAnyRole('SCHOOL_ADMIN', 'TEACHER', 'PARENT', 'STUDENT')")
    public ResponseEntity<ApiResponse<List<Attendance>>> getStudentAttendance(@PathVariable Long studentId) {
        return ResponseEntity.ok(ApiResponse.success(academicService.getStudentAttendance(studentId), "Attendance records retrieved"));
    }

    @GetMapping("/students/{studentId}/marks")
    @PreAuthorize("hasAnyRole('SCHOOL_ADMIN', 'TEACHER', 'PARENT', 'STUDENT')")
    public ResponseEntity<ApiResponse<List<Mark>>> getStudentMarks(@PathVariable Long studentId) {
        return ResponseEntity.ok(ApiResponse.success(academicService.getStudentMarks(studentId), "Marks records retrieved"));
    }
}
