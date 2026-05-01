package com.school.management.dto;

import lombok.Data;
import java.util.List;

@Data
public class PromotionRequest {
    private Long sourceClassSectionId;
    private Long targetClassSectionId;
    private Long targetAcademicYearId;
    private List<Long> studentIds;
}
