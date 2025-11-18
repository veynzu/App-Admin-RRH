package com.humanmanagement.dto;

import com.humanmanagement.model.SkillLevel;
import com.humanmanagement.model.SkillType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * Skill Data Transfer Object
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SkillDTO {
    
    private Long id;
    
    @NotNull(message = "El ID del empleado es obligatorio")
    private Long employeeId;
    
    private String employeeName; // For display
    
    @NotBlank(message = "El nombre de la habilidad es obligatorio")
    private String skillName;
    
    @NotNull(message = "El tipo de habilidad es obligatorio")
    private SkillType type;
    
    @NotNull(message = "El nivel de habilidad es obligatorio")
    private SkillLevel level;
    
    private LocalDate acquiredDate;
    private LocalDate lastEvaluationDate;
    private String certifications;
    private String trainingRecommendations;
}

