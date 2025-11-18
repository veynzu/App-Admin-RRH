import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { Login } from './features/auth/pages/login/login';
import { Dashboard } from './features/dashboard/dashboard';
import { EmployeeList } from './features/employees/pages/employee-list/employee-list';
import { EmployeeForm } from './features/employees/pages/employee-form/employee-form';
import { AttendanceList } from './features/attendance/pages/attendance-list/attendance-list';
import { PerformanceList } from './features/performance/pages/performance-list/performance-list';
import { SkillMatrix } from './features/skills/pages/skill-matrix/skill-matrix';
import { Reports } from './features/reports/pages/reports/reports';
import { DailyReport } from './features/daily-report/daily-report/daily-report';
import { AdminView } from './features/daily-report/admin-view/admin-view';

const routes: Routes = [
  { path: '', redirectTo: '/login', pathMatch: 'full' },
  { path: 'login', component: Login },
  { path: 'dashboard', component: Dashboard },
  { path: 'daily-report', component: DailyReport },
  { path: 'admin-reports', component: AdminView },
  { 
    path: 'employees',
    children: [
      { path: '', component: EmployeeList },
      { path: 'new', component: EmployeeForm },
      { path: ':id/edit', component: EmployeeForm }
    ]
  },
  { path: 'attendance', component: AttendanceList },
  { path: 'performance', component: PerformanceList },
  { path: 'skills', component: SkillMatrix },
  { path: 'reports', component: Reports },
  { path: '**', redirectTo: '/login' }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
