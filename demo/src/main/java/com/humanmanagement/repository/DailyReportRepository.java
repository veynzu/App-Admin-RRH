package com.humanmanagement.repository;

import com.humanmanagement.model.DailyReport;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Daily Report Repository Interface
 */
public interface DailyReportRepository {
    List<DailyReport> findAll();
    Optional<DailyReport> findById(Long id);
    List<DailyReport> findByEmployeeId(Long employeeId);
    List<DailyReport> findByReportDate(LocalDate date);
    List<DailyReport> findByEmployeeIdAndReportDate(Long employeeId, LocalDate date);
    DailyReport save(DailyReport report);
    void deleteById(Long id);
}

