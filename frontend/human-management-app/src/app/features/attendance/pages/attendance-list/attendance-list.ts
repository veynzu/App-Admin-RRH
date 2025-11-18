import { Component, inject, signal, computed, ChangeDetectionStrategy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AttendanceService } from '../../../../core/services/attendance.service';
import { EmployeeService } from '../../../../core/services/employee.service';
import { AuthService } from '../../../../core/services/auth.service';

@Component({
  selector: 'app-attendance-list',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './attendance-list.html',
  styleUrl: './attendance-list.scss',
  changeDetection: ChangeDetectionStrategy.OnPush
})
export class AttendanceList {
  private attendanceService = inject(AttendanceService);
  private employeeService = inject(EmployeeService);
  private authService = inject(AuthService);
  
  // Signals
  todayAttendances = this.attendanceService.todayAttendances;
  employees = this.employeeService.employees;
  loading = this.attendanceService.loading;
  currentUser = this.authService.currentUser;
  selectedEmployeeId = signal<number | null>(null);
  notes = signal<string>('');
  errorMessage = signal<string>('');
  successMessage = signal<string>('');
  
  // Computed - employee's active attendance
  activeAttendance = signal<any>(null);
  
  ngOnInit(): void {
    this.loadData();
  }
  
  /**
   * Load data
   */
  loadData(): void {
    this.attendanceService.getTodayAttendances().subscribe();
    
    // If employee, load their active attendance
    const user = this.currentUser();
    if (user?.employeeId) {
      this.selectedEmployeeId.set(user.employeeId);
      this.loadActiveAttendance(user.employeeId);
    }
  }
  
  /**
   * Load active attendance
   */
  loadActiveAttendance(employeeId: number): void {
    this.attendanceService.getActiveAttendance(employeeId).subscribe({
      next: (attendance) => {
        this.activeAttendance.set(attendance);
      },
      error: () => {
        this.activeAttendance.set(null);
      }
    });
  }
  
  /**
   * Check in
   */
  onCheckIn(): void {
    const employeeId = this.selectedEmployeeId();
    if (!employeeId) {
      this.errorMessage.set('Seleccione un empleado');
      return;
    }
    
    this.attendanceService.checkIn(employeeId, this.notes()).subscribe({
      next: () => {
        this.successMessage.set('✅ Entrada registrada correctamente');
        this.notes.set('');
        this.loadActiveAttendance(employeeId);
        setTimeout(() => this.successMessage.set(''), 3000);
      },
      error: (error) => {
        this.errorMessage.set(error.message);
        setTimeout(() => this.errorMessage.set(''), 5000);
      }
    });
  }
  
  /**
   * Check out
   */
  onCheckOut(): void {
    const employeeId = this.selectedEmployeeId();
    if (!employeeId) {
      this.errorMessage.set('Seleccione un empleado');
      return;
    }
    
    this.attendanceService.checkOut(employeeId, this.notes()).subscribe({
      next: () => {
        this.successMessage.set('✅ Salida registrada correctamente');
        this.notes.set('');
        this.activeAttendance.set(null);
        setTimeout(() => this.successMessage.set(''), 3000);
      },
      error: (error) => {
        this.errorMessage.set(error.message);
        setTimeout(() => this.errorMessage.set(''), 5000);
      }
    });
  }
  
  /**
   * Get status label
   */
  getStatusLabel(status: string): string {
    const labels: any = {
      'PRESENT': 'Presente',
      'LATE': 'Tarde',
      'ABSENT': 'Ausente',
      'JUSTIFIED': 'Justificado',
      'IN_PROGRESS': 'En curso'
    };
    return labels[status] || status;
  }
  
  /**
   * Track by function
   */
  trackById(index: number, item: any): number {
    return item.id;
  }
}
