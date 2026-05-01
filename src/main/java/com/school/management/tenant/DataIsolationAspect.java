package com.school.management.tenant;

import jakarta.persistence.EntityManager;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class DataIsolationAspect {

    @Autowired
    private EntityManager entityManager;

    @Before("execution(* com.school.management.service..*(..))")
    public void enableFilters() {
        Session session = entityManager.unwrap(Session.class);
        
        Long schoolId = TenantContext.getCurrentSchoolId();
        if (schoolId != null) {
            session.enableFilter("schoolFilter").setParameter("schoolId", schoolId);
        }

        Long academicYearId = AcademicYearContext.getCurrentAcademicYearId();
        if (academicYearId != null) {
            session.enableFilter("academicYearFilter").setParameter("academicYearId", academicYearId);
        }
    }
}
