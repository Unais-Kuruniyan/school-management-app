package com.school.management.service;

import com.school.management.dto.AuthRequest;
import com.school.management.dto.AuthResponse;
import com.school.management.entity.User;
import com.school.management.repository.UserRepository;
import com.school.management.security.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final JwtUtils jwtUtils;
    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;

    public AuthResponse authenticate(AuthRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow();
        
        UserDetails userDetails = userDetailsService.loadUserByUsername(user.getUsername());
        
        // For simplicity, we'll assume the user has a default academic year or we'll fetch the active one
        // For now, we'll pass null or a placeholder if not found
        String jwtToken = jwtUtils.generateToken(userDetails, user.getSchoolId(), null);

        return AuthResponse.builder()
                .token(jwtToken)
                .username(user.getUsername())
                .roles(user.getRoles().stream().map(Enum::name).collect(Collectors.toSet()))
                .schoolId(user.getSchoolId())
                .build();
    }
}
