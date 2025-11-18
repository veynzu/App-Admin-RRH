package com.humanmanagement.service;

import com.humanmanagement.dto.AttendanceDTO;
import java.time.LocalDate;
import java.util.List;

/**
 * Attendance Service Interface
 */
public interface AttendanceService {
    
    List<AttendanceDTO> findAll();
    
    AttendanceDTO findById(Long id);
    
    AttendanceDTO checkIn(Long employeeId, String notes);
    
    AttendanceDTO checkOut(Long employeeId, String notes);
    
    List<AttendanceDTO> findByEmployeeId(Long employeeId);
    
    List<AttendanceDTO> findByDateRange(LocalDate startDate, LocalDate endDate);
    
    List<AttendanceDTO> findTodayAttendances();
    
    AttendanceDTO getActiveAttendance(Long employeeId);
    
    void delete(Long id);
}

