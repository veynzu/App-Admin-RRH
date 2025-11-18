package com.humanmanagement.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.time.Duration;

/**
 * Attendance entity
 * Represents employee attendance records (check-in/check-out)
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Attendance {
    
    private Long id;
    private Long employeeId;
    private LocalDateTime checkIn;
    private LocalDateTime checkOut;
    private AttendanceStatus status;
    private String notes;
    private Duration workedHours;
    
    /**
     * Calculate worked hours
     */
    public void calculateWorkedHours() {
        if (checkIn != null && checkOut != null) {
            this.workedHours = Duration.between(checkIn, checkOut);
        }
    }
    
    /**
     * Get worked hours as string
     */
    public String getWorkedHoursFormatted() {
        if (workedHours == null) {
            return "En curso";
        }
        long hours = workedHours.toHours();
        long minutes = workedHours.toMinutes() % 60;
        return String.format("%d h %d min", hours, minutes);
    }
}

