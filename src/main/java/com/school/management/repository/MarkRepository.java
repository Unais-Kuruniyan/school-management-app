package com.school.management.repository;

import com.school.management.entity.Mark;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MarkRepository extends JpaRepository<Mark, Long> {
    List<Mark> findByStudentIdAndAcademicYearId(Long studentId, Long academicYearId);
    List<Mark> findBySubjectIdAndAcademicYearId(Long subjectId, Long academicYearId);
}
