package com.school.management.repository;

import com.school.management.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    List<Attendance> findByClassSectionIdAndDate(Long classSectionId, LocalDate date);
    List<Attendance> findByStudentIdAndAcademicYearId(Long studentId, Long academicYearId);
}
