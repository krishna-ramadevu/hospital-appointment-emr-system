package com.hospital.emr.service.impl;

import com.hospital.emr.dto.request.LoginRequest;
import com.hospital.emr.dto.request.RegisterRequest;
import com.hospital.emr.dto.response.AuthResponse;
import com.hospital.emr.entity.Doctor;
import com.hospital.emr.entity.Patient;
import com.hospital.emr.entity.User;
import com.hospital.emr.enums.Role;
import com.hospital.emr.exception.ResourceNotFoundException;
import com.hospital.emr.repository.DoctorRepository;
import com.hospital.emr.repository.PatientRepository;
import com.hospital.emr.repository.UserRepository;
import com.hospital.emr.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * Implementation of AuthService.
 * Handles user registration (with BCrypt password encoding)
 * and login (with password verification).
 */
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final PasswordEncoder passwordEncoder;

    /**
     * Registers a new user. If the role is PATIENT, also creates a Patient profile.
     * If the role is DOCTOR, also creates a Doctor profile. Password is BCrypt-encoded.
     */
    @Override
    public AuthResponse register(RegisterRequest request) {
        // Validate that the email is not already in use
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email is already registered: " + request.getEmail());
        }

        // Create and save the User entity with encoded password
        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole())
                .phoneNumber(request.getPhoneNumber())
                .build();
        userRepository.save(user);

        // Automatically create profile based on role
        if (request.getRole() == Role.PATIENT) {
            Patient patient = Patient.builder()
                    .user(user)
                    .build();
            patientRepository.save(patient);
        } else if (request.getRole() == Role.DOCTOR) {
            Doctor doctor = Doctor.builder()
                    .user(user)
                    .build();
            doctorRepository.save(doctor);
        }

        return AuthResponse.builder()
                .success(true)
                .message("Registration successful")
                .userId(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .role(user.getRole())
                .build();
    }

    /**
     * Validates the user's email exists and the password matches the BCrypt hash.
     * No JWT token is returned — uses HTTP Basic authentication.
     */
    @Override
    public AuthResponse login(LoginRequest request) {
        // Find user by email
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + request.getEmail()));

        // Verify password using BCrypt
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid password");
        }

        return AuthResponse.builder()
                .success(true)
                .message("Login Successful")
                .userId(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .role(user.getRole())
                .build();
    }
}
