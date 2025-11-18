package com.humanmanagement.repository;

import com.humanmanagement.model.Attendance;
import com.humanmanagement.model.AttendanceStatus;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

/**
 * In-Memory Attendance Repository
 */
@Repository
public class AttendanceInMemoryRepository implements AttendanceRepository {
    
    private final Map<Long, Attendance> attendances = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);
    
    public AttendanceInMemoryRepository() {
        initializeSampleData();
    }
    
    @Override
    public List<Attendance> findAll() {
        return new ArrayList<>(attendances.values());
    }
    
    @Override
    public Optional<Attendance> findById(Long id) {
        return Optional.ofNullable(attendances.get(id));
    }
    
    @Override
    public Attendance save(Attendance attendance) {
        if (attendance.getId() == null) {
            attendance.setId(idGenerator.getAndIncrement());
        }
        attendance.calculateWorkedHours();
        attendances.put(attendance.getId(), attendance);
        return attendance;
    }
    
    @Override
    public void deleteById(Long id) {
        attendances.remove(id);
    }
    
    @Override
    public List<Attendance> findByEmployeeId(Long employeeId) {
        return attendances.values().stream()
                .filter(att -> att.getEmployeeId().equals(employeeId))
                .sorted(Comparator.comparing(Attendance::getCheckIn).reversed())
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Attendance> findByEmployeeIdAndDateRange(Long employeeId, LocalDate startDate, LocalDate endDate) {
        return attendances.values().stream()
                .filter(att -> att.getEmployeeId().equals(employeeId))
                .filter(att -> {
                    LocalDate attDate = att.getCheckIn().toLocalDate();
                    return !attDate.isBefore(startDate) && !attDate.isAfter(endDate);
                })
                .sorted(Comparator.comparing(Attendance::getCheckIn).reversed())
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Attendance> findByDateRange(LocalDate startDate, LocalDate endDate) {
        return attendances.values().stream()
                .filter(att -> {
                    LocalDate attDate = att.getCheckIn().toLocalDate();
                    return !attDate.isBefore(startDate) && !attDate.isAfter(endDate);
                })
                .sorted(Comparator.comparing(Attendance::getCheckIn).reversed())
                .collect(Collectors.toList());
    }
    
    @Override
    public Optional<Attendance> findActiveAttendanceByEmployeeId(Long employeeId) {
        return attendances.values().stream()
                .filter(att -> att.getEmployeeId().equals(employeeId))
                .filter(att -> att.getCheckOut() == null)
                .findFirst();
    }
    
    @Override
    public List<Attendance> findByStatus(AttendanceStatus status) {
        return attendances.values().stream()
                .filter(att -> att.getStatus() == status)
                .collect(Collectors.toList());
    }
    
    /**
     * Initialize sample data
     */
    private void initializeSampleData() {
        LocalDate today = LocalDate.now();
        
        // Juan - Check in today
        Attendance att1 = Attendance.builder()
                .id(idGenerator.getAndIncrement())
                .employeeId(1L)
                .checkIn(LocalDateTime.of(today, java.time.LocalTime.of(8, 30)))
                .checkOut(LocalDateTime.of(today, java.time.LocalTime.of(17, 45)))
                .status(AttendanceStatus.PRESENT)
                .build();
        att1.calculateWorkedHours();
        
        // María - Check in today
        Attendance att2 = Attendance.builder()
                .id(idGenerator.getAndIncrement())
                .employeeId(2L)
                .checkIn(LocalDateTime.of(today, java.time.LocalTime.of(8, 45)))
                .checkOut(LocalDateTime.of(today, java.time.LocalTime.of(18, 0)))
                .status(AttendanceStatus.LATE)
                .notes("Llegó 15 minutos tarde")
                .build();
        att2.calculateWorkedHours();
        
        // Carlos - In progress
        Attendance att3 = Attendance.builder()
                .id(idGenerator.getAndIncrement())
                .employeeId(3L)
                .checkIn(LocalDateTime.of(today, java.time.LocalTime.of(8, 15)))
                .checkOut(null)
                .status(AttendanceStatus.IN_PROGRESS)
                .build();
        
        attendances.put(att1.getId(), att1);
        attendances.put(att2.getId(), att2);
        attendances.put(att3.getId(), att3);
    }
}

