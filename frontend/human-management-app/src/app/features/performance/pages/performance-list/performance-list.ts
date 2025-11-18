import { Component, inject, signal, computed, ChangeDetectionStrategy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { PerformanceService } from '../../../../core/services/performance.service';
import { EmployeeService } from '../../../../core/services/employee.service';

@Component({
  selector: 'app-performance-list',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './performance-list.html',
  styleUrl: './performance-list.scss',
  changeDetection: ChangeDetectionStrategy.OnPush
})
export class PerformanceList {
  private performanceService = inject(PerformanceService);
  private employeeService = inject(EmployeeService);
  
  // Signals
  performances = this.performanceService.performances;
  employees = this.employeeService.employees;
  loading = this.performanceService.loading;
  selectedEmployeeId = signal<number | null>(null);
  
  // Computed - filtered performances
  filteredPerformances = computed(() => {
    const empId = this.selectedEmployeeId();
    if (!empId) return this.performances();
    return this.performances().filter(p => p.employeeId === empId);
  });
  
  // Computed - statistics
  averageScore = computed(() => {
    const perfs = this.filteredPerformances();
    if (perfs.length === 0) return 0;
    const sum = perfs.reduce((acc, p) => acc + p.overallScore, 0);
    return (sum / perfs.length).toFixed(1);
  });
  
  /**
   * Get level label
   */
  getLevelLabel(level: string): string {
    const labels: any = {
      'EXCELLENT': 'Excelente',
      'GOOD': 'Bueno',
      'SATISFACTORY': 'Satisfactorio',
      'NEEDS_IMPROVEMENT': 'Necesita Mejorar'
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
