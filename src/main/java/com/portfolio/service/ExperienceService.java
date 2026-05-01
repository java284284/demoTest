package com.portfolio.service;

import com.portfolio.entity.Experience;
import com.portfolio.repository.ExperienceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * 工作經歷服務層
 * 
 * @author 陳小明
 * @version 1.0.0
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ExperienceService {

    private final ExperienceRepository experienceRepository;

    /**
     * 獲取所有可見的工作經歷
     */
    public List<Experience> getVisibleExperiences() {
        return experienceRepository.findByIsVisibleTrueOrderByDisplayOrderAsc();
    }

    /**
     * 根據 ID 獲取工作經歷
     */
    public Optional<Experience> getExperienceById(Long id) {
        return experienceRepository.findById(id);
    }

    /**
     * 獲取現職工作
     */
    public List<Experience> getCurrentJobs() {
        return experienceRepository.findByIsCurrentTrue();
    }

    /**
     * 搜索工作經歷（公司名稱）
     */
    public List<Experience> searchByCompanyName(String keyword) {
        return experienceRepository.findByCompanyNameContainingIgnoreCase(keyword);
    }

    /**
     * 搜索工作經歷（職位）
     */
    public List<Experience> searchByPosition(String keyword) {
        return experienceRepository.findByPositionContainingIgnoreCase(keyword);
    }

    /**
     * 新增工作經歷
     */
    @Transactional
    public Experience createExperience(Experience experience) {
        return experienceRepository.save(experience);
    }

    /**
     * 更新工作經歷
     */
    @Transactional
    public Experience updateExperience(Long id, Experience experienceDetails) {
        return experienceRepository.findById(id)
                .map(experience -> {
                    experience.setCompanyName(experienceDetails.getCompanyName());
                    experience.setPosition(experienceDetails.getPosition());
                    experience.setLocation(experienceDetails.getLocation());
                    experience.setDescription(experienceDetails.getDescription());
                    experience.setStartDate(experienceDetails.getStartDate());
                    experience.setEndDate(experienceDetails.getEndDate());
                    experience.setIsCurrent(experienceDetails.getIsCurrent());
                    experience.setDisplayOrder(experienceDetails.getDisplayOrder());
                    experience.setIsVisible(experienceDetails.getIsVisible());
                    return experienceRepository.save(experience);
                })
                .orElseThrow(() -> new RuntimeException("找不到工作經歷 ID: " + id));
    }

    /**
     * 刪除工作經歷
     */
    @Transactional
    public void deleteExperience(Long id) {
        experienceRepository.deleteById(id);
    }

    /**
     * 計算工作經歷數量
     */
    public long countExperiences() {
        return experienceRepository.count();
    }

    /**
     * 計算可見工作經歷數量
     */
    public long countVisibleExperiences() {
        return experienceRepository.countVisibleExperiences();
    }

    /**
     * 計算現職數量
     */
    public long countCurrentJobs() {
        return experienceRepository.countCurrentJobs();
    }
}