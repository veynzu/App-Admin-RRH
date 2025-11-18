package com.humanmanagement.dto;

import com.humanmanagement.model.PerformanceLevel;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Performance Data Transfer Object
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PerformanceDTO {
    
    private Long id;
    
    @NotNull(message = "El ID del empleado es obligatorio")
    private Long employeeId;
    
    private String employeeName; // For display
    
    @NotNull(message = "La fecha de evaluación es obligatoria")
    private LocalDate evaluationDate;
    
    @NotBlank(message = "El período es obligatorio")
    private String period;
    
    @NotNull(message = "La productividad es obligatoria")
    @DecimalMin(value = "0", message = "La productividad debe ser mayor o igual a 0")
    @DecimalMax(value = "100", message = "La productividad debe ser menor o igual a 100")
    private BigDecimal productivity;
    
    @NotNull(message = "La calidad es obligatoria")
    @DecimalMin(value = "0", message = "La calidad debe ser mayor o igual a 0")
    @DecimalMax(value = "100", message = "La calidad debe ser menor o igual a 100")
    private BigDecimal quality;
    
    @NotNull(message = "La puntualidad es obligatoria")
    @DecimalMin(value = "0", message = "La puntualidad debe ser mayor o igual a 0")
    @DecimalMax(value = "100", message = "La puntualidad debe ser menor o igual a 100")
    private BigDecimal punctuality;
    
    @NotNull(message = "El trabajo en equipo es obligatorio")
    @DecimalMin(value = "0", message = "El trabajo en equipo debe ser mayor o igual a 0")
    @DecimalMax(value = "100", message = "El trabajo en equipo debe ser menor o igual a 100")
    private BigDecimal teamwork;
    
    private String strengths;
    private String improvementAreas;
    private String comments;
    private String evaluatorName;
    private BigDecimal overallScore;
    private PerformanceLevel level;
}

