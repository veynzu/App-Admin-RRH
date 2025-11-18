/**
 * Attendance Model
 */
export interface Attendance {
  id: number;
  employeeId: number;
  employeeName?: string;
  checkIn: string;
  checkOut?: string;
  status: AttendanceStatus;
  notes?: string;
  workedHours?: string;
}

export enum AttendanceStatus {
  PRESENT = 'PRESENT',
  LATE = 'LATE',
  ABSENT = 'ABSENT',
  JUSTIFIED = 'JUSTIFIED',
  IN_PROGRESS = 'IN_PROGRESS'
}

export interface CheckInRequest {
  employeeId: number;
  notes?: string;
}

export interface CheckOutRequest {
  employeeId: number;
  notes?: string;
}

