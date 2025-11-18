import { Injectable, inject, signal } from '@angular/core';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError, tap } from 'rxjs/operators';
import { Attendance } from '../models/attendance.model';
import { environment } from '../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class AttendanceService {
  private http = inject(HttpClient);
  private apiUrl = `${environment.apiUrl}/api/v1/attendance`;
  
  attendances = signal<Attendance[]>([]);
  todayAttendances = signal<Attendance[]>([]);
  loading = signal<boolean>(false);
  
  getAll(): Observable<Attendance[]> {
    return this.http.get<Attendance[]>(this.apiUrl).pipe(
      tap(attendances => this.attendances.set(attendances)),
      catchError(this.handleError)
    );
  }
  
  getTodayAttendances(): Observable<Attendance[]> {
    return this.http.get<Attendance[]>(`${this.apiUrl}/today`).pipe(
      tap(attendances => this.todayAttendances.set(attendances)),
      catchError(this.handleError)
    );
  }
  
  getByEmployee(employeeId: number): Observable<Attendance[]> {
    return this.http.get<Attendance[]>(`${this.apiUrl}/employee/${employeeId}`).pipe(
      catchError(this.handleError)
    );
  }
  
  getActiveAttendance(employeeId: number): Observable<Attendance> {
    return this.http.get<Attendance>(`${this.apiUrl}/active/${employeeId}`).pipe(
      catchError(this.handleError)
    );
  }
  
  checkIn(employeeId: number, notes?: string): Observable<Attendance> {
    const url = notes 
      ? `${this.apiUrl}/check-in/${employeeId}?notes=${encodeURIComponent(notes)}`
      : `${this.apiUrl}/check-in/${employeeId}`;
    return this.http.post<Attendance>(url, {}).pipe(
      tap(() => this.getTodayAttendances().subscribe()),
      catchError(this.handleError)
    );
  }
  
  checkOut(employeeId: number, notes?: string): Observable<Attendance> {
    const url = notes 
      ? `${this.apiUrl}/check-out/${employeeId}?notes=${encodeURIComponent(notes)}`
      : `${this.apiUrl}/check-out/${employeeId}`;
    return this.http.post<Attendance>(url, {}).pipe(
      tap(() => this.getTodayAttendances().subscribe()),
      catchError(this.handleError)
    );
  }
  
  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`).pipe(
      tap(() => this.getTodayAttendances().subscribe()),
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

