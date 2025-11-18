package com.humanmanagement.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * User entity
 * Represents system users for authentication
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    
    private Long id;
    private String username;
    private String password; // Should be hashed
    private String email;
    private UserRole role;
    private Long employeeId; // Link to employee
    private boolean active;
    private LocalDateTime lastLogin;
    private LocalDateTime createdAt;
}

