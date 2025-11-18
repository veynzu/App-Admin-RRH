package com.humanmanagement.repository;

import com.humanmanagement.model.Skill;
import com.humanmanagement.model.SkillLevel;
import com.humanmanagement.model.SkillType;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

/**
 * In-Memory Skill Repository
 */
@Repository
public class SkillInMemoryRepository implements SkillRepository {
    
    private final Map<Long, Skill> skills = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);
    
    public SkillInMemoryRepository() {
        initializeSampleData();
    }
    
    @Override
    public List<Skill> findAll() {
        return new ArrayList<>(skills.values());
    }
    
    @Override
    public Optional<Skill> findById(Long id) {
        return Optional.ofNullable(skills.get(id));
    }
    
    @Override
    public Skill save(Skill skill) {
        if (skill.getId() == null) {
            skill.setId(idGenerator.getAndIncrement());
        }
        skills.put(skill.getId(), skill);
        return skill;
    }
    
    @Override
    public void deleteById(Long id) {
        skills.remove(id);
    }
    
    @Override
    public List<Skill> findByEmployeeId(Long employeeId) {
        return skills.values().stream()
                .filter(skill -> skill.getEmployeeId().equals(employeeId))
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Skill> findByType(SkillType type) {
        return skills.values().stream()
                .filter(skill -> skill.getType() == type)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Skill> findByEmployeeIdAndType(Long employeeId, SkillType type) {
        return skills.values().stream()
                .filter(skill -> skill.getEmployeeId().equals(employeeId))
                .filter(skill -> skill.getType() == type)
                .collect(Collectors.toList());
    }
    
    /**
     * Initialize sample data
     */
    private void initializeSampleData() {
        // Juan - Technical skills
        Skill skill1 = Skill.builder()
                .id(idGenerator.getAndIncrement())
                .employeeId(1L)
                .skillName("Java")
                .type(SkillType.TECHNICAL)
                .level(SkillLevel.EXPERT)
                .acquiredDate(LocalDate.of(2018, 1, 1))
                .lastEvaluationDate(LocalDate.now().minusMonths(3))
                .certifications("Oracle Certified Professional Java SE 11")
                .build();
        
        Skill skill2 = Skill.builder()
                .id(idGenerator.getAndIncrement())
                .employeeId(1L)
                .skillName("Spring Boot")
                .type(SkillType.TECHNICAL)
                .level(SkillLevel.ADVANCED)
                .acquiredDate(LocalDate.of(2019, 6, 1))
                .lastEvaluationDate(LocalDate.now().minusMonths(3))
                .trainingRecommendations("Microservicios avanzados")
                .build();
        
        Skill skill3 = Skill.builder()
                .id(idGenerator.getAndIncrement())
                .employeeId(1L)
                .skillName("Liderazgo")
                .type(SkillType.SOFT)
                .level(SkillLevel.INTERMEDIATE)
                .acquiredDate(LocalDate.of(2020, 1, 1))
                .lastEvaluationDate(LocalDate.now().minusMonths(6))
                .trainingRecommendations("Curso de gestión de equipos")
                .build();
        
        // María - Soft skills
        Skill skill4 = Skill.builder()
                .id(idGenerator.getAndIncrement())
                .employeeId(2L)
                .skillName("Gestión de Talento")
                .type(SkillType.TECHNICAL)
                .level(SkillLevel.EXPERT)
                .acquiredDate(LocalDate.of(2015, 1, 1))
                .lastEvaluationDate(LocalDate.now().minusMonths(2))
                .certifications("SHRM-CP Certified Professional")
                .build();
        
        Skill skill5 = Skill.builder()
                .id(idGenerator.getAndIncrement())
                .employeeId(2L)
                .skillName("Comunicación")
                .type(SkillType.SOFT)
                .level(SkillLevel.EXPERT)
                .acquiredDate(LocalDate.of(2014, 1, 1))
                .lastEvaluationDate(LocalDate.now().minusMonths(2))
                .build();
        
        // Carlos - Technical skills
        Skill skill6 = Skill.builder()
                .id(idGenerator.getAndIncrement())
                .employeeId(3L)
                .skillName("SQL")
                .type(SkillType.TECHNICAL)
                .level(SkillLevel.ADVANCED)
                .acquiredDate(LocalDate.of(2020, 1, 1))
                .lastEvaluationDate(LocalDate.now().minusMonths(1))
                .build();
        
        skills.put(skill1.getId(), skill1);
        skills.put(skill2.getId(), skill2);
        skills.put(skill3.getId(), skill3);
        skills.put(skill4.getId(), skill4);
        skills.put(skill5.getId(), skill5);
        skills.put(skill6.getId(), skill6);
    }
}

