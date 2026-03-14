package com.lerong.projectservice.controller;

import com.lerong.projectservice.dto.ProjectCreateRequest;
import com.lerong.projectservice.dto.ProjectResponse;
import com.lerong.projectservice.dto.ProjectUpdateRequest;
import com.lerong.projectservice.entity.Project;
import com.lerong.projectservice.service.ProjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Project Controller
 * Full CRUD project management APIs
 *
 * @author Claude Code
 * @version 1.0
 */
@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
@Slf4j
public class ProjectController {

    private final ProjectService projectService;

    /**
     * Health check endpoint
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("service", "project-service");
        response.put("timestamp", System.currentTimeMillis());
        return ResponseEntity.ok(response);
    }

    /**
     * Create a new project
     */
    @PostMapping
    public ResponseEntity<ProjectResponse> createProject(@Valid @RequestBody ProjectCreateRequest request) {
        log.info("Creating project: {}", request.getName());

        Project project = convertToEntity(request);
        Project createdProject = projectService.createProject(project);

        return new ResponseEntity<>(convertToResponse(createdProject), HttpStatus.CREATED);
    }

    /**
     * Get project by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponse> getProjectById(@PathVariable Long id) {
        log.info("Fetching project by ID: {}", id);

        Project project = projectService.getProjectById(id)
                .orElseThrow(() -> new com.lerong.projectservice.exception.ResourceNotFoundException("Project", id));

        return ResponseEntity.ok(convertToResponse(project));
    }

    /**
     * Get project by name
     */
    @GetMapping("/name/{name}")
    public ResponseEntity<ProjectResponse> getProjectByName(@PathVariable String name) {
        log.info("Fetching project by name: {}", name);

        Project project = projectService.getProjectByName(name)
                .orElseThrow(() -> new com.lerong.projectservice.exception.ResourceNotFoundException("Project", "name", name));

        return ResponseEntity.ok(convertToResponse(project));
    }

    /**
     * Get project by code
     */
    @GetMapping("/code/{code}")
    public ResponseEntity<ProjectResponse> getProjectByCode(@PathVariable String code) {
        log.info("Fetching project by code: {}", code);

        Project project = projectService.getProjectByCode(code)
                .orElseThrow(() -> new com.lerong.projectservice.exception.ResourceNotFoundException("Project", "code", code));

        return ResponseEntity.ok(convertToResponse(project));
    }

    /**
     * Get all projects with pagination
     */
    @GetMapping
    public ResponseEntity<Page<ProjectResponse>> getAllProjects(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {

        log.info("Fetching all projects with pagination - page: {}, size: {}", page, size);

        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Project> projects = projectService.getAllProjects(pageable);
        Page<ProjectResponse> responses = projects.map(this::convertToResponse);

        return ResponseEntity.ok(responses);
    }

    /**
     * Get all projects without pagination
     */
    @GetMapping("/all")
    public ResponseEntity<List<ProjectResponse>> getAllProjectsList() {
        log.info("Fetching all projects");

        List<Project> projects = projectService.getAllProjects();
        List<ProjectResponse> responses = projects.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    /**
     * Get projects by customer ID
     */
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<ProjectResponse>> getProjectsByCustomerId(@PathVariable Long customerId) {
        log.info("Fetching projects by customer ID: {}", customerId);

        List<Project> projects = projectService.getProjectsByCustomerId(customerId);
        List<ProjectResponse> responses = projects.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    /**
     * Get projects by manager ID
     */
    @GetMapping("/manager/{managerId}")
    public ResponseEntity<List<ProjectResponse>> getProjectsByManagerId(@PathVariable Long managerId) {
        log.info("Fetching projects by manager ID: {}", managerId);

        List<Project> projects = projectService.getProjectsByManagerId(managerId);
        List<ProjectResponse> responses = projects.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    /**
     * Get projects by type
     */
    @GetMapping("/type/{type}")
    public ResponseEntity<List<ProjectResponse>> getProjectsByType(@PathVariable Project.ProjectStatus type) {
        log.info("Fetching projects by type: {}", type);

        List<Project> projects = projectService.getProjectsByType(type);
        List<ProjectResponse> responses = projects.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    /**
     * Get projects by priority
     */
    @GetMapping("/priority/{priority}")
    public ResponseEntity<List<ProjectResponse>> getProjectsByPriority(@PathVariable Project.ProjectPriority priority) {
        log.info("Fetching projects by priority: {}", priority);

        List<Project> projects = projectService.getProjectsByPriority(priority);
        List<ProjectResponse> responses = projects.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    /**
     * Get active projects
     */
    @GetMapping("/active")
    public ResponseEntity<List<ProjectResponse>> getActiveProjects() {
        log.info("Fetching active projects");

        List<Project> projects = projectService.getActiveProjects();
        List<ProjectResponse> responses = projects.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    /**
     * Get inactive projects
     */
    @GetMapping("/inactive")
    public ResponseEntity<List<ProjectResponse>> getInactiveProjects() {
        log.info("Fetching inactive projects");

        List<Project> projects = projectService.getInactiveProjects();
        List<ProjectResponse> responses = projects.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    /**
     * Search projects by keyword
     */
    @GetMapping("/search")
    public ResponseEntity<List<ProjectResponse>> searchProjects(@RequestParam String keyword) {
        log.info("Searching projects with keyword: {}", keyword);

        List<Project> projects = projectService.searchProjects(keyword);
        List<ProjectResponse> responses = projects.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    /**
     * Get projects by progress range
     */
    @GetMapping("/progress")
    public ResponseEntity<List<ProjectResponse>> getProjectsByProgressRange(
            @RequestParam Integer min,
            @RequestParam Integer max) {
        log.info("Fetching projects with progress between {} and {}", min, max);

        List<Project> projects = projectService.getProjectsByProgressRange(min, max);
        List<ProjectResponse> responses = projects.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    /**
     * Get projects starting after date
     */
    @GetMapping("/starting-after/{date}")
    public ResponseEntity<List<ProjectResponse>> getProjectsStartingAfter(@PathVariable LocalDate date) {
        log.info("Fetching projects starting after: {}", date);

        List<Project> projects = projectService.getProjectsStartingAfter(date);
        List<ProjectResponse> responses = projects.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    /**
     * Get projects ending before date
     */
    @GetMapping("/ending-before/{date}")
    public ResponseEntity<List<ProjectResponse>> getProjectsEndingBefore(@PathVariable LocalDate date) {
        log.info("Fetching projects ending before: {}", date);

        List<Project> projects = projectService.getProjectsEndingBefore(date);
        List<ProjectResponse> responses = projects.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    /**
     * Get projects with budget greater than
     */
    @GetMapping("/budget/greater/{amount}")
    public ResponseEntity<List<ProjectResponse>> getProjectsWithBudgetGreaterThan(@PathVariable BigDecimal amount) {
        log.info("Fetching projects with budget greater than: {}", amount);

        List<Project> projects = projectService.getProjectsWithBudgetGreaterThan(amount);
        List<ProjectResponse> responses = projects.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    /**
     * Get projects with budget less than
     */
    @GetMapping("/budget/less/{amount}")
    public ResponseEntity<List<ProjectResponse>> getProjectsWithBudgetLessThan(@PathVariable BigDecimal amount) {
        log.info("Fetching projects with budget less than: {}", amount);

        List<Project> projects = projectService.getProjectsWithBudgetLessThan(amount);
        List<ProjectResponse> responses = projects.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    /**
     * Update project
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProjectResponse> updateProject(
            @PathVariable Long id,
            @Valid @RequestBody ProjectUpdateRequest request) {

        log.info("Updating project with ID: {}", id);

        Project projectDetails = convertToEntity(request);
        Project updatedProject = projectService.updateProject(id, projectDetails);

        return ResponseEntity.ok(convertToResponse(updatedProject));
    }

    /**
     * Update project progress
     */
    @PatchMapping("/{id}/progress")
    public ResponseEntity<Map<String, String>> updateProgress(
            @PathVariable Long id,
            @RequestParam Integer progress) {

        log.info("Updating progress for project ID: {} to {}", id, progress);

        projectService.updateProgress(id, progress);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Progress updated successfully");
        response.put("projectId", id.toString());
        response.put("progress", progress.toString());

        return ResponseEntity.ok(response);
    }

    /**
     * Update project status
     */
    @PatchMapping("/{id}/status")
    public ResponseEntity<Map<String, String>> updateStatus(
            @PathVariable Long id,
            @RequestParam Project.ProjectStatus status) {

        log.info("Updating status for project ID: {} to {}", id, status);

        projectService.updateStatus(id, status);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Status updated successfully");
        response.put("projectId", id.toString());
        response.put("status", status.toString());

        return ResponseEntity.ok(response);
    }

    /**
     * Enable/disable project
     */
    @PatchMapping("/{id}/enabled")
    public ResponseEntity<ProjectResponse> toggleProjectStatus(
            @PathVariable Long id,
            @RequestParam Boolean enabled) {

        log.info("{} project with ID: {}", enabled ? "Enabling" : "Disabling", id);

        projectService.toggleProjectStatus(id, enabled);

        Project project = projectService.getProjectById(id)
                .orElseThrow(() -> new com.lerong.projectservice.exception.ResourceNotFoundException("Project", id));

        return ResponseEntity.ok(convertToResponse(project));
    }

    /**
     * Delete project
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteProject(@PathVariable Long id) {
        log.info("Deleting project with ID: {}", id);

        projectService.deleteProject(id);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Project deleted successfully");
        response.put("deletedProjectId", id.toString());

        return ResponseEntity.ok(response);
    }

    /**
     * Get statistics
     */
    @GetMapping("/stats/summary")
    public ResponseEntity<Map<String, Object>> getStatistics() {
        log.info("Fetching project statistics");

        Map<String, Object> stats = new HashMap<>();
        stats.put("totalProjects", projectService.getAllProjects().size());
        stats.put("activeProjects", projectService.getActiveProjects().size());
        stats.put("inactiveProjects", projectService.getInactiveProjects().size());
        stats.put("planningProjects", projectService.countByType(Project.ProjectStatus.PLANNING));
        stats.put("inProgressProjects", projectService.countByType(Project.ProjectStatus.IN_PROGRESS));
        stats.put("completedProjects", projectService.countByType(Project.ProjectStatus.COMPLETED));
        stats.put("cancelledProjects", projectService.countByType(Project.ProjectStatus.CANCELLED));
        stats.put("lowPriorityProjects", projectService.countByPriority(Project.ProjectPriority.LOW));
        stats.put("mediumPriorityProjects", projectService.countByPriority(Project.ProjectPriority.MEDIUM));
        stats.put("highPriorityProjects", projectService.countByPriority(Project.ProjectPriority.HIGH));
        stats.put("urgentPriorityProjects", projectService.countByPriority(Project.ProjectPriority.URGENT));

        return ResponseEntity.ok(stats);
    }

    // Helper methods to convert between Entity and DTO

    private ProjectResponse convertToResponse(Project project) {
        return new ProjectResponse(
                project.getId(),
                project.getName(),
                project.getCode(),
                project.getCustomerId(),
                project.getDescription(),
                project.getType(),
                project.getPriority(),
                project.getStartDate(),
                project.getEndDate(),
                project.getBudget(),
                project.getStatus(),
                project.getManagerId(),
                project.getProgress(),
                project.getNotes(),
                project.getCreatedBy(),
                project.getUpdatedBy(),
                project.getCreatedAt(),
                project.getUpdatedAt()
        );
    }

    private Project convertToEntity(ProjectCreateRequest request) {
        Project project = new Project();
        project.setName(request.getName());
        project.setCode(request.getCode());
        project.setCustomerId(request.getCustomerId());
        project.setDescription(request.getDescription());
        project.setType(request.getType());
        project.setPriority(request.getPriority());
        project.setStartDate(request.getStartDate());
        project.setEndDate(request.getEndDate());
        project.setBudget(request.getBudget());
        project.setManagerId(request.getManagerId());
        project.setProgress(request.getProgress());
        project.setNotes(request.getNotes());
        project.setCreatedBy(request.getCreatedBy());
        return project;
    }

    private Project convertToEntity(ProjectUpdateRequest request) {
        Project project = new Project();
        project.setName(request.getName());
        project.setCode(request.getCode());
        project.setCustomerId(request.getCustomerId());
        project.setDescription(request.getDescription());
        project.setType(request.getType());
        project.setPriority(request.getPriority());
        project.setStartDate(request.getStartDate());
        project.setEndDate(request.getEndDate());
        project.setBudget(request.getBudget());
        project.setStatus(request.getStatus());
        project.setManagerId(request.getManagerId());
        project.setProgress(request.getProgress());
        project.setNotes(request.getNotes());
        project.setUpdatedBy(request.getUpdatedBy());
        return project;
    }
}
