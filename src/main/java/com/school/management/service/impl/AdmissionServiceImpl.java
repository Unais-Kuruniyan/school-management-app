package com.school.management.service.impl;

import com.school.management.dto.AdmissionApprovalRequest;
import com.school.management.dto.AdmissionRequest;
import com.school.management.entity.*;
import com.school.management.repository.*;
import com.school.management.service.AdmissionService;
import com.school.management.tenant.AcademicYearContext;
import com.school.management.tenant.TenantContext;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AdmissionServiceImpl implements AdmissionService {

    private final AdmissionRepository admissionRepository;
    private final UserRepository userRepository;
    private final StudentRepository studentRepository;
    private final StudentEnrollmentRepository enrollmentRepository;
    private final ClassSectionRepository classSectionRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public Admission submitAdmission(AdmissionRequest request) {
        Admission admission = Admission.builder()
                .studentName(request.getStudentName())
                .dateOfBirth(request.getDateOfBirth())
                .gender(request.getGender())
                .parentName(request.getParentName())
                .parentEmail(request.getParentEmail())
                .parentPhone(request.getParentPhone())
                .targetClassId(request.getTargetClassId())
                .status("PENDING")
                .build();
        
        // TenantContext and AcademicYearContext will automatically populate school_id and academic_year_id via TenantEntityListener
        return admissionRepository.save(admission);
    }

    @Override
    @Transactional
    public void approveAdmission(Long admissionId, AdmissionApprovalRequest approvalRequest) {
        Admission admission = admissionRepository.findById(admissionId)
                .orElseThrow(() -> new RuntimeException("Admission not found"));

        if (!"PENDING".equals(admission.getStatus())) {
            throw new RuntimeException("Admission is already processed");
        }

        ClassSection section = classSectionRepository.findById(approvalRequest.getSectionId())
                .orElseThrow(() -> new RuntimeException("Class Section not found"));

        // 1. Create User for Student
        String username = admission.getStudentName().toLowerCase().replaceAll("\\s+", ".") + "." + System.currentTimeMillis() % 1000;
        User studentUser = User.builder()
                .username(username)
                .password(passwordEncoder.encode("Welcome123")) // Default password
                .email(admission.getParentEmail()) // Using parent email for now
                .fullName(admission.getStudentName())
                .roles(Set.of(Role.STUDENT))
                .active(true)
                .build();
        studentUser.setSchoolId(admission.getSchoolId());
        userRepository.save(studentUser);

        // 2. Create Student Entity
        Student student = Student.builder()
                .user(studentUser)
                .admissionNumber(approvalRequest.getAdmissionNumber())
                .dateOfBirth(admission.getDateOfBirth())
                .gender(admission.getGender())
                .build();
        student.setSchoolId(admission.getSchoolId());
        studentRepository.save(student);

        // 3. Create Student Enrollment
        StudentEnrollment enrollment = StudentEnrollment.builder()
                .student(student)
                .classSection(section)
                .status("ACTIVE")
                .remarks("Admitted via admission process")
                .build();
        enrollment.setSchoolId(admission.getSchoolId());
        enrollment.setAcademicYearId(admission.getAcademicYearId());
        enrollmentRepository.save(enrollment);

        // 4. Update Admission Status
        admission.setStatus("APPROVED");
        admission.setRemarks("Approved and enrolled in " + section.getSchoolClass().getName() + " - " + section.getDivision());
        admissionRepository.save(admission);
    }

    @Override
    @Transactional
    public void rejectAdmission(Long admissionId, String remarks) {
        Admission admission = admissionRepository.findById(admissionId)
                .orElseThrow(() -> new RuntimeException("Admission not found"));
        
        admission.setStatus("REJECTED");
        admission.setRemarks(remarks);
        admissionRepository.save(admission);
    }
}
