import { Component, inject, ChangeDetectionStrategy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReportService } from '../../../../core/services/report.service';

@Component({
  selector: 'app-reports',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './reports.html',
  styleUrl: './reports.scss',
  changeDetection: ChangeDetectionStrategy.OnPush
})
export class Reports {
  private reportService = inject(ReportService);
  
  currentReport = this.reportService.currentReport;
  loading = this.reportService.loading;
  
  /**
   * Generate report
   */
  generateReport(type: string): void {
    switch (type) {
      case 'EMPLOYEES':
        this.reportService.generateEmployeeReport();
        break;
      case 'ATTENDANCE':
        this.reportService.generateAttendanceReport();
        break;
      case 'PERFORMANCE':
        this.reportService.generatePerformanceReport();
        break;
      case 'SKILLS':
        this.reportService.generateSkillsReport();
        break;
    }
  }
  
  /**
   * Export to CSV
   */
  exportCSV(): void {
    this.reportService.exportToCSV();
  }
  
  /**
   * Print report
   */
  print(): void {
    this.reportService.printReport();
  }
  
  /**
   * Get table headers
   */
  getHeaders(): string[] {
    const report = this.currentReport();
    if (!report || report.data.length === 0) return [];
    return Object.keys(report.data[0]);
  }
}
