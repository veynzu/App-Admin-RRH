package com.humanmanagement.repository;

import com.humanmanagement.model.Performance;
import com.humanmanagement.model.PerformanceLevel;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

/**
 * In-Memory Performance Repository
 */
@Repository
public class PerformanceInMemoryRepository implements PerformanceRepository {
    
    private final Map<Long, Performance> performances = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);
    
    public PerformanceInMemoryRepository() {
        initializeSampleData();
    }
    
    @Override
    public List<Performance> findAll() {
        return new ArrayList<>(performances.values());
    }
    
    @Override
    public Optional<Performance> findById(Long id) {
        return Optional.ofNullable(performances.get(id));
    }
    
    @Override
    public Performance save(Performance performance) {
        if (performance.getId() == null) {
            performance.setId(idGenerator.getAndIncrement());
        }
        performance.calculateOverallScore();
        performances.put(performance.getId(), performance);
        return performance;
    }
    
    @Override
    public void deleteById(Long id) {
        performances.remove(id);
    }
    
    @Override
    public List<Performance> findByEmployeeId(Long employeeId) {
        return performances.values().stream()
                .filter(perf -> perf.getEmployeeId().equals(employeeId))
                .sorted(Comparator.comparing(Performance::getEvaluationDate).reversed())
                .collect(Collectors.toList());
    }
    
    @Override
    public Optional<Performance> findLatestByEmployeeId(Long employeeId) {
        return performances.values().stream()
                .filter(perf -> perf.getEmployeeId().equals(employeeId))
                .max(Comparator.comparing(Performance::getEvaluationDate));
    }
    
    @Override
    public List<Performance> findByPeriod(String period) {
        return performances.values().stream()
                .filter(perf -> perf.getPeriod().equalsIgnoreCase(period))
                .collect(Collectors.toList());
    }
    
    /**
     * Initialize sample data
     */
    private void initializeSampleData() {
        Performance perf1 = Performance.builder()
                .id(idGenerator.getAndIncrement())
                .employeeId(1L)
                .evaluationDate(LocalDate.now().minusMonths(1))
                .period("Q4-2024")
                .productivity(new BigDecimal("92"))
                .quality(new BigDecimal("88"))
                .punctuality(new BigDecimal("95"))
                .teamwork(new BigDecimal("90"))
                .strengths("Excelente capacidad técnica, proactivo, buen líder de equipo")
                .improvementAreas("Mejorar documentación de código")
                .comments("Desempeño sobresaliente en el trimestre")
                .evaluatorName("Juan Manuel Rincon")
                .build();
        perf1.calculateOverallScore();
        
        Performance perf2 = Performance.builder()
                .id(idGenerator.getAndIncrement())
                .employeeId(2L)
                .evaluationDate(LocalDate.now().minusMonths(1))
                .period("Q4-2024")
                .productivity(new BigDecimal("95"))
                .quality(new BigDecimal("93"))
                .punctuality(new BigDecimal("98"))
                .teamwork(new BigDecimal("96"))
                .strengths("Liderazgo excepcional, excelente gestión de equipos")
                .improvementAreas("Delegar más tareas")
                .comments("Rendimiento excelente")
                .evaluatorName("Director General")
                .build();
        perf2.calculateOverallScore();
        
        performances.put(perf1.getId(), perf1);
        performances.put(perf2.getId(), perf2);
    }
}

