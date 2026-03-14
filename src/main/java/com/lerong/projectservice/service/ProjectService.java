package com.lerong.projectservice.service;

import com.lerong.projectservice.entity.Project;
import com.lerong.projectservice.exception.ResourceNotFoundException;
import com.lerong.projectservice.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Project Service
 * Business logic for project management
 *
 * @author Claude Code
 * @version 1.0
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class ProjectService {

    private final ProjectRepository projectRepository;

    /**
     * Create a new project
     */
    public Project createProject(Project project) {
        log.info("Creating new project: {}", project.getName());

        // Check if name already exists
        if (projectRepository.existsByName(project.getName())) {
            throw new IllegalArgumentException("Project name already exists: " + project.getName());
        }

        // Check if code already exists
        if (projectRepository.existsByCode(project.getCode())) {
            throw new IllegalArgumentException("Project code already exists: " + project.getCode());
        }

        // Set default values
        if (project.getStatus() == null) {
            project.setStatus(true);
        }
        if (project.getProgress() == null) {
            project.setProgress(0);
        }
        if (project.getType() == null) {
            project.setType(Project.ProjectStatus.PLANNING);
        }
        if (project.getPriority() == null) {
            project.setPriority(Project.ProjectPriority.MEDIUM);
        }

        Project savedProject = projectRepository.save(project);
        log.info("Project created successfully with ID: {}", savedProject.getId());
        return savedProject;
    }

    /**
     * Get project by ID
     */
    @Transactional(readOnly = true)
    public Optional<Project> getProjectById(Long id) {
        log.info("Fetching project by ID: {}", id);
        return projectRepository.findById(id);
    }

    /**
     * Get project by name
     */
    @Transactional(readOnly = true)
    public Optional<Project> getProjectByName(String name) {
        log.info("Fetching project by name: {}", name);
        return projectRepository.findByName(name);
    }

    /**
     * Get project by code
     */
    @Transactional(readOnly = true)
    public Optional<Project> getProjectByCode(String code) {
        log.info("Fetching project by code: {}", code);
        return projectRepository.findByCode(code);
    }

    /**
     * Get all projects with pagination
     */
    @Transactional(readOnly = true)
    public Page<Project> getAllProjects(Pageable pageable) {
        log.info("Fetching all projects with pagination");
        return projectRepository.findAll(pageable);
    }

    /**
     * Get all projects without pagination
     */
    @Transactional(readOnly = true)
    public List<Project> getAllProjects() {
        log.info("Fetching all projects");
        return projectRepository.findAll();
    }

    /**
     * Get projects by customer ID
     */
    @Transactional(readOnly = true)
    public List<Project> getProjectsByCustomerId(Long customerId) {
        log.info("Fetching projects by customer ID: {}", customerId);
        return projectRepository.findByCustomerId(customerId);
    }

    /**
     * Get projects by manager ID
     */
    @Transactional(readOnly = true)
    public List<Project> getProjectsByManagerId(Long managerId) {
        log.info("Fetching projects by manager ID: {}", managerId);
        return projectRepository.findByManagerId(managerId);
    }

    /**
     * Get projects by type
     */
    @Transactional(readOnly = true)
    public List<Project> getProjectsByType(Project.ProjectStatus type) {
        log.info("Fetching projects by type: {}", type);
        return projectRepository.findByType(type);
    }

    /**
     * Get projects by priority
     */
    @Transactional(readOnly = true)
    public List<Project> getProjectsByPriority(Project.ProjectPriority priority) {
        log.info("Fetching projects by priority: {}", priority);
        return projectRepository.findByPriority(priority);
    }

    /**
     * Get active projects
     */
    @Transactional(readOnly = true)
    public List<Project> getActiveProjects() {
        log.info("Fetching active projects");
        return projectRepository.findByStatusTrue();
    }

    /**
     * Get inactive projects
     */
    @Transactional(readOnly = true)
    public List<Project> getInactiveProjects() {
        log.info("Fetching inactive projects");
        return projectRepository.findByStatusFalse();
    }

    /**
     * Search projects by keyword
     */
    @Transactional(readOnly = true)
    public List<Project> searchProjects(String keyword) {
        log.info("Searching projects with keyword: {}", keyword);
        return projectRepository.searchProjects(keyword);
    }

    /**
     * Get projects by progress range
     */
    @Transactional(readOnly = true)
    public List<Project> getProjectsByProgressRange(Integer min, Integer max) {
        log.info("Fetching projects with progress between {} and {}", min, max);
        return projectRepository.findByProgressRange(min, max);
    }

    /**
     * Get projects starting after a date
     */
    @Transactional(readOnly = true)
    public List<Project> getProjectsStartingAfter(LocalDate date) {
        log.info("Fetching projects starting after: {}", date);
        return projectRepository.findByStartDateAfter(date);
    }

    /**
     * Get projects ending before a date
     */
    @Transactional(readOnly = true)
    public List<Project> getProjectsEndingBefore(LocalDate date) {
        log.info("Fetching projects ending before: {}", date);
        return projectRepository.findByEndDateBefore(date);
    }

    /**
     * Get projects with budget greater than
     */
    @Transactional(readOnly = true)
    public List<Project> getProjectsWithBudgetGreaterThan(BigDecimal amount) {
        log.info("Fetching projects with budget greater than: {}", amount);
        return projectRepository.findByBudgetGreaterThan(amount);
    }

    /**
     * Get projects with budget less than
     */
    @Transactional(readOnly = true)
    public List<Project> getProjectsWithBudgetLessThan(BigDecimal amount) {
        log.info("Fetching projects with budget less than: {}", amount);
        return projectRepository.findByBudgetLessThan(amount);
    }

    /**
     * Update project
     */
    public Project updateProject(Long id, Project projectDetails) {
        log.info("Updating project with ID: {}", id);

        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project", id));

        // Update fields if provided
        if (projectDetails.getName() != null && !projectDetails.getName().equals(project.getName())) {
            // Check if new name already exists
            if (projectRepository.existsByName(projectDetails.getName())) {
                throw new IllegalArgumentException("Project name already exists: " + projectDetails.getName());
            }
            project.setName(projectDetails.getName());
        }

        if (projectDetails.getCode() != null && !projectDetails.getCode().equals(project.getCode())) {
            // Check if new code already exists
            if (projectRepository.existsByCode(projectDetails.getCode())) {
                throw new IllegalArgumentException("Project code already exists: " + projectDetails.getCode());
            }
            project.setCode(projectDetails.getCode());
        }

        if (projectDetails.getCustomerId() != null) {
            project.setCustomerId(projectDetails.getCustomerId());
        }

        if (projectDetails.getDescription() != null) {
            project.setDescription(projectDetails.getDescription());
        }

        if (projectDetails.getType() != null) {
            project.setType(projectDetails.getType());
        }

        if (projectDetails.getPriority() != null) {
            project.setPriority(projectDetails.getPriority());
        }

        if (projectDetails.getStartDate() != null) {
            project.setStartDate(projectDetails.getStartDate());
        }

        if (projectDetails.getEndDate() != null) {
            project.setEndDate(projectDetails.getEndDate());
        }

        if (projectDetails.getBudget() != null) {
            project.setBudget(projectDetails.getBudget());
        }

        if (projectDetails.getStatus() != null) {
            project.setStatus(projectDetails.getStatus());
        }

        if (projectDetails.getManagerId() != null) {
            project.setManagerId(projectDetails.getManagerId());
        }

        if (projectDetails.getProgress() != null) {
            project.setProgress(projectDetails.getProgress());
        }

        if (projectDetails.getNotes() != null) {
            project.setNotes(projectDetails.getNotes());
        }

        if (projectDetails.getUpdatedBy() != null) {
            project.setUpdatedBy(projectDetails.getUpdatedBy());
        }

        Project updatedProject = projectRepository.save(project);
        log.info("Project updated successfully: {}", updatedProject.getId());
        return updatedProject;
    }

    /**
     * Update project progress
     */
    public void updateProgress(Long id, Integer progress) {
        log.info("Updating progress for project ID: {} to {}", id, progress);

        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project", id));

        if (progress < 0 || progress > 100) {
            throw new IllegalArgumentException("Progress must be between 0 and 100");
        }

        project.setProgress(progress);
        projectRepository.save(project);

        log.info("Progress updated successfully for project ID: {}", id);
    }

    /**
     * Update project status
     */
    public void updateStatus(Long id, Project.ProjectStatus status) {
        log.info("Updating status for project ID: {} to {}", id, status);

        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project", id));

        project.setType(status);
        projectRepository.save(project);

        log.info("Status updated successfully for project ID: {}", id);
    }

    /**
     * Enable/disable project
     */
    public void toggleProjectStatus(Long id, Boolean status) {
        log.info("{} project with ID: {}", status ? "Enabling" : "Disabling", id);

        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project", id));

        project.setStatus(status);
        projectRepository.save(project);

        log.info("Project {} successfully: {}", id, status ? "enabled" : "disabled");
    }

    /**
     * Delete project
     */
    public void deleteProject(Long id) {
        log.info("Deleting project with ID: {}", id);

        if (!projectRepository.existsById(id)) {
            throw new ResourceNotFoundException("Project", id);
        }

        projectRepository.deleteById(id);
        log.info("Project deleted successfully: {}", id);
    }

    /**
     * Count projects by customer ID
     */
    @Transactional(readOnly = true)
    public long countByCustomerId(Long customerId) {
        return projectRepository.countByCustomerId(customerId);
    }

    /**
     * Count projects by manager ID
     */
    @Transactional(readOnly = true)
    public long countByManagerId(Long managerId) {
        return projectRepository.countByManagerId(managerId);
    }

    /**
     * Count projects by type
     */
    @Transactional(readOnly = true)
    public long countByType(Project.ProjectStatus type) {
        return projectRepository.countByType(type);
    }

    /**
     * Count projects by priority
     */
    @Transactional(readOnly = true)
    public long countByPriority(Project.ProjectPriority priority) {
        return projectRepository.countByPriority(priority);
    }

    /**
     * Count active projects
     */
    @Transactional(readOnly = true)
    public long countActiveProjects() {
        return projectRepository.countByStatusTrue();
    }

    /**
     * Check if name exists
     */
    @Transactional(readOnly = true)
    public boolean existsByName(String name) {
        return projectRepository.existsByName(name);
    }

    /**
     * Check if code exists
     */
    @Transactional(readOnly = true)
    public boolean existsByCode(String code) {
        return projectRepository.existsByCode(code);
    }
}
