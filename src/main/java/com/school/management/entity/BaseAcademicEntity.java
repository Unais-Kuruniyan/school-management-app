package com.school.management.entity;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

import org.hibernate.annotations.Filter;
import org.hibernate.annotations.FilterDef;
import org.hibernate.annotations.ParamDef;

@Getter
@Setter
@MappedSuperclass
@FilterDef(name = "academicYearFilter", parameters = @ParamDef(name = "academicYearId", type = Long.class))
@Filter(name = "academicYearFilter", condition = "academic_year_id = :academicYearId")
public abstract class BaseAcademicEntity extends BaseEntity {

    @Column(name = "academic_year_id", nullable = false, updatable = false)
    private Long academicYearId;
}
