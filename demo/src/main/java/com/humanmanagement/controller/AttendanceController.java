package com.humanmanagement.controller;

import com.humanmanagement.dto.AttendanceDTO;
import com.humanmanagement.service.AttendanceService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/attendance")
public class AttendanceController {
    
    private final AttendanceService attendanceService;
    
    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }
    
    @GetMapping
    public ResponseEntity<List<AttendanceDTO>> getAllAttendances() {
        return ResponseEntity.ok(attendanceService.findAll());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<AttendanceDTO> getAttendanceById(@PathVariable Long id) {
        return ResponseEntity.ok(attendanceService.findById(id));
    }
    
    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<AttendanceDTO>> getAttendancesByEmployee(@PathVariable Long employeeId) {
        return ResponseEntity.ok(attendanceService.findByEmployeeId(employeeId));
    }
    
    @GetMapping("/today")
    public ResponseEntity<List<AttendanceDTO>> getTodayAttendances() {
        return ResponseEntity.ok(attendanceService.findTodayAttendances());
    }
    
    @GetMapping("/active/{employeeId}")
    public ResponseEntity<AttendanceDTO> getActiveAttendance(@PathVariable Long employeeId) {
        AttendanceDTO active = attendanceService.getActiveAttendance(employeeId);
        return active != null ? ResponseEntity.ok(active) : ResponseEntity.noContent().build();
    }
    
    @PostMapping("/check-in/{employeeId}")
    public ResponseEntity<AttendanceDTO> checkIn(
            @PathVariable Long employeeId,
            @RequestParam(required = false) String notes) {
        AttendanceDTO attendance = attendanceService.checkIn(employeeId, notes);
        return ResponseEntity.status(HttpStatus.CREATED).body(attendance);
    }
    
    @PostMapping("/check-out/{employeeId}")
    public ResponseEntity<AttendanceDTO> checkOut(
            @PathVariable Long employeeId,
            @RequestParam(required = false) String notes) {
        AttendanceDTO attendance = attendanceService.checkOut(employeeId, notes);
        return ResponseEntity.ok(attendance);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAttendance(@PathVariable Long id) {
        attendanceService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

