import { Injectable, inject, signal } from '@angular/core';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError, tap } from 'rxjs/operators';
import { DailyReport, CreateDailyReportDto } from '../models/daily-report.model';
import { environment } from '../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class DailyReportService {
  private http = inject(HttpClient);
  private apiUrl = `${environment.apiUrl}/api/v1/daily-reports`;
  
  todayReports = signal<DailyReport[]>([]);
  allReports = signal<DailyReport[]>([]);
  loading = signal(false);
  
  getAll(): Observable<DailyReport[]> {
    this.loading.set(true);
    return this.http.get<DailyReport[]>(this.apiUrl).pipe(
      tap(reports => {
        this.allReports.set(reports);
        this.loading.set(false);
      }),
      catchError(this.handleError)
    );
  }
  
  getToday(): Observable<DailyReport[]> {
    this.loading.set(true);
    return this.http.get<DailyReport[]>(`${this.apiUrl}/today`).pipe(
      tap(reports => {
        this.todayReports.set(reports);
        this.loading.set(false);
      }),
      catchError(this.handleError)
    );
  }
  
  getByEmployeeId(employeeId: number): Observable<DailyReport[]> {
    this.loading.set(true);
    return this.http.get<DailyReport[]>(`${this.apiUrl}/employee/${employeeId}`).pipe(
      tap(reports => {
        this.todayReports.set(reports);
        this.loading.set(false);
      }),
      catchError(this.handleError)
    );
  }
  
  create(report: CreateDailyReportDto): Observable<DailyReport> {
    return this.http.post<DailyReport>(this.apiUrl, report).pipe(
      tap(newReport => {
        const current = this.todayReports();
        this.todayReports.set([newReport, ...current]);
      }),
      catchError(this.handleError)
    );
  }
  
  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`).pipe(
      tap(() => {
        const current = this.todayReports();
        this.todayReports.set(current.filter(r => r.id !== id));
      }),
      catchError(this.handleError)
    );
  }
  
  private handleError(error: HttpErrorResponse): Observable<never> {
    let errorMessage = 'Ha ocurrido un error desconocido';
    
    if (error.error instanceof ErrorEvent) {
      errorMessage = `Error: ${error.error.message}`;
    } else {
      errorMessage = error.error?.message || `Error del servidor: ${error.status}`;
    }
    
    return throwError(() => new Error(errorMessage));
  }
}

