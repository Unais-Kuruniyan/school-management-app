package com.school.management.tenant;

public class AcademicYearContext {
    private static final ThreadLocal<Long> currentAcademicYearId = new ThreadLocal<>();

    public static void setCurrentAcademicYearId(Long academicYearId) {
        currentAcademicYearId.set(academicYearId);
    }

    public static Long getCurrentAcademicYearId() {
        return currentAcademicYearId.get();
    }

    public static void clear() {
        currentAcademicYearId.remove();
    }
}
