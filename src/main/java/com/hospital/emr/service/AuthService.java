package com.hospital.emr.service;

import com.hospital.emr.dto.request.LoginRequest;
import com.hospital.emr.dto.request.RegisterRequest;
import com.hospital.emr.dto.response.AuthResponse;

/**
 * Service interface for authentication operations: register and login.
 */
public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}
