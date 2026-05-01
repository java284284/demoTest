package com.portfolio.repository;

import com.portfolio.entity.Project;
import com.portfolio.entity.Project.ProjectStatus;
import com.portfolio.entity.Project.ProjectType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 專案資料存取層
 * 
 * @author 陳小明
 * @version 1.0.0
 */
@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {

    /**
     * 根據 slug 查詢專案
     */
    Optional<Project> findBySlug(String slug);

    /**
     * 查詢所有可見的專案，按顯示順序排序
     */
    Page<Project> findByIsVisibleTrue(Pageable pageable);

    /**
     * 查詢所有可見的專案，按顯示順序排序
     */
    List<Project> findByIsVisibleTrueOrderByDisplayOrderAsc();

    /**
     * 根據專案類型查詢
     */
    List<Project> findByProjectType(ProjectType projectType);

    /**
     * 根據專案狀態查詢
     */
    List<Project> findByStatus(ProjectStatus status);

    /**
     * 查詢精選專案
     */
    List<Project> findByIsFeaturedTrueOrderByDisplayOrderAsc();

    /**
     * 根據標題模糊查詢
     */
    Page<Project> findByTitleContainingIgnoreCase(String title, Pageable pageable);

    /**
     * 根據專案類型和狀態查詢
     */
    List<Project> findByProjectTypeAndStatus(ProjectType projectType, ProjectStatus status);

    /**
     * 計算專案數量（可見）
     */
    @Query("SELECT COUNT(p) FROM Project p WHERE p.isVisible = true")
    long countVisibleProjects();

    /**
     * 計算每個類型的專案數量
     */
    @Query("SELECT p.projectType, COUNT(p) FROM Project p WHERE p.isVisible = true GROUP BY p.projectType")
    List<Object[]> countProjectsByType();

    /**
     * 增加專案瀏覽次數
     */
    @Modifying
    @Query("UPDATE Project p SET p.viewCount = p.viewCount + 1 WHERE p.id = :id")
    void incrementViewCount(@Param("id") Long id);

    /**
     * 根據技能 ID 查詢專案
     */
    @Query("SELECT p FROM Project p JOIN p.skills s WHERE s.id = :skillId AND p.isVisible = true")
    List<Project> findBySkillId(@Param("skillId") Long skillId);

    /**
     * 查詢最近更新的專案
     */
    Page<Project> findByIsVisibleTrueOrderByUpdatedAtDesc(Pageable pageable);
}