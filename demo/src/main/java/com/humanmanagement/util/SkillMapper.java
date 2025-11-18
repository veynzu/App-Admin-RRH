package com.humanmanagement.util;

import com.humanmanagement.dto.SkillDTO;
import com.humanmanagement.model.Skill;
import com.humanmanagement.repository.EmployeeRepository;
import org.springframework.stereotype.Component;

/**
 * Skill Mapper
 */
@Component
public class SkillMapper {
    
    private final EmployeeRepository employeeRepository;
    
    public SkillMapper(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }
    
    public SkillDTO toDTO(Skill skill) {
        if (skill == null) {
            return null;
        }
        
        SkillDTO dto = SkillDTO.builder()
                .id(skill.getId())
                .employeeId(skill.getEmployeeId())
                .skillName(skill.getSkillName())
                .type(skill.getType())
                .level(skill.getLevel())
                .acquiredDate(skill.getAcquiredDate())
                .lastEvaluationDate(skill.getLastEvaluationDate())
                .certifications(skill.getCertifications())
                .trainingRecommendations(skill.getTrainingRecommendations())
                .build();
        
        // Get employee name
        employeeRepository.findById(skill.getEmployeeId())
                .ifPresent(emp -> dto.setEmployeeName(emp.getFullName()));
        
        return dto;
    }
    
    public Skill toEntity(SkillDTO dto) {
        if (dto == null) {
            return null;
        }
        
        return Skill.builder()
                .id(dto.getId())
                .employeeId(dto.getEmployeeId())
                .skillName(dto.getSkillName())
                .type(dto.getType())
                .level(dto.getLevel())
                .acquiredDate(dto.getAcquiredDate())
                .lastEvaluationDate(dto.getLastEvaluationDate())
                .certifications(dto.getCertifications())
                .trainingRecommendations(dto.getTrainingRecommendations())
                .build();
    }
}

