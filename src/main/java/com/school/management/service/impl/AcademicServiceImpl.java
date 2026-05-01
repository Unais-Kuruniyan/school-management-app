package com.school.management.service.impl;

import com.school.management.dto.AttendanceBatchRequest;
import com.school.management.dto.MarkBatchRequest;
import com.school.management.entity.*;
import com.school.management.repository.*;
import com.school.management.service.AcademicService;
import com.school.management.tenant.AcademicYearContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AcademicServiceImpl implements AcademicService {

    private final AttendanceRepository attendanceRepository;
    private final MarkRepository markRepository;
    private final StudentRepository studentRepository;
    private final ClassSectionRepository classSectionRepository;
    private final SubjectRepository subjectRepository;

    @Override
    @Transactional
    public void saveAttendance(AttendanceBatchRequest request) {
        ClassSection section = classSectionRepository.findById(request.getClassSectionId())
                .orElseThrow(() -> new RuntimeException("Section not found"));

        List<Attendance> attendanceEntities = request.getAttendanceList().stream()
                .map(info -> {
                    Student student = studentRepository.findById(info.getStudentId())
                            .orElseThrow(() -> new RuntimeException("Student not found: " + info.getStudentId()));
                    
                    return Attendance.builder()
                            .student(student)
                            .classSection(section)
                            .date(request.getDate())
                            .status(info.getStatus())
                            .remarks(info.getRemarks())
                            .build();
                })
                .collect(Collectors.toList());
        
        attendanceRepository.saveAll(attendanceEntities);
    }

    @Override
    @Transactional
    public void saveMarks(MarkBatchRequest request) {
        Subject subject = subjectRepository.findById(request.getSubjectId())
                .orElseThrow(() -> new RuntimeException("Subject not found"));

        List<Mark> markEntities = request.getMarksList().stream()
                .map(info -> {
                    Student student = studentRepository.findById(info.getStudentId())
                            .orElseThrow(() -> new RuntimeException("Student not found: " + info.getStudentId()));
                    
                    return Mark.builder()
                            .student(student)
                            .subject(subject)
                            .examName(request.getExamName())
                            .maxMarks(request.getMaxMarks())
                            .marksObtained(info.getMarksObtained())
                            .remarks(info.getRemarks())
                            .build();
                })
                .collect(Collectors.toList());
        
        markRepository.saveAll(markEntities);
    }

    @Override
    public List<Attendance> getStudentAttendance(Long studentId) {
        return attendanceRepository.findByStudentIdAndAcademicYearId(
                studentId, AcademicYearContext.getCurrentAcademicYearId());
    }

    @Override
    public List<Mark> getStudentMarks(Long studentId) {
        return markRepository.findByStudentIdAndAcademicYearId(
                studentId, AcademicYearContext.getCurrentAcademicYearId());
    }
}
