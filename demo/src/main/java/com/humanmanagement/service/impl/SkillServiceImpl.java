package com.humanmanagement.service.impl;

import com.humanmanagement.dto.SkillDTO;
import com.humanmanagement.exception.ResourceNotFoundException;
import com.humanmanagement.model.Skill;
import com.humanmanagement.model.SkillType;
import com.humanmanagement.repository.EmployeeRepository;
import com.humanmanagement.repository.SkillRepository;
import com.humanmanagement.service.SkillService;
import com.humanmanagement.util.SkillMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Skill Service Implementation
 */
@Service
public class SkillServiceImpl implements SkillService {
    
    private final SkillRepository skillRepository;
    private final EmployeeRepository employeeRepository;
    private final SkillMapper skillMapper;
    
    public SkillServiceImpl(SkillRepository skillRepository,
                            EmployeeRepository employeeRepository,
                            SkillMapper skillMapper) {
        this.skillRepository = skillRepository;
        this.employeeRepository = employeeRepository;
        this.skillMapper = skillMapper;
    }
    
    @Override
    public List<SkillDTO> findAll() {
        return skillRepository.findAll().stream()
                .map(skillMapper::toDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public SkillDTO findById(Long id) {
        Skill skill = skillRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Habilidad", id));
        return skillMapper.toDTO(skill);
    }
    
    @Override
    public SkillDTO create(SkillDTO skillDTO) {
        // Validate employee exists
        employeeRepository.findById(skillDTO.getEmployeeId())
                .orElseThrow(() -> new ResourceNotFoundException("Empleado", skillDTO.getEmployeeId()));
        
        Skill skill = skillMapper.toEntity(skillDTO);
        Skill saved = skillRepository.save(skill);
        return skillMapper.toDTO(saved);
    }
    
    @Override
    public SkillDTO update(Long id, SkillDTO skillDTO) {
        Skill existing = skillRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Habilidad", id));
        
        existing.setSkillName(skillDTO.getSkillName());
        existing.setType(skillDTO.getType());
        existing.setLevel(skillDTO.getLevel());
        existing.setAcquiredDate(skillDTO.getAcquiredDate());
        existing.setLastEvaluationDate(skillDTO.getLastEvaluationDate());
        existing.setCertifications(skillDTO.getCertifications());
        existing.setTrainingRecommendations(skillDTO.getTrainingRecommendations());
        
        Skill updated = skillRepository.save(existing);
        return skillMapper.toDTO(updated);
    }
    
    @Override
    public void delete(Long id) {
        if (!skillRepository.findById(id).isPresent()) {
            throw new ResourceNotFoundException("Habilidad", id);
        }
        skillRepository.deleteById(id);
    }
    
    @Override
    public List<SkillDTO> findByEmployeeId(Long employeeId) {
        return skillRepository.findByEmployeeId(employeeId).stream()
                .map(skillMapper::toDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<SkillDTO> findByType(SkillType type) {
        return skillRepository.findByType(type).stream()
                .map(skillMapper::toDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<SkillDTO> findByEmployeeIdAndType(Long employeeId, SkillType type) {
        return skillRepository.findByEmployeeIdAndType(employeeId, type).stream()
                .map(skillMapper::toDTO)
                .collect(Collectors.toList());
    }
}

