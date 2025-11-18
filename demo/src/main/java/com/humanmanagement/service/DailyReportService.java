package com.humanmanagement.service;

import com.humanmanagement.dto.DailyReportDTO;

import java.time.LocalDate;
import java.util.List;

/**
 * Daily Report Service Interface
 */
public interface DailyReportService {
    List<DailyReportDTO> findAll();
    DailyReportDTO findById(Long id);
    List<DailyReportDTO> findByEmployeeId(Long employeeId);
    List<DailyReportDTO> findToday();
    List<DailyReportDTO> findByDate(LocalDate date);
    DailyReportDTO create(DailyReportDTO reportDTO);
    void delete(Long id);
}

