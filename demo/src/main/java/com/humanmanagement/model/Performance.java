package com.humanmanagement.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Performance {
    
    private Long id;
    private Long employeeId;
    private LocalDate evaluationDate;
    private String period;
    
    private BigDecimal productivity;
    private BigDecimal quality;
    private BigDecimal punctuality;
    private BigDecimal teamwork;
    
    private String strengths;
    private String improvementAreas;
    private String comments;
    private String evaluatorName;
    
    private BigDecimal overallScore;
    private PerformanceLevel level;
    
    public void calculateOverallScore() {
        if (productivity != null && quality != null && punctuality != null && teamwork != null) {
            this.overallScore = productivity
                .add(quality)
                .add(punctuality)
                .add(teamwork)
                .divide(new BigDecimal("4"), 2, BigDecimal.ROUND_HALF_UP);
            
            if (overallScore.compareTo(new BigDecimal("90")) >= 0) {
                this.level = PerformanceLevel.EXCELLENT;
            } else if (overallScore.compareTo(new BigDecimal("75")) >= 0) {
                this.level = PerformanceLevel.GOOD;
            } else if (overallScore.compareTo(new BigDecimal("60")) >= 0) {
                this.level = PerformanceLevel.SATISFACTORY;
            } else {
                this.level = PerformanceLevel.NEEDS_IMPROVEMENT;
            }
        }
    }
}

