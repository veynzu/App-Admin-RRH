package com.humanmanagement.repository;

import com.humanmanagement.model.User;
import com.humanmanagement.model.UserRole;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * In-Memory User Repository
 */
@Repository
public class UserInMemoryRepository implements UserRepository {
    
    private final Map<Long, User> users = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);
    
    public UserInMemoryRepository() {
        initializeSampleData();
    }
    
    @Override
    public List<User> findAll() {
        return new ArrayList<>(users.values());
    }
    
    @Override
    public Optional<User> findById(Long id) {
        return Optional.ofNullable(users.get(id));
    }
    
    @Override
    public User save(User user) {
        if (user.getId() == null) {
            user.setId(idGenerator.getAndIncrement());
        }
        users.put(user.getId(), user);
        return user;
    }
    
    @Override
    public void deleteById(Long id) {
        users.remove(id);
    }
    
    @Override
    public Optional<User> findByUsername(String username) {
        return users.values().stream()
                .filter(user -> user.getUsername().equalsIgnoreCase(username))
                .findFirst();
    }
    
    @Override
    public Optional<User> findByEmail(String email) {
        return users.values().stream()
                .filter(user -> user.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }
    
    @Override
    public boolean existsByUsername(String username) {
        return users.values().stream()
                .anyMatch(user -> user.getUsername().equalsIgnoreCase(username));
    }
    
    @Override
    public boolean existsByEmail(String email) {
        return users.values().stream()
                .anyMatch(user -> user.getEmail().equalsIgnoreCase(email));
    }
    
    /**
     * Initialize sample users
     * NOTE: Passwords are plain text for demo - should be hashed in production
     */
    private void initializeSampleData() {
        User admin = User.builder()
                .id(idGenerator.getAndIncrement())
                .username("admin")
                .password("admin123") // Plain text for demo
                .email("admin@humanmanagement.com")
                .role(UserRole.ADMIN)
                .active(true)
                .createdAt(LocalDateTime.now().minusMonths(6))
                .build();
        
        User hr = User.builder()
                .id(idGenerator.getAndIncrement())
                .username("juan.rincon")
                .password("hr123")
                .email("juan.rincon@humanmanagement.com")
                .role(UserRole.HR)
                .employeeId(2L)
                .active(true)
                .createdAt(LocalDateTime.now().minusMonths(5))
                .build();
        
        User employee = User.builder()
                .id(idGenerator.getAndIncrement())
                .username("andres.ruiz")
                .password("emp123")
                .email("andres.ruiz@humanmanagement.com")
                .role(UserRole.EMPLOYEE)
                .employeeId(1L)
                .active(true)
                .createdAt(LocalDateTime.now().minusMonths(4))
                .build();
        
        users.put(admin.getId(), admin);
        users.put(hr.getId(), hr);
        users.put(employee.getId(), employee);
    }
}

