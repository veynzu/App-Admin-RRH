package com.humanmanagement.controller;

import com.humanmanagement.dto.DailyReportDTO;
import com.humanmanagement.service.DailyReportService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/daily-reports")
@Validated
public class DailyReportController {
    
    private final DailyReportService reportService;
    
    public DailyReportController(DailyReportService reportService) {
        this.reportService = reportService;
    }
    
    @GetMapping
    public ResponseEntity<List<DailyReportDTO>> getAllReports() {
        return ResponseEntity.ok(reportService.findAll());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<DailyReportDTO> getReportById(@PathVariable Long id) {
        return ResponseEntity.ok(reportService.findById(id));
    }
    
    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<DailyReportDTO>> getReportsByEmployeeId(@PathVariable Long employeeId) {
        return ResponseEntity.ok(reportService.findByEmployeeId(employeeId));
    }
    
    @GetMapping("/today")
    public ResponseEntity<List<DailyReportDTO>> getTodayReports() {
        return ResponseEntity.ok(reportService.findToday());
    }
    
    @GetMapping("/date/{date}")
    public ResponseEntity<List<DailyReportDTO>> getReportsByDate(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(reportService.findByDate(date));
    }
    
    @PostMapping
    public ResponseEntity<DailyReportDTO> createReport(@Valid @RequestBody DailyReportDTO reportDTO) {
        DailyReportDTO created = reportService.create(reportDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReport(@PathVariable Long id) {
        reportService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

