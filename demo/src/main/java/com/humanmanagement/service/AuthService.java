package com.humanmanagement.service;

import com.humanmanagement.dto.LoginRequest;
import com.humanmanagement.dto.LoginResponse;

/**
 * Authentication Service Interface
 */
public interface AuthService {
    
    LoginResponse login(LoginRequest loginRequest);
    
    void logout(Long userId);
    
    boolean validateCredentials(String username, String password);
}

