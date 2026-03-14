package com.lerong.projectservice.dto;

import com.lerong.projectservice.entity.Project;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Project Response DTO
 * Used to send project data to clients
 *
 * @author Claude Code
 * @version 1.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjectResponse {
    private Long id;
    private String name;
    private String code;
    private Long customerId;
    private String description;
    private Project.ProjectStatus type;
    private Project.ProjectPriority priority;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal budget;
    private Boolean status;
    private Long managerId;
    private Integer progress;
    private String notes;
    private Long createdBy;
    private Long updatedBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
