package com.humanmanagement.service.impl;

import com.humanmanagement.dto.LoginRequest;
import com.humanmanagement.dto.LoginResponse;
import com.humanmanagement.exception.BusinessException;
import com.humanmanagement.exception.ResourceNotFoundException;
import com.humanmanagement.model.User;
import com.humanmanagement.repository.UserRepository;
import com.humanmanagement.service.AuthService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthServiceImpl implements AuthService {
    
    private final UserRepository userRepository;
    
    public AuthServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    
    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        User user = userRepository.findByUsername(loginRequest.getUsername())
                .orElseThrow(() -> new BusinessException("Usuario o contraseña incorrectos"));
        
        if (!user.getPassword().equals(loginRequest.getPassword())) {
            throw new BusinessException("Usuario o contraseña incorrectos");
        }
        
        if (!user.isActive()) {
            throw new BusinessException("Usuario inactivo. Contacte al administrador.");
        }
        
        user.setLastLogin(LocalDateTime.now());
        userRepository.save(user);
        
        return LoginResponse.builder()
                .userId(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .role(user.getRole())
                .employeeId(user.getEmployeeId())
                .token("demo-token-" + user.getId())
                .message("Inicio de sesión exitoso")
                .build();
    }
    
    @Override
    public void logout(Long userId) {
        userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario", userId));
    }
    
    @Override
    public boolean validateCredentials(String username, String password) {
        return userRepository.findByUsername(username)
                .map(user -> user.getPassword().equals(password))
                .orElse(false);
    }
}

