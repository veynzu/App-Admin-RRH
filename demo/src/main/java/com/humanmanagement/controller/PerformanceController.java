package com.humanmanagement.controller;

import com.humanmanagement.dto.PerformanceDTO;
import com.humanmanagement.service.PerformanceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/performance")
public class PerformanceController {
    
    private final PerformanceService performanceService;
    
    public PerformanceController(PerformanceService performanceService) {
        this.performanceService = performanceService;
    }
    
    @GetMapping
    public ResponseEntity<List<PerformanceDTO>> getAllPerformances() {
        return ResponseEntity.ok(performanceService.findAll());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<PerformanceDTO> getPerformanceById(@PathVariable Long id) {
        return ResponseEntity.ok(performanceService.findById(id));
    }
    
    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<PerformanceDTO>> getPerformancesByEmployee(@PathVariable Long employeeId) {
        return ResponseEntity.ok(performanceService.findByEmployeeId(employeeId));
    }
    
    @GetMapping("/employee/{employeeId}/latest")
    public ResponseEntity<PerformanceDTO> getLatestPerformance(@PathVariable Long employeeId) {
        PerformanceDTO latest = performanceService.getLatestByEmployeeId(employeeId);
        return latest != null ? ResponseEntity.ok(latest) : ResponseEntity.noContent().build();
    }
    
    @GetMapping("/period/{period}")
    public ResponseEntity<List<PerformanceDTO>> getPerformancesByPeriod(@PathVariable String period) {
        return ResponseEntity.ok(performanceService.findByPeriod(period));
    }
    
    @PostMapping
    public ResponseEntity<PerformanceDTO> createPerformance(@Valid @RequestBody PerformanceDTO performanceDTO) {
        PerformanceDTO created = performanceService.create(performanceDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<PerformanceDTO> updatePerformance(
            @PathVariable Long id,
            @Valid @RequestBody PerformanceDTO performanceDTO) {
        PerformanceDTO updated = performanceService.update(id, performanceDTO);
        return ResponseEntity.ok(updated);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePerformance(@PathVariable Long id) {
        performanceService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

