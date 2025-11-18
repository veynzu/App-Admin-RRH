package com.humanmanagement.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Daily Report Entity
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DailyReport {
    
    private Long id;
    private Long employeeId;
    private String employeeName;
    private String subject;
    private String description;
    private LocalDate reportDate;
    private LocalDateTime submittedAt;
}

