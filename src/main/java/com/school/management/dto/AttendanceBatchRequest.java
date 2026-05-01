package com.school.management.dto;

import lombok.Data;
import java.util.List;
import java.time.LocalDate;

@Data
public class AttendanceBatchRequest {
    private Long classSectionId;
    private LocalDate date;
    private List<StudentAttendanceInfo> attendanceList;

    @Data
    public static class StudentAttendanceInfo {
        private Long studentId;
        private String status;
        private String remarks;
    }
}
