package com.humanmanagement.repository;

import com.humanmanagement.model.Employee;

import java.util.List;
import java.util.Optional;

/**
 * Employee Repository Interface
 * Defines CRUD operations for Employee
 * Ready for future migration to JPA
 */
public interface EmployeeRepository {
    
    List<Employee> findAll();
    
    Optional<Employee> findById(Long id);
    
    Employee save(Employee employee);
    
    void deleteById(Long id);
    
    boolean existsByEmail(String email);
    
    boolean existsByEmailAndIdNot(String email, Long id);
}

