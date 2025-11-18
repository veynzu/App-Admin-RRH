import { Injectable, inject, signal } from '@angular/core';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError, tap } from 'rxjs/operators';
import { Router } from '@angular/router';
import { LoginRequest, LoginResponse, User } from '../models/auth.model';
import { environment } from '../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private http = inject(HttpClient);
  private router = inject(Router);
  private apiUrl = `${environment.apiUrl}/api/v1/auth`;
  
  currentUser = signal<User | null>(null);
  isAuthenticated = signal<boolean>(false);
  
  constructor() {
    this.loadUserFromStorage();
  }
  
  login(credentials: LoginRequest): Observable<LoginResponse> {
    return this.http.post<LoginResponse>(`${this.apiUrl}/login`, credentials).pipe(
      tap(response => {
        this.setCurrentUser(response);
        this.isAuthenticated.set(true);
      }),
      catchError(this.handleError)
    );
  }
  
  logout(): void {
    const userId = this.currentUser()?.userId;
    if (userId) {
      this.http.post<void>(`${this.apiUrl}/logout/${userId}`, {}).subscribe();
    }
    
    this.currentUser.set(null);
    this.isAuthenticated.set(false);
    localStorage.removeItem('currentUser');
    this.router.navigate(['/login']);
  }
  
  private setCurrentUser(response: LoginResponse): void {
    const user: User = {
      userId: response.userId,
      username: response.username,
      email: response.email,
      role: response.role,
      employeeId: response.employeeId
    };
    
    this.currentUser.set(user);
    localStorage.setItem('currentUser', JSON.stringify(user));
  }
  
  private loadUserFromStorage(): void {
  }
  
  hasRole(role: string): boolean {
    return this.currentUser()?.role === role;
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

