package com.humanmanagement.repository;

import com.humanmanagement.model.DailyReport;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

/**
 * In-Memory implementation of Daily Report Repository
 */
@Repository
public class DailyReportInMemoryRepository implements DailyReportRepository {
    
    private final Map<Long, DailyReport> reports = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);
    
    public DailyReportInMemoryRepository() {
        initializeSampleData();
    }
    
    @Override
    public List<DailyReport> findAll() {
        return new ArrayList<>(reports.values());
    }
    
    @Override
    public Optional<DailyReport> findById(Long id) {
        return Optional.ofNullable(reports.get(id));
    }
    
    @Override
    public List<DailyReport> findByEmployeeId(Long employeeId) {
        return reports.values().stream()
                .filter(report -> report.getEmployeeId().equals(employeeId))
                .sorted(Comparator.comparing(DailyReport::getSubmittedAt).reversed())
                .collect(Collectors.toList());
    }
    
    @Override
    public List<DailyReport> findByReportDate(LocalDate date) {
        return reports.values().stream()
                .filter(report -> report.getReportDate().equals(date))
                .sorted(Comparator.comparing(DailyReport::getSubmittedAt).reversed())
                .collect(Collectors.toList());
    }
    
    @Override
    public List<DailyReport> findByEmployeeIdAndReportDate(Long employeeId, LocalDate date) {
        return reports.values().stream()
                .filter(report -> report.getEmployeeId().equals(employeeId) 
                        && report.getReportDate().equals(date))
                .sorted(Comparator.comparing(DailyReport::getSubmittedAt).reversed())
                .collect(Collectors.toList());
    }
    
    @Override
    public DailyReport save(DailyReport report) {
        if (report.getId() == null) {
            report.setId(idGenerator.getAndIncrement());
        }
        if (report.getSubmittedAt() == null) {
            report.setSubmittedAt(LocalDateTime.now());
        }
        if (report.getReportDate() == null) {
            report.setReportDate(LocalDate.now());
        }
        reports.put(report.getId(), report);
        return report;
    }
    
    @Override
    public void deleteById(Long id) {
        reports.remove(id);
    }
    
    /**
     * Initialize sample data
     */
    private void initializeSampleData() {
        LocalDate today = LocalDate.now();
        LocalDate yesterday = today.minusDays(1);
        
        DailyReport report1 = DailyReport.builder()
                .id(idGenerator.getAndIncrement())
                .employeeId(1L)
                .employeeName("Andres Ruiz")
                .subject("Desarrollo de módulo de reportes")
                .description("Implementé la funcionalidad completa del módulo de reportes dinámicos. Incluye generación de reportes de empleados, asistencia, desempeño y habilidades. También agregué la función de exportar a CSV.")
                .reportDate(today)
                .submittedAt(LocalDateTime.now().minusHours(2))
                .build();
        
        DailyReport report2 = DailyReport.builder()
                .id(idGenerator.getAndIncrement())
                .employeeId(1L)
                .employeeName("Andres Ruiz")
                .subject("Corrección de bugs en el frontend")
                .description("Resolví varios problemas de TypeScript relacionados con los modelos de datos. Específicamente, corregí las propiedades del modelo Skill que no coincidían entre frontend y backend.")
                .reportDate(yesterday)
                .submittedAt(LocalDateTime.now().minusDays(1).minusHours(5))
                .build();
        
        DailyReport report3 = DailyReport.builder()
                .id(idGenerator.getAndIncrement())
                .employeeId(3L)
                .employeeName("Carlos Londoño")
                .subject("Análisis de requerimientos")
                .description("Realicé el análisis detallado de los nuevos requerimientos del sistema. Documenté casos de uso y diagramas de flujo para las funcionalidades solicitadas.")
                .reportDate(today)
                .submittedAt(LocalDateTime.now().minusHours(1))
                .build();
        
        reports.put(report1.getId(), report1);
        reports.put(report2.getId(), report2);
        reports.put(report3.getId(), report3);
    }
}

