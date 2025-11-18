package com.humanmanagement.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Employee entity
 * Represents an employee in the Human Management system
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employee {
    
    private Long id;
    private String name;
    private String lastName;
    private String email;
    private String position;
    private String department;
    private LocalDate hireDate;
    private BigDecimal salary;
    private String phone;
    private EmployeeStatus status;
    
    public String getFullName() {
        return name + " " + lastName;
    }
}

