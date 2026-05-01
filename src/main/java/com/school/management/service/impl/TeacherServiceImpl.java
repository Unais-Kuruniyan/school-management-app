package com.school.management.service.impl;

import com.school.management.dto.TeacherAssignmentRequest;
import com.school.management.entity.ClassSection;
import com.school.management.entity.Subject;
import com.school.management.entity.Teacher;
import com.school.management.entity.TeacherAssignment;
import com.school.management.repository.ClassSectionRepository;
import com.school.management.repository.SubjectRepository;
import com.school.management.repository.TeacherAssignmentRepository;
import com.school.management.repository.TeacherRepository;
import com.school.management.service.TeacherService;
import com.school.management.tenant.AcademicYearContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherServiceImpl implements TeacherService {

    private final TeacherAssignmentRepository assignmentRepository;
    private final TeacherRepository teacherRepository;
    private final ClassSectionRepository classSectionRepository;
    private final SubjectRepository subjectRepository;

    @Override
    @Transactional
    public TeacherAssignment assignTeacher(TeacherAssignmentRequest request) {
        Teacher teacher = teacherRepository.findById(request.getTeacherId())
                .orElseThrow(() -> new RuntimeException("Teacher not found"));
        
        ClassSection section = classSectionRepository.findById(request.getClassSectionId())
                .orElseThrow(() -> new RuntimeException("Class Section not found"));
        
        Subject subject = subjectRepository.findById(request.getSubjectId())
                .orElseThrow(() -> new RuntimeException("Subject not found"));

        TeacherAssignment assignment = TeacherAssignment.builder()
                .teacher(teacher)
                .classSection(section)
                .subject(subject)
                .classTeacher(request.isClassTeacher())
                .build();
        
        // TenantContext and AcademicYearContext will automatically handle schoolId and academicYearId
        return assignmentRepository.save(assignment);
    }

    @Override
    public List<TeacherAssignment> getClassSectionAssignments(Long classSectionId) {
        return assignmentRepository.findByClassSectionIdAndAcademicYearId(
                classSectionId, AcademicYearContext.getCurrentAcademicYearId());
    }

    @Override
    public List<TeacherAssignment> getTeacherAssignments(Long teacherId) {
        return assignmentRepository.findByTeacherIdAndAcademicYearId(
                teacherId, AcademicYearContext.getCurrentAcademicYearId());
    }
}
