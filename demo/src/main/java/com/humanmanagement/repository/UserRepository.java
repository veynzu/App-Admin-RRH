package com.humanmanagement.repository;

import com.humanmanagement.model.User;
import java.util.List;
import java.util.Optional;

/**
 * User Repository Interface
 */
public interface UserRepository {
    
    List<User> findAll();
    
    Optional<User> findById(Long id);
    
    User save(User user);
    
    void deleteById(Long id);
    
    Optional<User> findByUsername(String username);
    
    Optional<User> findByEmail(String email);
    
    boolean existsByUsername(String username);
    
    boolean existsByEmail(String email);
}

