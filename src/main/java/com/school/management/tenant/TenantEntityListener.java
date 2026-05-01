package com.school.management.tenant;

import com.school.management.entity.BaseAcademicEntity;
import com.school.management.entity.BaseEntity;
import jakarta.persistence.PrePersist;
import org.springframework.stereotype.Component;

@Component
public class TenantEntityListener {

    @PrePersist
    public void prePersist(Object entity) {
        if (entity instanceof BaseEntity baseEntity) {
            if (baseEntity.getSchoolId() == null) {
                Long currentSchoolId = TenantContext.getCurrentSchoolId();
                if (currentSchoolId != null) {
                    baseEntity.setSchoolId(currentSchoolId);
                }
            }
        }

        if (entity instanceof BaseAcademicEntity academicEntity) {
            if (academicEntity.getAcademicYearId() == null) {
                Long currentAcademicYearId = AcademicYearContext.getCurrentAcademicYearId();
                if (currentAcademicYearId != null) {
                    academicEntity.setAcademicYearId(currentAcademicYearId);
                }
            }
        }
    }
}
