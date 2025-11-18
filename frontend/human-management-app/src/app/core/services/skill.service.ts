import { Injectable, inject, signal } from '@angular/core';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError, tap } from 'rxjs/operators';
import { Skill, CreateSkillDto, SkillType } from '../models/skill.model';
import { environment } from '../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class SkillService {
  private http = inject(HttpClient);
  private apiUrl = `${environment.apiUrl}/api/v1/skills`;
  
  skills = signal<Skill[]>([]);
  loading = signal<boolean>(false);
  
  constructor() {
    this.loadSkills();
  }
  
  private loadSkills(): void {
    this.loading.set(true);
    this.getAll().subscribe({
      next: (skills) => {
        this.skills.set(skills);
        this.loading.set(false);
      },
      error: () => this.loading.set(false)
    });
  }
  
  getAll(): Observable<Skill[]> {
    return this.http.get<Skill[]>(this.apiUrl).pipe(
      tap(skills => this.skills.set(skills)),
      catchError(this.handleError)
    );
  }
  
  getById(id: number): Observable<Skill> {
    return this.http.get<Skill>(`${this.apiUrl}/${id}`).pipe(
      catchError(this.handleError)
    );
  }
  
  getByEmployee(employeeId: number): Observable<Skill[]> {
    return this.http.get<Skill[]>(`${this.apiUrl}/employee/${employeeId}`).pipe(
      catchError(this.handleError)
    );
  }
  
  getByType(type: SkillType): Observable<Skill[]> {
    return this.http.get<Skill[]>(`${this.apiUrl}/type/${type}`).pipe(
      catchError(this.handleError)
    );
  }
  
  create(skill: CreateSkillDto): Observable<Skill> {
    return this.http.post<Skill>(this.apiUrl, skill).pipe(
      tap(() => this.loadSkills()),
      catchError(this.handleError)
    );
  }
  
  update(id: number, skill: CreateSkillDto): Observable<Skill> {
    return this.http.put<Skill>(`${this.apiUrl}/${id}`, skill).pipe(
      tap(() => this.loadSkills()),
      catchError(this.handleError)
    );
  }
  
  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`).pipe(
      tap(() => this.loadSkills()),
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

