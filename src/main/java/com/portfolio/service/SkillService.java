package com.portfolio.service;

import com.portfolio.entity.Skill;
import com.portfolio.entity.Skill.SkillCategory;
import com.portfolio.repository.SkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * 技能服務層
 * 
 * @author 陳小明
 * @version 1.0.0
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SkillService {

    private final SkillRepository skillRepository;

    /**
     * 獲取所有技能
     */
    public List<Skill> getAllSkills() {
        return skillRepository.findAll(Sort.by(Sort.Direction.ASC, "displayOrder", "name"));
    }

    /**
     * 獲取所有可見的技能
     */
    public List<Skill> getVisibleSkills() {
        return skillRepository.findAllVisibleSkills();
    }

    /**
     * 根據 ID 獲取技能
     */
    public Optional<Skill> getSkillById(Long id) {
        return skillRepository.findById(id);
    }

    /**
     * 根據類別獲取技能
     */
    public List<Skill> getSkillsByCategory(SkillCategory category) {
        return skillRepository.findByCategory(category);
    }

    /**
     * 根據熟練程度獲取技能
     */
    public List<Skill> getSkillsByProficiencyLevel(Integer level) {
        return skillRepository.findByProficiencyLevel(level);
    }

    /**
     * 搜索技能
     */
    public List<Skill> searchSkills(String keyword) {
        return skillRepository.findByNameContainingIgnoreCase(keyword);
    }

    /**
     * 新增技能
     */
    @Transactional
    public Skill createSkill(Skill skill) {
        return skillRepository.save(skill);
    }

    /**
     * 更新技能
     */
    @Transactional
    public Skill updateSkill(Long id, Skill skillDetails) {
        return skillRepository.findById(id)
                .map(skill -> {
                    skill.setName(skillDetails.getName());
                    skill.setCategory(skillDetails.getCategory());
                    skill.setIconClass(skillDetails.getIconClass());
                    skill.setDescription(skillDetails.getDescription());
                    skill.setProficiencyLevel(skillDetails.getProficiencyLevel());
                    skill.setDisplayOrder(skillDetails.getDisplayOrder());
                    skill.setIsVisible(skillDetails.getIsVisible());
                    return skillRepository.save(skill);
                })
                .orElseThrow(() -> new RuntimeException("找不到技能 ID: " + id));
    }

    /**
     * 刪除技能
     */
    @Transactional
    public void deleteSkill(Long id) {
        skillRepository.deleteById(id);
    }

    /**
     * 計算技能數量
     */
    public long countSkills() {
        return skillRepository.count();
    }

    /**
     * 計算可見技能數量
     */
    public long countVisibleSkills() {
        return skillRepository.findByIsVisibleTrue(Sort.unsorted()).size();
    }

    /**
     * 計算每個類別的技能數量
     */
    public List<Object[]> countSkillsByCategory() {
        return skillRepository.countSkillsByCategory();
    }
}