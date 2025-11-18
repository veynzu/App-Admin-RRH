/**
 * Authentication Models
 */
export interface LoginRequest {
  username: string;
  password: string;
}

export interface LoginResponse {
  userId: number;
  username: string;
  email: string;
  role: UserRole;
  employeeId?: number;
  token: string;
  message: string;
}

export enum UserRole {
  ADMIN = 'ADMIN',
  HR = 'HR',
  MANAGER = 'MANAGER',
  EMPLOYEE = 'EMPLOYEE'
}

export interface User {
  userId: number;
  username: string;
  email: string;
  role: UserRole;
  employeeId?: number;
}

