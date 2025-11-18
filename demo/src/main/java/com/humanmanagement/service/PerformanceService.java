package com.humanmanagement.service;

import com.humanmanagement.dto.PerformanceDTO;
import java.util.List;

/**
 * Performance Service Interface
 */
public interface PerformanceService {
    
    List<PerformanceDTO> findAll();
    
    PerformanceDTO findById(Long id);
    
    PerformanceDTO create(PerformanceDTO performanceDTO);
    
    PerformanceDTO update(Long id, PerformanceDTO performanceDTO);
    
    void delete(Long id);
    
    List<PerformanceDTO> findByEmployeeId(Long employeeId);
    
    PerformanceDTO getLatestByEmployeeId(Long employeeId);
    
    List<PerformanceDTO> findByPeriod(String period);
}

