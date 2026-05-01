package com.school.management.tenant;

public class TenantContext {
    private static final ThreadLocal<Long> currentSchoolId = new ThreadLocal<>();

    public static void setCurrentSchoolId(Long schoolId) {
        currentSchoolId.set(schoolId);
    }

    public static Long getCurrentSchoolId() {
        return currentSchoolId.get();
    }

    public static void clear() {
        currentSchoolId.remove();
    }
}
