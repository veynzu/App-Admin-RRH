import { Component, signal, inject, computed } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from './core/services/auth.service';

@Component({
  selector: 'app-root',
  templateUrl: './app.html',
  standalone: false,
  styleUrl: './app.scss'
})
export class App {
  private authService = inject(AuthService);
  private router = inject(Router);
  
  protected readonly title = signal('HumanManagement');
  
  isAuthenticated = this.authService.isAuthenticated;
  currentUser = this.authService.currentUser;
  
  isAdminOrHR = computed(() => {
    const user = this.currentUser();
    return user?.role === 'ADMIN' || user?.role === 'HR';
  });
  
  onLogout(): void {
    if (confirm('¿Está seguro de cerrar sesión?')) {
      this.authService.logout();
    }
  }
}
