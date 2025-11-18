package com.humanmanagement.util;

import com.humanmanagement.dto.AttendanceDTO;
import com.humanmanagement.model.Attendance;
import com.humanmanagement.model.Employee;
import com.humanmanagement.repository.EmployeeRepository;
import org.springframework.stereotype.Component;

/**
 * Attendance Mapper
 */
@Component
public class AttendanceMapper {
    
    private final EmployeeRepository employeeRepository;
    
    public AttendanceMapper(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }
    
    public AttendanceDTO toDTO(Attendance attendance) {
        if (attendance == null) {
            return null;
        }
        
        AttendanceDTO dto = AttendanceDTO.builder()
                .id(attendance.getId())
                .employeeId(attendance.getEmployeeId())
                .checkIn(attendance.getCheckIn())
                .checkOut(attendance.getCheckOut())
                .status(attendance.getStatus())
                .notes(attendance.getNotes())
                .workedHours(attendance.getWorkedHoursFormatted())
                .build();
        
        // Get employee name
        employeeRepository.findById(attendance.getEmployeeId())
                .ifPresent(emp -> dto.setEmployeeName(emp.getFullName()));
        
        return dto;
    }
    
    public Attendance toEntity(AttendanceDTO dto) {
        if (dto == null) {
            return null;
        }
        
        Attendance attendance = Attendance.builder()
                .id(dto.getId())
                .employeeId(dto.getEmployeeId())
                .checkIn(dto.getCheckIn())
                .checkOut(dto.getCheckOut())
                .status(dto.getStatus())
                .notes(dto.getNotes())
                .build();
        
        attendance.calculateWorkedHours();
        return attendance;
    }
}

