package com.humanmanagement.util;

import com.humanmanagement.dto.DailyReportDTO;
import com.humanmanagement.model.DailyReport;
import org.springframework.stereotype.Component;

/**
 * Mapper for DailyReport Entity and DTO
 */
@Component
public class DailyReportMapper {
    
    public DailyReportDTO toDTO(DailyReport entity) {
        if (entity == null) return null;
        
        return DailyReportDTO.builder()
                .id(entity.getId())
                .employeeId(entity.getEmployeeId())
                .employeeName(entity.getEmployeeName())
                .subject(entity.getSubject())
                .description(entity.getDescription())
                .reportDate(entity.getReportDate())
                .submittedAt(entity.getSubmittedAt())
                .build();
    }
    
    public DailyReport toEntity(DailyReportDTO dto) {
        if (dto == null) return null;
        
        return DailyReport.builder()
                .id(dto.getId())
                .employeeId(dto.getEmployeeId())
                .employeeName(dto.getEmployeeName())
                .subject(dto.getSubject())
                .description(dto.getDescription())
                .reportDate(dto.getReportDate())
                .submittedAt(dto.getSubmittedAt())
                .build();
    }
}

