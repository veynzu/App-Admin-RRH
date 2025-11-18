package com.humanmanagement.dto;

import com.humanmanagement.model.AttendanceStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Attendance Data Transfer Object
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AttendanceDTO {
    
    private Long id;
    
    @NotNull(message = "El ID del empleado es obligatorio")
    private Long employeeId;
    
    private String employeeName; // For display
    
    @NotNull(message = "La hora de entrada es obligatoria")
    private LocalDateTime checkIn;
    
    private LocalDateTime checkOut;
    private AttendanceStatus status;
    private String notes;
    private String workedHours; // Formatted string
}

