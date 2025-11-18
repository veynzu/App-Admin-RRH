package com.humanmanagement.repository;

import com.humanmanagement.model.Attendance;
import com.humanmanagement.model.AttendanceStatus;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Attendance Repository Interface
 */
public interface AttendanceRepository {
    
    List<Attendance> findAll();
    
    Optional<Attendance> findById(Long id);
    
    Attendance save(Attendance attendance);
    
    void deleteById(Long id);
    
    List<Attendance> findByEmployeeId(Long employeeId);
    
    List<Attendance> findByEmployeeIdAndDateRange(Long employeeId, LocalDate startDate, LocalDate endDate);
    
    List<Attendance> findByDateRange(LocalDate startDate, LocalDate endDate);
    
    Optional<Attendance> findActiveAttendanceByEmployeeId(Long employeeId);
    
    List<Attendance> findByStatus(AttendanceStatus status);
}

