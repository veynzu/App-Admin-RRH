import { Component, inject, signal, computed, ChangeDetectionStrategy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DailyReportService } from '../../../core/services/daily-report.service';
import { EmployeeService } from '../../../core/services/employee.service';

@Component({
  selector: 'app-admin-view',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './admin-view.html',
  styleUrl: './admin-view.scss',
  changeDetection: ChangeDetectionStrategy.OnPush
})
export class AdminView {
  private dailyReportService = inject(DailyReportService);
  private employeeService = inject(EmployeeService);
  
  // Signals
  allReports = this.dailyReportService.allReports;
  employees = this.employeeService.employees;
  loading = this.dailyReportService.loading;
  selectedEmployeeId = signal<number | null>(null);
  selectedDate = signal<string>('today');
  
  // Computed - filtered reports
  filteredReports = computed(() => {
    let reports = this.allReports();
    
    // Filter by employee
    const empId = this.selectedEmployeeId();
    if (empId) {
      reports = reports.filter(r => r.employeeId === empId);
    }
    
    // Filter by date
    const dateFilter = this.selectedDate();
    if (dateFilter === 'today') {
      const today = new Date().toISOString().split('T')[0];
      reports = reports.filter(r => r.reportDate === today);
    }
    
    return reports;
  });
  
  // Statistics
  totalReports = computed(() => this.filteredReports().length);
  
  uniqueEmployees = computed(() => {
    const empIds = new Set(this.filteredReports().map(r => r.employeeId));
    return empIds.size;
  });
  
  ngOnInit(): void {
    this.employeeService.getAll().subscribe();
    this.loadReports();
  }
  
  /**
   * Load reports
   */
  loadReports(): void {
    const dateFilter = this.selectedDate();
    if (dateFilter === 'today') {
      this.dailyReportService.getToday().subscribe();
    } else {
      this.dailyReportService.getAll().subscribe();
    }
  }
  
  /**
   * Track by function
   */
  trackById(index: number, item: any): number {
    return item.id;
  }
}
