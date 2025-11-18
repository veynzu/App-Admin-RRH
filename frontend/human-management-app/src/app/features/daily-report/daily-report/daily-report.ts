import { Component, inject, signal, ChangeDetectionStrategy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { AuthService } from '../../../core/services/auth.service';
import { DailyReportService } from '../../../core/services/daily-report.service';
import { CreateDailyReportDto } from '../../../core/models/daily-report.model';

@Component({
  selector: 'app-daily-report',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './daily-report.html',
  styleUrl: './daily-report.scss',
  changeDetection: ChangeDetectionStrategy.OnPush
})
export class DailyReport {
  private fb = inject(FormBuilder);
  private authService = inject(AuthService);
  private dailyReportService = inject(DailyReportService);
  
  reportForm: FormGroup;
  submitted = signal(false);
  loading = signal(false);
  successMessage = signal('');
  errorMessage = signal('');
  currentUser = this.authService.currentUser;
  todayReports = this.dailyReportService.todayReports;
  
  constructor() {
    this.reportForm = this.fb.group({
      subject: ['', [Validators.required, Validators.minLength(5)]],
      description: ['', [Validators.required, Validators.minLength(10)]]
    });
    
    this.loadTodayReports();
  }
  
  loadTodayReports(): void {
    const user = this.currentUser();
    if (!user?.employeeId) return;
    
    this.dailyReportService.getByEmployeeId(user.employeeId).subscribe();
  }
  
  onSubmit(): void {
    this.submitted.set(true);
    
    if (this.reportForm.invalid) {
      this.reportForm.markAllAsTouched();
      return;
    }
    
    this.loading.set(true);
    this.errorMessage.set('');
    this.successMessage.set('');
    
    const user = this.currentUser();
    const report: CreateDailyReportDto = {
      employeeId: user!.employeeId!,
      subject: this.reportForm.value.subject,
      description: this.reportForm.value.description
    };
    
    this.dailyReportService.create(report).subscribe({
      next: () => {
        this.loading.set(false);
        this.successMessage.set('✅ Reporte enviado exitosamente');
        this.reportForm.reset();
        this.submitted.set(false);
        setTimeout(() => this.successMessage.set(''), 3000);
      },
      error: (error) => {
        this.loading.set(false);
        this.errorMessage.set(error.message);
        setTimeout(() => this.errorMessage.set(''), 5000);
      }
    });
  }
  
  hasError(field: string, error: string): boolean {
    const control = this.reportForm.get(field);
    return !!(control && control.hasError(error) && 
             (control.dirty || control.touched || this.submitted()));
  }
  
  getErrorMessage(field: string): string {
    const control = this.reportForm.get(field);
    if (!control || !control.errors) return '';
    
    if (control.hasError('required')) {
      return 'Este campo es obligatorio';
    }
    if (control.hasError('minlength')) {
      const minLength = control.errors['minlength'].requiredLength;
      return `Mínimo ${minLength} caracteres`;
    }
    return '';
  }
}
