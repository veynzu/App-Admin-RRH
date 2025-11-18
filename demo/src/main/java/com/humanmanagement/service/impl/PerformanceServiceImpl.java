package com.humanmanagement.service.impl;

import com.humanmanagement.dto.PerformanceDTO;
import com.humanmanagement.exception.ResourceNotFoundException;
import com.humanmanagement.model.Performance;
import com.humanmanagement.repository.EmployeeRepository;
import com.humanmanagement.repository.PerformanceRepository;
import com.humanmanagement.service.PerformanceService;
import com.humanmanagement.util.PerformanceMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Performance Service Implementation
 */
@Service
public class PerformanceServiceImpl implements PerformanceService {
    
    private final PerformanceRepository performanceRepository;
    private final EmployeeRepository employeeRepository;
    private final PerformanceMapper performanceMapper;
    
    public PerformanceServiceImpl(PerformanceRepository performanceRepository,
                                  EmployeeRepository employeeRepository,
                                  PerformanceMapper performanceMapper) {
        this.performanceRepository = performanceRepository;
        this.employeeRepository = employeeRepository;
        this.performanceMapper = performanceMapper;
    }
    
    @Override
    public List<PerformanceDTO> findAll() {
        return performanceRepository.findAll().stream()
                .map(performanceMapper::toDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public PerformanceDTO findById(Long id) {
        Performance performance = performanceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Evaluación de desempeño", id));
        return performanceMapper.toDTO(performance);
    }
    
    @Override
    public PerformanceDTO create(PerformanceDTO performanceDTO) {
        // Validate employee exists
        employeeRepository.findById(performanceDTO.getEmployeeId())
                .orElseThrow(() -> new ResourceNotFoundException("Empleado", performanceDTO.getEmployeeId()));
        
        Performance performance = performanceMapper.toEntity(performanceDTO);
        Performance saved = performanceRepository.save(performance);
        return performanceMapper.toDTO(saved);
    }
    
    @Override
    public PerformanceDTO update(Long id, PerformanceDTO performanceDTO) {
        Performance existing = performanceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Evaluación de desempeño", id));
        
        existing.setEvaluationDate(performanceDTO.getEvaluationDate());
        existing.setPeriod(performanceDTO.getPeriod());
        existing.setProductivity(performanceDTO.getProductivity());
        existing.setQuality(performanceDTO.getQuality());
        existing.setPunctuality(performanceDTO.getPunctuality());
        existing.setTeamwork(performanceDTO.getTeamwork());
        existing.setStrengths(performanceDTO.getStrengths());
        existing.setImprovementAreas(performanceDTO.getImprovementAreas());
        existing.setComments(performanceDTO.getComments());
        existing.setEvaluatorName(performanceDTO.getEvaluatorName());
        
        Performance updated = performanceRepository.save(existing);
        return performanceMapper.toDTO(updated);
    }
    
    @Override
    public void delete(Long id) {
        if (!performanceRepository.findById(id).isPresent()) {
            throw new ResourceNotFoundException("Evaluación de desempeño", id);
        }
        performanceRepository.deleteById(id);
    }
    
    @Override
    public List<PerformanceDTO> findByEmployeeId(Long employeeId) {
        return performanceRepository.findByEmployeeId(employeeId).stream()
                .map(performanceMapper::toDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public PerformanceDTO getLatestByEmployeeId(Long employeeId) {
        return performanceRepository.findLatestByEmployeeId(employeeId)
                .map(performanceMapper::toDTO)
                .orElse(null);
    }
    
    @Override
    public List<PerformanceDTO> findByPeriod(String period) {
        return performanceRepository.findByPeriod(period).stream()
                .map(performanceMapper::toDTO)
                .collect(Collectors.toList());
    }
}

