package com.lerong.projectservice.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import com.lerong.projectservice.entity.Project;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Project Update Request DTO
 * Used for updating project information
 *
 * @author Claude Code
 * @version 1.0
 */
@Data
public class ProjectUpdateRequest {

    @Size(min = 2, max = 100, message = "Project name must be between 2 and 100 characters")
    private String name;

    @Size(min = 2, max = 50, message = "Project code must be between 2 and 50 characters")
    private String code;

    private Long customerId;

    @Size(max = 500, message = "Description must not exceed 500 characters")
    private String description;

    private Project.ProjectStatus type;

    private Project.ProjectPriority priority;

    private LocalDate startDate;

    private LocalDate endDate;

    @DecimalMin(value = "0.00", message = "Budget must be positive")
    private BigDecimal budget;

    private Boolean status;

    private Long managerId;

    @Min(value = 0, message = "Progress must be at least 0")
    @Max(value = 100, message = "Progress must be at most 100")
    private Integer progress;

    private String notes;

    private Long updatedBy;
}
