package com.portfolio.repository;

import com.portfolio.entity.Experience;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 工作經歷資料存取層
 * 
 * @author 陳小明
 * @version 1.0.0
 */
@Repository
public interface ExperienceRepository extends JpaRepository<Experience, Long> {

    /**
     * 查詢所有可見的工作經歷，按顯示順序排序
     */
    List<Experience> findByIsVisibleTrueOrderByDisplayOrderAsc();

    /**
     * 查詢現職工作
     */
    List<Experience> findByIsCurrentTrue();

    /**
     * 根據公司名稱模糊查詢
     */
    List<Experience> findByCompanyNameContainingIgnoreCase(String companyName);

    /**
     * 根據職位模糊查詢
     */
    List<Experience> findByPositionContainingIgnoreCase(String position);

    /**
     * 根據工作地點模糊查詢
     */
    List<Experience> findByLocationContainingIgnoreCase(String location);

    /**
     * 計算可見的工作經歷數量
     */
    @Query("SELECT COUNT(e) FROM Experience e WHERE e.isVisible = true")
    long countVisibleExperiences();

    /**
     * 計算現職數量
     */
    @Query("SELECT COUNT(e) FROM Experience e WHERE e.isCurrent = true")
    long countCurrentJobs();
}