package com.school.management.service;

import com.school.management.dto.SchoolOnboardingRequest;
import com.school.management.entity.School;

public interface SchoolService {
    School onboardSchool(SchoolOnboardingRequest request);
}
