package com.humanmanagement.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * Skill entity
 * Represents employee skills and competencies
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Skill {
    
    private Long id;
    private Long employeeId;
    private String skillName;
    private SkillType type;
    private SkillLevel level;
    private LocalDate acquiredDate;
    private LocalDate lastEvaluationDate;
    private String certifications;
    private String trainingRecommendations;
}

