import { Component, inject, computed, ChangeDetectionStrategy } from '@angular/core';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { EmployeeService } from '../../core/services/employee.service';
import { AttendanceService } from '../../core/services/attendance.service';
import { PerformanceService } from '../../core/services/performance.service';
import { SkillService } from '../../core/services/skill.service';
import { AuthService } from '../../core/services/auth.service';
import { EmployeeStatus } from '../../core/models/employee.model';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.scss',
  changeDetection: ChangeDetectionStrategy.OnPush
})
export class Dashboard {
  private employeeService = inject(EmployeeService);
  private attendanceService = inject(AttendanceService);
  private performanceService = inject(PerformanceService);
  private skillService = inject(SkillService);
  private authService = inject(AuthService);
  private router = inject(Router);
  
  // Signals
  employees = this.employeeService.employees;
  attendances = this.attendanceService.todayAttendances;
  performances = this.performanceService.performances;
  skills = this.skillService.skills;
  loading = this.employeeService.loading;
  currentUser = this.authService.currentUser;
  
  // Employee Statistics
  totalEmployees = computed(() => this.employees().length);
  
  activeEmployees = computed(() => 
    this.employees().filter(e => e.status === EmployeeStatus.ACTIVE).length
  );
  
  inactiveEmployees = computed(() => 
    this.employees().filter(e => e.status === EmployeeStatus.INACTIVE).length
  );
  
  onLeaveEmployees = computed(() => 
    this.employees().filter(e => e.status === EmployeeStatus.ON_LEAVE).length
  );
  
  // Attendance Statistics
  presentToday = computed(() => 
    this.attendances().filter(a => a.status === 'PRESENT' || a.status === 'IN_PROGRESS').length
  );
  
  lateToday = computed(() => 
    this.attendances().filter(a => a.status === 'LATE').length
  );
  
  attendanceRate = computed(() => {
    const total = this.activeEmployees();
    if (total === 0) return 0;
    return Math.round((this.presentToday() / total) * 100);
  });
  
  // Performance Statistics
  averagePerformance = computed(() => {
    const perfs = this.performances();
    if (perfs.length === 0) return 0;
    const sum = perfs.reduce((acc, p) => acc + p.overallScore, 0);
    return Math.round(sum / perfs.length);
  });
  
  excellentPerformances = computed(() => 
    this.performances().filter(p => p.level === 'EXCELLENT').length
  );
  
  needsImprovementCount = computed(() => 
    this.performances().filter(p => p.level === 'NEEDS_IMPROVEMENT').length
  );
  
  // Skills Statistics
  totalSkills = computed(() => this.skills().length);
  
  expertSkills = computed(() => 
    this.skills().filter(s => s.level === 'EXPERT').length
  );
  
  technicalSkills = computed(() => 
    this.skills().filter(s => s.type === 'TECHNICAL').length
  );
  
  // Department Distribution
  departments = computed(() => {
    const deptMap = new Map<string, number>();
    this.employees().forEach(emp => {
      const count = deptMap.get(emp.department) || 0;
      deptMap.set(emp.department, count + 1);
    });
    return Array.from(deptMap.entries())
      .map(([name, count]) => ({ name, count }))
      .sort((a, b) => b.count - a.count);
  });
  
  // Top Performers
  topPerformers = computed(() => {
    return [...this.performances()]
      .sort((a, b) => b.overallScore - a.overallScore)
      .slice(0, 5);
  });
  
  // Recent Hires
  recentHires = computed(() => {
    return [...this.employees()]
      .sort((a, b) => new Date(b.hireDate).getTime() - new Date(a.hireDate).getTime())
      .slice(0, 5);
  });
  
  ngOnInit(): void {
    this.loadAllData();
  }
  
  /**
   * Load all dashboard data
   */
  loadAllData(): void {
    this.employeeService.getAll().subscribe();
    this.attendanceService.getTodayAttendances().subscribe();
    this.performanceService.getAll().subscribe();
    this.skillService.getAll().subscribe();
  }
  
  /**
   * Navigate to section
   */
  navigateTo(route: string): void {
    this.router.navigate([route]);
  }
  
  /**
   * Track by function
   */
  trackById(index: number, item: any): number {
    return item.id || index;
  }
}
