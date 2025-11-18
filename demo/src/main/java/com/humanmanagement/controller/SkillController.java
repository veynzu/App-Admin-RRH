package com.humanmanagement.controller;

import com.humanmanagement.dto.SkillDTO;
import com.humanmanagement.model.SkillType;
import com.humanmanagement.service.SkillService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/skills")
public class SkillController {
    
    private final SkillService skillService;
    
    public SkillController(SkillService skillService) {
        this.skillService = skillService;
    }
    
    @GetMapping
    public ResponseEntity<List<SkillDTO>> getAllSkills() {
        return ResponseEntity.ok(skillService.findAll());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<SkillDTO> getSkillById(@PathVariable Long id) {
        return ResponseEntity.ok(skillService.findById(id));
    }
    
    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<SkillDTO>> getSkillsByEmployee(@PathVariable Long employeeId) {
        return ResponseEntity.ok(skillService.findByEmployeeId(employeeId));
    }
    
    @GetMapping("/type/{type}")
    public ResponseEntity<List<SkillDTO>> getSkillsByType(@PathVariable SkillType type) {
        return ResponseEntity.ok(skillService.findByType(type));
    }
    
    @GetMapping("/employee/{employeeId}/type/{type}")
    public ResponseEntity<List<SkillDTO>> getSkillsByEmployeeAndType(
            @PathVariable Long employeeId,
            @PathVariable SkillType type) {
        return ResponseEntity.ok(skillService.findByEmployeeIdAndType(employeeId, type));
    }
    
    @PostMapping
    public ResponseEntity<SkillDTO> createSkill(@Valid @RequestBody SkillDTO skillDTO) {
        SkillDTO created = skillService.create(skillDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<SkillDTO> updateSkill(
            @PathVariable Long id,
            @Valid @RequestBody SkillDTO skillDTO) {
        SkillDTO updated = skillService.update(id, skillDTO);
        return ResponseEntity.ok(updated);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSkill(@PathVariable Long id) {
        skillService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

