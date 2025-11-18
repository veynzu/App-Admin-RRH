/**
 * Daily Report Model
 */
export interface DailyReport {
  id?: number;
  employeeId: number;
  employeeName?: string;
  subject: string;
  description: string;
  reportDate?: string;
  submittedAt?: string;
}

export interface CreateDailyReportDto {
  employeeId: number;
  subject: string;
  description: string;
}

