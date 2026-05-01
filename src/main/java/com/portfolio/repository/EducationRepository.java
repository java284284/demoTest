package com.portfolio.repository;

import com.portfolio.entity.Education;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 教育背景資料存取層
 * 
 * @author 陳小明
 * @version 1.0.0
 */
@Repository
public interface EducationRepository extends JpaRepository<Education, Long> {

    /**
     * 查詢所有可見的教育背景，按顯示順序排序
     */
    List<Education> findByIsVisibleTrueOrderByDisplayOrderAsc();

    /**
     * 根據學校名稱模糊查詢
     */
    List<Education> findBySchoolNameContainingIgnoreCase(String schoolName);

    /**
     * 根據學位模糊查詢
     */
    List<Education> findByDegreeContainingIgnoreCase(String degree);

    /**
     * 根據主修領域模糊查詢
     */
    List<Education> findByFieldOfStudyContainingIgnoreCase(String fieldOfStudy);

    /**
     * 根據學校地點模糊查詢
     */
    List<Education> findByLocationContainingIgnoreCase(String location);

    /**
     * 計算可見的教育背景數量
     */
    @Query("SELECT COUNT(e) FROM Education e WHERE e.isVisible = true")
    long countVisibleEducations();

    /**
     * 根據學位類型計算數量
     */
    @Query("SELECT e.degree, COUNT(e) FROM Education e WHERE e.isVisible = true GROUP BY e.degree")
    List<Object[]> countEducationsByDegree();
}