/**
 * Skill Model
 */
export interface Skill {
  id: number;
  employeeId: number;
  employeeName?: string;
  skillName: string;
  type: SkillType;
  level: SkillLevel;
  acquiredDate?: string;
  lastEvaluationDate?: string;
  certifications?: string;
  trainingRecommendations?: string;
}

export enum SkillType {
  TECHNICAL = 'TECHNICAL',
  SOFT = 'SOFT',
  LANGUAGE = 'LANGUAGE',
  CERTIFICATION = 'CERTIFICATION'
}

export enum SkillLevel {
  BEGINNER = 'BEGINNER',
  INTERMEDIATE = 'INTERMEDIATE',
  ADVANCED = 'ADVANCED',
  EXPERT = 'EXPERT'
}

export interface CreateSkillDto {
  employeeId: number;
  skillName: string;
  type: SkillType;
  level: SkillLevel;
  acquiredDate?: string;
  certifications?: string;
  trainingRecommendations?: string;
}

