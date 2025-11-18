package com.humanmanagement.service;

import com.humanmanagement.dto.EmployeeDTO;

import java.util.List;

/**
 * Employee Service Interface
 * Defines business operations for Employee management
 */
public interface EmployeeService {
    
    /**
     * Get all employees
     */
    List<EmployeeDTO> findAll();
    
    /**
     * Get employee by ID
     */
    EmployeeDTO findById(Long id);
    
    /**
     * Create new employee
     */
    EmployeeDTO create(EmployeeDTO employeeDTO);
    
    /**
     * Update existing employee
     */
    EmployeeDTO update(Long id, EmployeeDTO employeeDTO);
    
    /**
     * Delete employee by ID
     */
    void delete(Long id);
    
    /**
     * Get employees by department
     */
    List<EmployeeDTO> findByDepartment(String department);
    
    /**
     * Get employees by status
     */
    List<EmployeeDTO> findByStatus(String status);
}

