package com.humanmanagement.service.impl;

import com.humanmanagement.dto.AttendanceDTO;
import com.humanmanagement.exception.BusinessException;
import com.humanmanagement.exception.ResourceNotFoundException;
import com.humanmanagement.model.Attendance;
import com.humanmanagement.model.AttendanceStatus;
import com.humanmanagement.repository.AttendanceRepository;
import com.humanmanagement.repository.EmployeeRepository;
import com.humanmanagement.service.AttendanceService;
import com.humanmanagement.util.AttendanceMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Attendance Service Implementation
 */
@Service
public class AttendanceServiceImpl implements AttendanceService {
    
    private final AttendanceRepository attendanceRepository;
    private final EmployeeRepository employeeRepository;
    private final AttendanceMapper attendanceMapper;
    
    private static final LocalTime STANDARD_START_TIME = LocalTime.of(8, 0);
    private static final LocalTime LATE_THRESHOLD = LocalTime.of(8, 15);
    
    public AttendanceServiceImpl(AttendanceRepository attendanceRepository,
                                 EmployeeRepository employeeRepository,
                                 AttendanceMapper attendanceMapper) {
        this.attendanceRepository = attendanceRepository;
        this.employeeRepository = employeeRepository;
        this.attendanceMapper = attendanceMapper;
    }
    
    @Override
    public List<AttendanceDTO> findAll() {
        return attendanceRepository.findAll().stream()
                .map(attendanceMapper::toDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public AttendanceDTO findById(Long id) {
        Attendance attendance = attendanceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Registro de asistencia", id));
        return attendanceMapper.toDTO(attendance);
    }
    
    @Override
    public AttendanceDTO checkIn(Long employeeId, String notes) {
        // Validate employee exists
        employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Empleado", employeeId));
        
        // Check if already checked in
        Optional<Attendance> active = attendanceRepository.findActiveAttendanceByEmployeeId(employeeId);
        if (active.isPresent()) {
            throw new BusinessException("El empleado ya tiene una asistencia activa. Debe marcar salida primero.");
        }
        
        LocalDateTime now = LocalDateTime.now();
        LocalTime currentTime = now.toLocalTime();
        
        // Determine status
        AttendanceStatus status = currentTime.isAfter(LATE_THRESHOLD) 
                ? AttendanceStatus.LATE 
                : AttendanceStatus.PRESENT;
        
        Attendance attendance = Attendance.builder()
                .employeeId(employeeId)
                .checkIn(now)
                .status(AttendanceStatus.IN_PROGRESS)
                .notes(notes)
                .build();
        
        Attendance saved = attendanceRepository.save(attendance);
        return attendanceMapper.toDTO(saved);
    }
    
    @Override
    public AttendanceDTO checkOut(Long employeeId, String notes) {
        // Get active attendance
        Attendance attendance = attendanceRepository.findActiveAttendanceByEmployeeId(employeeId)
                .orElseThrow(() -> new BusinessException("No hay registro de entrada activo para este empleado"));
        
        LocalDateTime now = LocalDateTime.now();
        attendance.setCheckOut(now);
        attendance.calculateWorkedHours();
        
        // Update status based on check-in time
        LocalTime checkInTime = attendance.getCheckIn().toLocalTime();
        if (checkInTime.isAfter(LATE_THRESHOLD)) {
            attendance.setStatus(AttendanceStatus.LATE);
        } else {
            attendance.setStatus(AttendanceStatus.PRESENT);
        }
        
        if (notes != null && !notes.isEmpty()) {
            String existingNotes = attendance.getNotes();
            attendance.setNotes(existingNotes != null ? existingNotes + " | " + notes : notes);
        }
        
        Attendance updated = attendanceRepository.save(attendance);
        return attendanceMapper.toDTO(updated);
    }
    
    @Override
    public List<AttendanceDTO> findByEmployeeId(Long employeeId) {
        return attendanceRepository.findByEmployeeId(employeeId).stream()
                .map(attendanceMapper::toDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<AttendanceDTO> findByDateRange(LocalDate startDate, LocalDate endDate) {
        return attendanceRepository.findByDateRange(startDate, endDate).stream()
                .map(attendanceMapper::toDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<AttendanceDTO> findTodayAttendances() {
        LocalDate today = LocalDate.now();
        return findByDateRange(today, today);
    }
    
    @Override
    public AttendanceDTO getActiveAttendance(Long employeeId) {
        return attendanceRepository.findActiveAttendanceByEmployeeId(employeeId)
                .map(attendanceMapper::toDTO)
                .orElse(null);
    }
    
    @Override
    public void delete(Long id) {
        if (!attendanceRepository.findById(id).isPresent()) {
            throw new ResourceNotFoundException("Registro de asistencia", id);
        }
        attendanceRepository.deleteById(id);
    }
}

