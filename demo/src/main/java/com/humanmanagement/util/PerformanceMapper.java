package com.humanmanagement.util;

import com.humanmanagement.dto.PerformanceDTO;
import com.humanmanagement.model.Performance;
import com.humanmanagement.repository.EmployeeRepository;
import org.springframework.stereotype.Component;

/**
 * Performance Mapper
 */
@Component
public class PerformanceMapper {
    
    private final EmployeeRepository employeeRepository;
    
    public PerformanceMapper(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }
    
    public PerformanceDTO toDTO(Performance performance) {
        if (performance == null) {
            return null;
        }
        
        PerformanceDTO dto = PerformanceDTO.builder()
                .id(performance.getId())
                .employeeId(performance.getEmployeeId())
                .evaluationDate(performance.getEvaluationDate())
                .period(performance.getPeriod())
                .productivity(performance.getProductivity())
                .quality(performance.getQuality())
                .punctuality(performance.getPunctuality())
                .teamwork(performance.getTeamwork())
                .strengths(performance.getStrengths())
                .improvementAreas(performance.getImprovementAreas())
                .comments(performance.getComments())
                .evaluatorName(performance.getEvaluatorName())
                .overallScore(performance.getOverallScore())
                .level(performance.getLevel())
                .build();
        
        // Get employee name
        employeeRepository.findById(performance.getEmployeeId())
                .ifPresent(emp -> dto.setEmployeeName(emp.getFullName()));
        
        return dto;
    }
    
    public Performance toEntity(PerformanceDTO dto) {
        if (dto == null) {
            return null;
        }
        
        Performance performance = Performance.builder()
                .id(dto.getId())
                .employeeId(dto.getEmployeeId())
                .evaluationDate(dto.getEvaluationDate())
                .period(dto.getPeriod())
                .productivity(dto.getProductivity())
                .quality(dto.getQuality())
                .punctuality(dto.getPunctuality())
                .teamwork(dto.getTeamwork())
                .strengths(dto.getStrengths())
                .improvementAreas(dto.getImprovementAreas())
                .comments(dto.getComments())
                .evaluatorName(dto.getEvaluatorName())
                .build();
        
        performance.calculateOverallScore();
        return performance;
    }
}

