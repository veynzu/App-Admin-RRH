package com.humanmanagement.service.impl;

import com.humanmanagement.dto.EmployeeDTO;
import com.humanmanagement.exception.BusinessException;
import com.humanmanagement.exception.ResourceNotFoundException;
import com.humanmanagement.model.Employee;
import com.humanmanagement.model.EmployeeStatus;
import com.humanmanagement.repository.EmployeeRepository;
import com.humanmanagement.service.EmployeeService;
import com.humanmanagement.util.EmployeeMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Employee Service Implementation
 * Contains all business logic for employee management
 */
@Service
public class EmployeeServiceImpl implements EmployeeService {
    
    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;
    
    public EmployeeServiceImpl(EmployeeRepository employeeRepository, 
                               EmployeeMapper employeeMapper) {
        this.employeeRepository = employeeRepository;
        this.employeeMapper = employeeMapper;
    }
    
    @Override
    public List<EmployeeDTO> findAll() {
        List<Employee> employees = employeeRepository.findAll();
        return employees.stream()
                .map(employeeMapper::toDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public EmployeeDTO findById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Empleado", id));
        return employeeMapper.toDTO(employee);
    }
    
    @Override
    public EmployeeDTO create(EmployeeDTO employeeDTO) {
        // Business validations
        validateEmailUniqueness(employeeDTO.getEmail(), null);
        
        // Set default status if not provided
        if (employeeDTO.getStatus() == null) {
            employeeDTO.setStatus(EmployeeStatus.ACTIVE);
        }
        
        Employee employee = employeeMapper.toEntity(employeeDTO);
        Employee saved = employeeRepository.save(employee);
        return employeeMapper.toDTO(saved);
    }
    
    @Override
    public EmployeeDTO update(Long id, EmployeeDTO employeeDTO) {
        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Empleado", id));
        
        // Validate email uniqueness (excluding current employee)
        validateEmailUniqueness(employeeDTO.getEmail(), id);
        
        employeeMapper.updateEntityFromDTO(existingEmployee, employeeDTO);
        Employee updated = employeeRepository.save(existingEmployee);
        return employeeMapper.toDTO(updated);
    }
    
    @Override
    public void delete(Long id) {
        if (!employeeRepository.findById(id).isPresent()) {
            throw new ResourceNotFoundException("Empleado", id);
        }
        employeeRepository.deleteById(id);
    }
    
    @Override
    public List<EmployeeDTO> findByDepartment(String department) {
        return employeeRepository.findAll().stream()
                .filter(emp -> emp.getDepartment().equalsIgnoreCase(department))
                .map(employeeMapper::toDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<EmployeeDTO> findByStatus(String status) {
        return employeeRepository.findAll().stream()
                .filter(emp -> emp.getStatus().name().equalsIgnoreCase(status))
                .map(employeeMapper::toDTO)
                .collect(Collectors.toList());
    }
    
    /**
     * Validate email uniqueness
     */
    private void validateEmailUniqueness(String email, Long excludeId) {
        if (excludeId == null) {
            if (employeeRepository.existsByEmail(email)) {
                throw new BusinessException("Ya existe un empleado con el email: " + email);
            }
        } else {
            if (employeeRepository.existsByEmailAndIdNot(email, excludeId)) {
                throw new BusinessException("Ya existe un empleado con el email: " + email);
            }
        }
    }
}

