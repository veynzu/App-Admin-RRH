import { Injectable, inject, signal } from '@angular/core';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError, tap } from 'rxjs/operators';
import { Employee, CreateEmployeeDto, UpdateEmployeeDto } from '../models/employee.model';
import { environment } from '../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class EmployeeService {
  private http = inject(HttpClient);
  private apiUrl = `${environment.apiUrl}/api/v1/employees`;
  
  employees = signal<Employee[]>([]);
  loading = signal<boolean>(false);
  
  constructor() {
    this.loadEmployees();
  }
  
  private loadEmployees(): void {
    this.loading.set(true);
    this.getAll().subscribe({
      next: (employees) => {
        this.employees.set(employees);
        this.loading.set(false);
      },
      error: () => {
        this.loading.set(false);
      }
    });
  }
  
  getAll(): Observable<Employee[]> {
    return this.http.get<Employee[]>(this.apiUrl).pipe(
      tap(employees => this.employees.set(employees)),
      catchError(this.handleError)
    );
  }
  
  getById(id: number): Observable<Employee> {
    return this.http.get<Employee>(`${this.apiUrl}/${id}`).pipe(
      catchError(this.handleError)
    );
  }
  
  create(employee: CreateEmployeeDto): Observable<Employee> {
    return this.http.post<Employee>(this.apiUrl, employee).pipe(
      tap(newEmployee => {
        this.employees.update(current => [...current, newEmployee]);
      }),
      catchError(this.handleError)
    );
  }
  
  update(id: number, employee: UpdateEmployeeDto): Observable<Employee> {
    return this.http.put<Employee>(`${this.apiUrl}/${id}`, employee).pipe(
      tap(updated => {
        this.employees.update(current => {
          const index = current.findIndex(e => e.id === id);
          if (index !== -1) {
            const newArray = [...current];
            newArray[index] = updated;
            return newArray;
          }
          return current;
        });
      }),
      catchError(this.handleError)
    );
  }
  
  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`).pipe(
      tap(() => {
        this.employees.update(current => current.filter(e => e.id !== id));
      }),
      catchError(this.handleError)
    );
  }
  
  getByDepartment(department: string): Observable<Employee[]> {
    return this.http.get<Employee[]>(`${this.apiUrl}/department/${department}`).pipe(
      catchError(this.handleError)
    );
  }
  
  getByStatus(status: string): Observable<Employee[]> {
    return this.http.get<Employee[]>(`${this.apiUrl}/status/${status}`).pipe(
      catchError(this.handleError)
    );
  }
  
  private handleError(error: HttpErrorResponse): Observable<never> {
    let errorMessage = 'Ha ocurrido un error desconocido';
    
    if (error.error instanceof ErrorEvent) {
      errorMessage = `Error: ${error.error.message}`;
    } else {
      errorMessage = error.error?.message || 
        `Error del servidor: ${error.status} - ${error.statusText}`;
    }
    
    return throwError(() => new Error(errorMessage));
  }
}

