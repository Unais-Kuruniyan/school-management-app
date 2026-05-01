package com.school.management.service;

import com.school.management.dto.AttendanceBatchRequest;
import com.school.management.dto.MarkBatchRequest;
import com.school.management.entity.Attendance;
import com.school.management.entity.Mark;

import java.util.List;

public interface AcademicService {
    void saveAttendance(AttendanceBatchRequest request);
    void saveMarks(MarkBatchRequest request);
    List<Attendance> getStudentAttendance(Long studentId);
    List<Mark> getStudentMarks(Long studentId);
}
