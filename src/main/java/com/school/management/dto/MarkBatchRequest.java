package com.school.management.dto;

import lombok.Data;
import java.util.List;

@Data
public class MarkBatchRequest {
    private String examName;
    private Long subjectId;
    private Double maxMarks;
    private List<StudentMarkInfo> marksList;

    @Data
    public static class StudentMarkInfo {
        private Long studentId;
        private Double marksObtained;
        private String remarks;
    }
}
