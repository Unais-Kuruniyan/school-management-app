package com.school.management.service.impl;

import com.school.management.dto.PromotionRequest;
import com.school.management.entity.ClassSection;
import com.school.management.entity.Student;
import com.school.management.entity.StudentEnrollment;
import com.school.management.repository.ClassSectionRepository;
import com.school.management.repository.StudentEnrollmentRepository;
import com.school.management.repository.StudentRepository;
import com.school.management.service.PromotionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PromotionServiceImpl implements PromotionService {

    private final StudentEnrollmentRepository enrollmentRepository;
    private final ClassSectionRepository classSectionRepository;
    private final StudentRepository studentRepository;

    @Override
    @Transactional
    public void promoteStudents(PromotionRequest request) {
        // 1. Fetch target class section
        ClassSection targetSection = classSectionRepository.findById(request.getTargetClassSectionId())
                .orElseThrow(() -> new RuntimeException("Target class section not found"));

        // 2. Process each student
        for (Long studentId : request.getStudentIds()) {
            Student student = studentRepository.findById(studentId)
                    .orElseThrow(() -> new RuntimeException("Student not found: " + studentId));

            // 3. Create NEW enrollment for the new academic year
            // The school_id and academicYearId will be automatically set by TenantEntityListener
            // because ClassSection (BaseAcademicEntity) and StudentEnrollment (BaseAcademicEntity)
            // will have the context populated from the session/token.
            
            // However, since we are promoting to a *different* academic year, 
            // we might need to override the academicYearId explicitly if it's not the current active one.
            
            StudentEnrollment newEnrollment = StudentEnrollment.builder()
                    .student(student)
                    .classSection(targetSection)
                    .status("ACTIVE")
                    .remarks("Promoted from section ID: " + request.getSourceClassSectionId())
                    .build();
            
            // Explicitly set academicYearId from the request if it differs from current context
            newEnrollment.setAcademicYearId(request.getTargetAcademicYearId());
            // SchoolId is inherited from targetSection or context
            newEnrollment.setSchoolId(targetSection.getSchoolId());

            enrollmentRepository.save(newEnrollment);
        }
        
        // Note: Old records are NOT updated, maintaining history as required.
    }
}
