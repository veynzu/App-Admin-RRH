import { Injectable, inject, signal } from '@angular/core';
import { EmployeeService } from './employee.service';
import { AttendanceService } from './attendance.service';
import { PerformanceService } from './performance.service';
import { SkillService } from './skill.service';

export interface Report {
  type: 'EMPLOYEES' | 'ATTENDANCE' | 'PERFORMANCE' | 'SKILLS';
  title: string;
  data: any[];
  generatedAt: Date;
}

@Injectable({
  providedIn: 'root'
})
export class ReportService {
  private employeeService = inject(EmployeeService);
  private attendanceService = inject(AttendanceService);
  private performanceService = inject(PerformanceService);
  private skillService = inject(SkillService);
  
  currentReport = signal<Report | null>(null);
  loading = signal(false);
  
  /**
   * Generate Employee Report
   */
  generateEmployeeReport(): void {
    this.loading.set(true);
    const employees = this.employeeService.employees();
    
    this.currentReport.set({
      type: 'EMPLOYEES',
      title: 'Reporte de Empleados',
      data: employees.map(emp => ({
        'ID': emp.id,
        'Nombre': `${emp.name} ${emp.lastName}`,
        'Email': emp.email,
        'Cargo': emp.position,
        'Departamento': emp.department,
        'Fecha Contratación': emp.hireDate,
        'Salario': emp.salary,
        'Teléfono': emp.phone || 'N/A',
        'Estado': emp.status
      })),
      generatedAt: new Date()
    });
    
    this.loading.set(false);
  }
  
  /**
   * Generate Attendance Report
   */
  generateAttendanceReport(): void {
    this.loading.set(true);
    const attendances = this.attendanceService.todayAttendances();
    
    this.currentReport.set({
      type: 'ATTENDANCE',
      title: 'Reporte de Asistencia de Hoy',
      data: attendances.map(att => ({
        'ID': att.id,
        'Empleado': att.employeeName,
        'Entrada': att.checkIn,
        'Salida': att.checkOut || 'Aún trabajando',
        'Horas Trabajadas': att.workedHours || '-',
        'Estado': att.status,
        'Notas': att.notes || 'Sin notas'
      })),
      generatedAt: new Date()
    });
    
    this.loading.set(false);
  }
  
  /**
   * Generate Performance Report
   */
  generatePerformanceReport(): void {
    this.loading.set(true);
    const performances = this.performanceService.performances();
    
    this.currentReport.set({
      type: 'PERFORMANCE',
      title: 'Reporte de Evaluación de Desempeño',
      data: performances.map(perf => ({
        'ID': perf.id,
        'Empleado': perf.employeeName,
        'Período': perf.period,
        'Productividad': perf.productivity,
        'Calidad': perf.quality,
        'Puntualidad': perf.punctuality,
        'Trabajo en Equipo': perf.teamwork,
        'Puntaje General': perf.overallScore,
        'Nivel': perf.level,
        'Evaluador': perf.evaluatorName,
        'Fecha Evaluación': perf.evaluationDate
      })),
      generatedAt: new Date()
    });
    
    this.loading.set(false);
  }
  
  /**
   * Generate Skills Report
   */
  generateSkillsReport(): void {
    this.loading.set(true);
    const skills = this.skillService.skills();
    
    this.currentReport.set({
      type: 'SKILLS',
      title: 'Reporte de Habilidades',
      data: skills.map(skill => ({
        'ID': skill.id,
        'Empleado': skill.employeeName,
        'Habilidad': skill.skillName,
        'Tipo': skill.type,
        'Nivel': skill.level,
        'Fecha Adquisición': skill.acquiredDate || 'N/A',
        'Certificaciones': skill.certifications || 'Sin certificaciones',
        'Recomendaciones': skill.trainingRecommendations || 'Ninguna'
      })),
      generatedAt: new Date()
    });
    
    this.loading.set(false);
  }
  
  /**
   * Export to CSV
   */
  exportToCSV(): void {
    const report = this.currentReport();
    if (!report || report.data.length === 0) {
      alert('No hay datos para exportar');
      return;
    }
    
    // Get headers from first object
    const headers = Object.keys(report.data[0]);
    
    // Create CSV content
    let csv = headers.join(',') + '\n';
    report.data.forEach(row => {
      const values = headers.map(header => {
        const value = row[header];
        return `"${value}"`;
      });
      csv += values.join(',') + '\n';
    });
    
    // Download file
    const blob = new Blob([csv], { type: 'text/csv;charset=utf-8;' });
    const link = document.createElement('a');
    const url = URL.createObjectURL(blob);
    link.setAttribute('href', url);
    link.setAttribute('download', `${report.type}_${Date.now()}.csv`);
    link.style.visibility = 'hidden';
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
  }
  
  /**
   * Print report
   */
  printReport(): void {
    window.print();
  }
}

