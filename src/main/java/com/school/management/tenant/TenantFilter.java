package com.school.management.tenant;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class TenantFilter extends OncePerRequestFilter {

    private static final String SCHOOL_ID_HEADER = "X-School-ID";
    private static final String ACADEMIC_YEAR_ID_HEADER = "X-Academic-Year-ID";

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        
        String schoolIdStr = request.getHeader(SCHOOL_ID_HEADER);
        String academicYearIdStr = request.getHeader(ACADEMIC_YEAR_ID_HEADER);

        try {
            if (schoolIdStr != null && !schoolIdStr.isEmpty()) {
                TenantContext.setCurrentSchoolId(Long.parseLong(schoolIdStr));
            }

            if (academicYearIdStr != null && !academicYearIdStr.isEmpty()) {
                AcademicYearContext.setCurrentAcademicYearId(Long.parseLong(academicYearIdStr));
            }

            filterChain.doFilter(request, response);
        } finally {
            TenantContext.clear();
            AcademicYearContext.clear();
        }
    }
}
