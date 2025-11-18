import { Component, inject, signal, OnInit, ChangeDetectionStrategy } from '@angular/core';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { Router, ActivatedRoute } from '@angular/router';
import { EmployeeService } from '../../../../core/services/employee.service';
import { EmployeeStatus } from '../../../../core/models/employee.model';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-employee-form',
  standalone: true,
  imports: [ReactiveFormsModule, CommonModule],
  templateUrl: './employee-form.html',
  styleUrl: './employee-form.scss',
  changeDetection: ChangeDetectionStrategy.OnPush
})
export class EmployeeForm implements OnInit {
  private fb = inject(FormBuilder);
  private employeeService = inject(EmployeeService);
  private router = inject(Router);
  private route = inject(ActivatedRoute);
  
  // Signals
  employeeForm!: FormGroup;
  submitted = signal(false);
  loading = signal(false);
  errorMessage = signal('');
  isEditMode = signal(false);
  employeeId = signal<number | null>(null);
  
  // Status options
  statusOptions = Object.values(EmployeeStatus);
  
  ngOnInit(): void {
    this.initializeForm();
    this.checkEditMode();
  }
  
  /**
   * Initialize reactive form
   */
  private initializeForm(): void {
    this.employeeForm = this.fb.group({
      name: ['', [Validators.required, Validators.minLength(2), Validators.maxLength(100)]],
      lastName: ['', [Validators.required, Validators.minLength(2), Validators.maxLength(100)]],
      email: ['', [Validators.required, Validators.email]],
      position: ['', [Validators.required]],
      department: ['', [Validators.required]],
      hireDate: ['', [Validators.required]],
      salary: [0, [Validators.required, Validators.min(0)]],
      phone: ['', [Validators.pattern(/^\+?[0-9]{7,15}$/)]],
      status: [EmployeeStatus.ACTIVE]
    });
  }
  
  /**
   * Check if it's edit mode and load employee data
   */
  private checkEditMode(): void {
    const id = this.route.snapshot.paramMap.get('id');
    if (id) {
      this.isEditMode.set(true);
      this.employeeId.set(Number(id));
      this.loadEmployee(Number(id));
    }
  }
  
  /**
   * Load employee data for editing
   */
  private loadEmployee(id: number): void {
    this.loading.set(true);
    this.employeeService.getById(id).subscribe({
      next: (employee) => {
        this.employeeForm.patchValue(employee);
        this.loading.set(false);
      },
      error: (error) => {
        this.errorMessage.set(error.message);
        this.loading.set(false);
      }
    });
  }
  
  /**
   * Submit form
   */
  onSubmit(): void {
    this.submitted.set(true);
    
    if (this.employeeForm.invalid) {
      this.employeeForm.markAllAsTouched();
      return;
    }
    
    this.loading.set(true);
    const formValue = this.employeeForm.value;
    
    if (this.isEditMode()) {
      this.updateEmployee(formValue);
    } else {
      this.createEmployee(formValue);
    }
  }
  
  /**
   * Create new employee
   */
  private createEmployee(employee: any): void {
    this.employeeService.create(employee).subscribe({
      next: () => {
        alert('✅ Empleado creado exitosamente');
        this.router.navigate(['/employees']);
      },
      error: (error) => {
        this.errorMessage.set(error.message);
        this.loading.set(false);
      }
    });
  }
  
  /**
   * Update existing employee
   */
  private updateEmployee(employee: any): void {
    const id = this.employeeId();
    if (id === null) return;
    
    this.employeeService.update(id, employee).subscribe({
      next: () => {
        alert('✅ Empleado actualizado exitosamente');
        this.router.navigate(['/employees']);
      },
      error: (error) => {
        this.errorMessage.set(error.message);
        this.loading.set(false);
      }
    });
  }
  
  /**
   * Cancel and go back
   */
  onCancel(): void {
    this.router.navigate(['/employees']);
  }
  
  /**
   * Check if field has error
   */
  hasError(field: string, error: string): boolean {
    const control = this.employeeForm.get(field);
    return !!(control && control.hasError(error) && 
             (control.dirty || control.touched || this.submitted()));
  }
  
  /**
   * Get error message for field
   */
  getErrorMessage(field: string): string {
    const control = this.employeeForm.get(field);
    if (!control) return '';
    
    if (control.hasError('required')) {
      return 'Este campo es obligatorio';
    }
    if (control.hasError('email')) {
      return 'Email debe tener formato válido';
    }
    if (control.hasError('minlength')) {
      const minLength = control.errors?.['minlength'].requiredLength;
      return `Mínimo ${minLength} caracteres`;
    }
    if (control.hasError('min')) {
      return 'El valor debe ser mayor a 0';
    }
    if (control.hasError('pattern')) {
      return 'Formato inválido';
    }
    return '';
  }
}
