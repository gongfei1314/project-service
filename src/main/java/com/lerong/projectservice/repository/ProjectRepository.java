package com.lerong.projectservice.repository;

import com.lerong.projectservice.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Project Repository
 * Data access layer for Project entity
 *
 * @author Claude Code
 * @version 1.0
 */
@Repository
public interface ProjectRepository extends JpaRepository<Project, Long>, JpaSpecificationExecutor<Project> {

    /**
     * Find project by name
     */
    Optional<Project> findByName(String name);

    /**
     * Find project by code
     */
    Optional<Project> findByCode(String code);

    /**
     * Check if name exists
     */
    boolean existsByName(String name);

    /**
     * Check if code exists
     */
    boolean existsByCode(String code);

    /**
     * Find projects by customer ID
     */
    List<Project> findByCustomerId(Long customerId);

    /**
     * Find projects by manager ID
     */
    List<Project> findByManagerId(Long managerId);

    /**
     * Find projects by type
     */
    List<Project> findByType(Project.ProjectStatus type);

    /**
     * Find projects by priority
     */
    List<Project> findByPriority(Project.ProjectPriority priority);

    /**
     * Find active projects
     */
    List<Project> findByStatusTrue();

    /**
     * Find inactive projects
     */
    List<Project> findByStatusFalse();

    /**
     * Search projects by name or code containing the keyword
     */
    @Query("SELECT p FROM Project p WHERE p.name LIKE %:keyword% OR p.code LIKE %:keyword% OR p.description LIKE %:keyword%")
    List<Project> searchProjects(@Param("keyword") String keyword);

    /**
     * Find projects by progress range
     */
    @Query("SELECT p FROM Project p WHERE p.progress >= :min AND p.progress <= :max")
    List<Project> findByProgressRange(@Param("min") Integer min, @Param("max") Integer max);

    /**
     * Count projects by customer ID
     */
    long countByCustomerId(Long customerId);

    /**
     * Count projects by manager ID
     */
    long countByManagerId(Long managerId);

    /**
     * Count projects by type
     */
    long countByType(Project.ProjectStatus type);

    /**
     * Count projects by priority
     */
    long countByPriority(Project.ProjectPriority priority);

    /**
     * Count active projects
     */
    long countByStatusTrue();

    /**
     * Find projects starting after a date
     */
    List<Project> findByStartDateAfter(LocalDate date);

    /**
     * Find projects ending before a date
     */
    List<Project> findByEndDateBefore(LocalDate date);

    /**
     * Find projects with budget greater than
     */
    List<Project> findByBudgetGreaterThan(BigDecimal amount);

    /**
     * Find projects with budget less than
     */
    List<Project> findByBudgetLessThan(BigDecimal amount);
}
