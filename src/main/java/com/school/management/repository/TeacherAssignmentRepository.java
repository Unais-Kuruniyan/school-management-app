package com.school.management.repository;

import com.school.management.entity.TeacherAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeacherAssignmentRepository extends JpaRepository<TeacherAssignment, Long> {
    List<TeacherAssignment> findByClassSectionIdAndAcademicYearId(Long classSectionId, Long academicYearId);
    List<TeacherAssignment> findByTeacherIdAndAcademicYearId(Long teacherId, Long academicYearId);
}
