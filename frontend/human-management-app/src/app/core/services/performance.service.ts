import { Injectable, inject, signal } from '@angular/core';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError, tap } from 'rxjs/operators';
import { Performance, CreatePerformanceDto } from '../models/performance.model';
import { environment } from '../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class PerformanceService {
  private http = inject(HttpClient);
  private apiUrl = `${environment.apiUrl}/api/v1/performance`;
  
  performances = signal<Performance[]>([]);
  loading = signal<boolean>(false);
  
  constructor() {
    this.loadPerformances();
  }
  
  private loadPerformances(): void {
    this.loading.set(true);
    this.getAll().subscribe({
      next: (performances) => {
        this.performances.set(performances);
        this.loading.set(false);
      },
      error: () => this.loading.set(false)
    });
  }
  
  getAll(): Observable<Performance[]> {
    return this.http.get<Performance[]>(this.apiUrl).pipe(
      tap(performances => this.performances.set(performances)),
      catchError(this.handleError)
    );
  }
  
  getById(id: number): Observable<Performance> {
    return this.http.get<Performance>(`${this.apiUrl}/${id}`).pipe(
      catchError(this.handleError)
    );
  }
  
  getByEmployee(employeeId: number): Observable<Performance[]> {
    return this.http.get<Performance[]>(`${this.apiUrl}/employee/${employeeId}`).pipe(
      catchError(this.handleError)
    );
  }
  
  getLatestByEmployee(employeeId: number): Observable<Performance> {
    return this.http.get<Performance>(`${this.apiUrl}/employee/${employeeId}/latest`).pipe(
      catchError(this.handleError)
    );
  }
  
  create(performance: CreatePerformanceDto): Observable<Performance> {
    return this.http.post<Performance>(this.apiUrl, performance).pipe(
      tap(() => this.loadPerformances()),
      catchError(this.handleError)
    );
  }
  
  update(id: number, performance: CreatePerformanceDto): Observable<Performance> {
    return this.http.put<Performance>(`${this.apiUrl}/${id}`, performance).pipe(
      tap(() => this.loadPerformances()),
      catchError(this.handleError)
    );
  }
  
  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`).pipe(
      tap(() => this.loadPerformances()),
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

