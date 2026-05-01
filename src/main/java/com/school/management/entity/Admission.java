package com.school.management.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "admissions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Admission extends BaseAcademicEntity {

    @Column(nullable = false)
    private String studentName;

    @Column(nullable = false)
    private LocalDate dateOfBirth;

    @Column(nullable = false)
    private String gender;

    @Column(nullable = false)
    private String parentName;

    @Column(nullable = false)
    private String parentEmail;

    @Column(nullable = false)
    private String parentPhone;

    @Column(nullable = false)
    private String status; // PENDING, APPROVED, REJECTED

    private String remarks;
    
    // Target class applied for
    @Column(nullable = false)
    private Long targetClassId;
}
