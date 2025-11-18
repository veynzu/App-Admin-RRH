/**
 * Performance Model
 */
export interface Performance {
  id: number;
  employeeId: number;
  employeeName?: string;
  evaluationDate: string;
  period: string;
  productivity: number;
  quality: number;
  punctuality: number;
  teamwork: number;
  strengths?: string;
  improvementAreas?: string;
  comments?: string;
  evaluatorName?: string;
  overallScore: number;
  level: PerformanceLevel;
}

export enum PerformanceLevel {
  EXCELLENT = 'EXCELLENT',
  GOOD = 'GOOD',
  SATISFACTORY = 'SATISFACTORY',
  NEEDS_IMPROVEMENT = 'NEEDS_IMPROVEMENT'
}

export interface CreatePerformanceDto {
  employeeId: number;
  evaluationDate: string;
  period: string;
  productivity: number;
  quality: number;
  punctuality: number;
  teamwork: number;
  strengths?: string;
  improvementAreas?: string;
  comments?: string;
  evaluatorName?: string;
}

