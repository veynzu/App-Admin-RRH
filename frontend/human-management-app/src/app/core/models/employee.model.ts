/**
 * Employee Model
 * Represents an employee in the system
 */
export interface Employee {
  id: number;
  name: string;
  lastName: string;
  email: string;
  position: string;
  department: string;
  hireDate: string;  // ISO date string
  salary: number;
  phone?: string;
  status: EmployeeStatus;
}

/**
 * Employee Status Enum
 */
export enum EmployeeStatus {
  ACTIVE = 'ACTIVE',
  INACTIVE = 'INACTIVE',
  ON_LEAVE = 'ON_LEAVE',
  SUSPENDED = 'SUSPENDED'
}

/**
 * Create Employee DTO
 */
export interface CreateEmployeeDto {
  name: string;
  lastName: string;
  email: string;
  position: string;
  department: string;
  hireDate: string;
  salary: number;
  phone?: string;
}

/**
 * Update Employee DTO
 */
export interface UpdateEmployeeDto extends Partial<CreateEmployeeDto> {
  status?: EmployeeStatus;
}

