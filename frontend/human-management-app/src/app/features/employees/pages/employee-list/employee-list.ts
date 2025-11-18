import { Component, inject, signal, computed, ChangeDetectionStrategy } from '@angular/core';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { EmployeeService } from '../../../../core/services/employee.service';
import { Employee } from '../../../../core/models/employee.model';

@Component({
  selector: 'app-employee-list',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './employee-list.html',
  styleUrl: './employee-list.scss',
  changeDetection: ChangeDetectionStrategy.OnPush
})
export class EmployeeList {
  private employeeService = inject(EmployeeService);
  private router = inject(Router);
  
  // Signals
  employees = this.employeeService.employees;
  loading = this.employeeService.loading;
  errorMessage = signal<string>('');
  searchTerm = signal<string>('');
  
  // Computed - filtered employees
  filteredEmployees = computed(() => {
    const search = this.searchTerm().toLowerCase();
    if (!search) {
      return this.employees();
    }
    return this.employees().filter(emp => 
      emp.name.toLowerCase().includes(search) ||
      emp.lastName.toLowerCase().includes(search) ||
      emp.email.toLowerCase().includes(search) ||
      emp.department.toLowerCase().includes(search)
    );
  });
  
  // Computed - employee count
  employeeCount = computed(() => this.employees().length);
  
  /**
   * Navigate to add employee
   */
  onAdd(): void {
    this.router.navigate(['/employees/new']);
  }
  
  /**
   * Navigate to edit employee
   */
  onEdit(employee: Employee): void {
    this.router.navigate(['/employees', employee.id, 'edit']);
  }
  
  /**
   * Navigate to view employee details
   */
  onView(employee: Employee): void {
    this.router.navigate(['/employees', employee.id]);
  }
  
  /**
   * Delete employee
   */
  onDelete(employee: Employee): void {
    if (confirm(`¿Está seguro de eliminar a ${employee.name} ${employee.lastName}?`)) {
      this.employeeService.delete(employee.id).subscribe({
        next: () => {
          console.log('Empleado eliminado correctamente');
        },
        error: (error) => {
          this.errorMessage.set(error.message);
        }
      });
    }
  }
  
  /**
   * Reload employees
   */
  onReload(): void {
    this.employeeService.getAll().subscribe({
      error: (error) => {
        this.errorMessage.set(error.message);
      }
    });
  }
  
  /**
   * Track by function for performance
   */
  trackByEmployeeId(index: number, employee: Employee): number {
    return employee.id;
  }
}
