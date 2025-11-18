package com.humanmanagement.service;

import com.humanmanagement.dto.SkillDTO;
import com.humanmanagement.model.SkillType;
import java.util.List;

/**
 * Skill Service Interface
 */
public interface SkillService {
    
    List<SkillDTO> findAll();
    
    SkillDTO findById(Long id);
    
    SkillDTO create(SkillDTO skillDTO);
    
    SkillDTO update(Long id, SkillDTO skillDTO);
    
    void delete(Long id);
    
    List<SkillDTO> findByEmployeeId(Long employeeId);
    
    List<SkillDTO> findByType(SkillType type);
    
    List<SkillDTO> findByEmployeeIdAndType(Long employeeId, SkillType type);
}

