package com.humanmanagement.service.impl;

import com.humanmanagement.dto.DailyReportDTO;
import com.humanmanagement.exception.ResourceNotFoundException;
import com.humanmanagement.model.DailyReport;
import com.humanmanagement.repository.DailyReportRepository;
import com.humanmanagement.repository.EmployeeRepository;
import com.humanmanagement.service.DailyReportService;
import com.humanmanagement.util.DailyReportMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Daily Report Service Implementation
 */
@Service
public class DailyReportServiceImpl implements DailyReportService {
    
    private final DailyReportRepository reportRepository;
    private final EmployeeRepository employeeRepository;
    private final DailyReportMapper reportMapper;
    
    public DailyReportServiceImpl(
            DailyReportRepository reportRepository,
            EmployeeRepository employeeRepository,
            DailyReportMapper reportMapper) {
        this.reportRepository = reportRepository;
        this.employeeRepository = employeeRepository;
        this.reportMapper = reportMapper;
    }
    
    @Override
    public List<DailyReportDTO> findAll() {
        return reportRepository.findAll().stream()
                .map(reportMapper::toDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public DailyReportDTO findById(Long id) {
        DailyReport report = reportRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Reporte no encontrado con ID: " + id));
        return reportMapper.toDTO(report);
    }
    
    @Override
    public List<DailyReportDTO> findByEmployeeId(Long employeeId) {
        return reportRepository.findByEmployeeId(employeeId).stream()
                .map(reportMapper::toDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<DailyReportDTO> findToday() {
        return findByDate(LocalDate.now());
    }
    
    @Override
    public List<DailyReportDTO> findByDate(LocalDate date) {
        return reportRepository.findByReportDate(date).stream()
                .map(reportMapper::toDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public DailyReportDTO create(DailyReportDTO reportDTO) {
        // Get employee name
        employeeRepository.findById(reportDTO.getEmployeeId())
                .ifPresent(employee -> 
                    reportDTO.setEmployeeName(employee.getName() + " " + employee.getLastName()));
        
        DailyReport report = reportMapper.toEntity(reportDTO);
        DailyReport saved = reportRepository.save(report);
        return reportMapper.toDTO(saved);
    }
    
    @Override
    public void delete(Long id) {
        if (!reportRepository.findById(id).isPresent()) {
            throw new ResourceNotFoundException("Reporte no encontrado con ID: " + id);
        }
        reportRepository.deleteById(id);
    }
}

