package com.school.management.service.impl;

import com.school.management.dto.SchoolOnboardingRequest;
import com.school.management.entity.Role;
import com.school.management.entity.School;
import com.school.management.entity.User;
import com.school.management.repository.SchoolRepository;
import com.school.management.repository.UserRepository;
import com.school.management.service.SchoolService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class SchoolServiceImpl implements SchoolService {

    private final SchoolRepository schoolRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public School onboardSchool(SchoolOnboardingRequest request) {
        // 1. Create School
        School school = School.builder()
                .name(request.getSchoolName())
                .registrationNumber(request.getRegistrationNumber())
                .address(request.getAddress())
                .build();
        
        // Initially, we save without schoolId, then set it to its own ID
        school = schoolRepository.save(school);
        school.setSchoolId(school.getId());
        school = schoolRepository.save(school);

        // 2. Create Admin User for the School
        User adminUser = User.builder()
                .username(request.getAdminUsername())
                .password(passwordEncoder.encode(request.getAdminPassword()))
                .email(request.getAdminEmail())
                .fullName(request.getAdminFullName())
                .roles(Set.of(Role.SCHOOL_ADMIN))
                .active(true)
                .build();
        
        adminUser.setSchoolId(school.getId());
        userRepository.save(adminUser);

        return school;
    }
}
