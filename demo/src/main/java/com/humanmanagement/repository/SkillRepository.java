package com.humanmanagement.repository;

import com.humanmanagement.model.Skill;
import com.humanmanagement.model.SkillType;

import java.util.List;
import java.util.Optional;

/**
 * Skill Repository Interface
 */
public interface SkillRepository {
    
    List<Skill> findAll();
    
    Optional<Skill> findById(Long id);
    
    Skill save(Skill skill);
    
    void deleteById(Long id);
    
    List<Skill> findByEmployeeId(Long employeeId);
    
    List<Skill> findByType(SkillType type);
    
    List<Skill> findByEmployeeIdAndType(Long employeeId, SkillType type);
}

