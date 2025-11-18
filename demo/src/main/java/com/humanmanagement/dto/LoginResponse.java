package com.humanmanagement.dto;

import com.humanmanagement.model.UserRole;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Login Response DTO
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponse {
    
    private Long userId;
    private String username;
    private String email;
    private UserRole role;
    private Long employeeId;
    private String token; // For future JWT implementation
    private String message;
}

