package com.portfolio.repository;

import com.portfolio.entity.Skill;
import com.portfolio.entity.Skill.SkillCategory;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 技能資料存取層
 * 
 * @author 陳小明
 * @version 1.0.0
 */
@Repository
public interface SkillRepository extends JpaRepository<Skill, Long> {

    /**
     * 根據類別查詢技能
     */
    List<Skill> findByCategory(SkillCategory category);

    /**
     * 查詢所有可見的技能，按顯示順序排序
     */
    List<Skill> findByIsVisibleTrue(Sort sort);

    /**
     * 根據熟練程度查詢技能
     */
    List<Skill> findByProficiencyLevel(Integer proficiencyLevel);

    /**
     * 查詢所有可見的技能，按類別和顯示順序排序
     */
    @Query("SELECT s FROM Skill s WHERE s.isVisible = true ORDER BY s.category, s.displayOrder, s.name")
    List<Skill> findAllVisibleSkills();

    /**
     * 根據名稱模糊查詢技能
     */
    List<Skill> findByNameContainingIgnoreCase(String name);

    /**
     * 計算每個類別的技能數量
     */
    @Query("SELECT s.category, COUNT(s) FROM Skill s WHERE s.isVisible = true GROUP BY s.category")
    List<Object[]> countSkillsByCategory();
}