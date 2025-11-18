import { Component, inject, signal, computed, ChangeDetectionStrategy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { SkillService } from '../../../../core/services/skill.service';
import { EmployeeService } from '../../../../core/services/employee.service';

@Component({
  selector: 'app-skill-matrix',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './skill-matrix.html',
  styleUrl: './skill-matrix.scss',
  changeDetection: ChangeDetectionStrategy.OnPush
})
export class SkillMatrix {
  private skillService = inject(SkillService);
  private employeeService = inject(EmployeeService);
  
  // Signals
  skills = this.skillService.skills;
  employees = this.employeeService.employees;
  loading = this.skillService.loading;
  selectedType = signal<string | null>(null);
  selectedEmployeeId = signal<number | null>(null);
  
  // Computed - filtered skills
  filteredSkills = computed(() => {
    let result = this.skills();
    
    const type = this.selectedType();
    if (type) {
      result = result.filter(s => s.type === type);
    }
    
    const empId = this.selectedEmployeeId();
    if (empId) {
      result = result.filter(s => s.employeeId === empId);
    }
    
    return result;
  });
  
  // Computed - statistics
  totalSkills = computed(() => this.filteredSkills().length);
  
  expertSkills = computed(() => 
    this.filteredSkills().filter(s => s.level === 'EXPERT').length
  );
  
  /**
   * Get type label
   */
  getTypeLabel(type: string): string {
    const labels: any = {
      'TECHNICAL': 'Técnica',
      'SOFT': 'Blanda',
      'LANGUAGE': 'Idioma',
      'CERTIFICATION': 'Certificación'
    };
    return labels[type] || type;
  }
  
  /**
   * Get level label
   */
  getLevelLabel(level: string): string {
    const labels: any = {
      'BEGINNER': 'Principiante',
      'INTERMEDIATE': 'Intermedio',
      'ADVANCED': 'Avanzado',
      'EXPERT': 'Experto'
    };
    return labels[level] || level;
  }
  
  /**
   * Track by function
   */
  trackById(index: number, item: any): number {
    return item.id;
  }
}
