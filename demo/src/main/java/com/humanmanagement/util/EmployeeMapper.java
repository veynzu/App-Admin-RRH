package com.humanmanagement.util;

import com.humanmanagement.dto.EmployeeDTO;
import com.humanmanagement.model.Employee;
import org.springframework.stereotype.Component;

/**
 * Employee Mapper
 * Converts between Employee entity and EmployeeDTO
 */
@Component
public class EmployeeMapper {
    
    /**
     * Convert Employee entity to EmployeeDTO
     */
    public EmployeeDTO toDTO(Employee employee) {
        if (employee == null) {
            return null;
        }
        
        return EmployeeDTO.builder()
                .id(employee.getId())
                .name(employee.getName())
                .lastName(employee.getLastName())
                .email(employee.getEmail())
                .position(employee.getPosition())
                .department(employee.getDepartment())
                .hireDate(employee.getHireDate())
                .salary(employee.getSalary())
                .phone(employee.getPhone())
                .status(employee.getStatus())
                .build();
    }
    
    /**
     * Convert EmployeeDTO to Employee entity
     */
    public Employee toEntity(EmployeeDTO dto) {
        if (dto == null) {
            return null;
        }
        
        return Employee.builder()
                .id(dto.getId())
                .name(dto.getName())
                .lastName(dto.getLastName())
                .email(dto.getEmail())
                .position(dto.getPosition())
                .department(dto.getDepartment())
                .hireDate(dto.getHireDate())
                .salary(dto.getSalary())
                .phone(dto.getPhone())
                .status(dto.getStatus())
                .build();
    }
    
    /**
     * Update existing Employee entity with DTO data
     */
    public void updateEntityFromDTO(Employee employee, EmployeeDTO dto) {
        employee.setName(dto.getName());
        employee.setLastName(dto.getLastName());
        employee.setEmail(dto.getEmail());
        employee.setPosition(dto.getPosition());
        employee.setDepartment(dto.getDepartment());
        employee.setHireDate(dto.getHireDate());
        employee.setSalary(dto.getSalary());
        employee.setPhone(dto.getPhone());
        if (dto.getStatus() != null) {
            employee.setStatus(dto.getStatus());
        }
    }
}

