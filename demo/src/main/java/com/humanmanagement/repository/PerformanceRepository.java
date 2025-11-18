package com.humanmanagement.repository;

import com.humanmanagement.model.Performance;
import java.util.List;
import java.util.Optional;

/**
 * Performance Repository Interface
 */
public interface PerformanceRepository {
    
    List<Performance> findAll();
    
    Optional<Performance> findById(Long id);
    
    Performance save(Performance performance);
    
    void deleteById(Long id);
    
    List<Performance> findByEmployeeId(Long employeeId);
    
    Optional<Performance> findLatestByEmployeeId(Long employeeId);
    
    List<Performance> findByPeriod(String period);
}

