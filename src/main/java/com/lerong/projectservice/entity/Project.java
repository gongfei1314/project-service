package com.lerong.projectservice.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Project Entity
 * Represents a project in the system
 *
 * @author Claude Code
 * @version 1.0
 */
@Entity
@Table(name = "projects", indexes = {
    @Index(name = "idx_project_name", columnList = "name"),
    @Index(name = "idx_project_code", columnList = "code"),
    @Index(name = "idx_project_customer", columnList = "customer_id"),
    @Index(name = "idx_project_type", columnList = "type"),
    @Index(name = "idx_project_priority", columnList = "priority"),
    @Index(name = "idx_project_status", columnList = "status"),
    @Index(name = "idx_project_manager", columnList = "manager_id")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Project {

    public enum ProjectStatus {
        PLANNING,
        IN_PROGRESS,
        COMPLETED,
        CANCELLED
    }

    public enum ProjectPriority {
        LOW,
        MEDIUM,
        HIGH,
        URGENT
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Project name is required")
    @Size(min = 2, max = 100, message = "Project name must be between 2 and 100 characters")
    @Column(unique = true, nullable = false, length = 100)
    private String name;

    @NotBlank(message = "Project code is required")
    @Size(min = 2, max = 50, message = "Project code must be between 2 and 50 characters")
    @Column(unique = true, nullable = false, length = 50)
    private String code;

    @NotNull(message = "Customer ID is required")
    @Column(name = "customer_id", nullable = false)
    private Long customerId;

    @Size(max = 500, message = "Description must not exceed 500 characters")
    @Column(length = 500)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(length = 20, nullable = false)
    private ProjectStatus type = ProjectStatus.PLANNING;

    @Enumerated(EnumType.STRING)
    @Column(length = 10, nullable = false)
    private ProjectPriority priority = ProjectPriority.MEDIUM;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(precision = 15, scale = 2)
    private BigDecimal budget;

    @Column(nullable = false)
    private Boolean status = true;

    @NotNull(message = "Manager ID is required")
    @Column(name = "manager_id", nullable = false)
    private Long managerId;

    @Min(value = 0, message = "Progress must be at least 0")
    @Max(value = 100, message = "Progress must be at most 100")
    @Column(nullable = false)
    private Integer progress = 0;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Column(name = "created_by")
    private Long createdBy;

    @Column(name = "updated_by")
    private Long updatedBy;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (progress == null) {
            progress = 0;
        }
        if (status == null) {
            status = true;
        }
        if (type == null) {
            type = ProjectStatus.PLANNING;
        }
        if (priority == null) {
            priority = ProjectPriority.MEDIUM;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
