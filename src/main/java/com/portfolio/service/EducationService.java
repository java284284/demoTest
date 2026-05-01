package com.portfolio.service;

import com.portfolio.entity.Education;
import com.portfolio.repository.EducationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * 教育背景服務層
 * 
 * @author 陳小明
 * @version 1.0.0
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class EducationService {

    private final EducationRepository educationRepository;

    /**
     * 獲取所有可見的教育背景
     */
    public List<Education> getVisibleEducations() {
        return educationRepository.findByIsVisibleTrueOrderByDisplayOrderAsc();
    }

    /**
     * 根據 ID 獲取教育背景
     */
    public Optional<Education> getEducationById(Long id) {
        return educationRepository.findById(id);
    }

    /**
     * 搜索教育背景（學校名稱）
     */
    public List<Education> searchBySchoolName(String keyword) {
        return educationRepository.findBySchoolNameContainingIgnoreCase(keyword);
    }

    /**
     * 搜索教育背景（學位）
     */
    public List<Education> searchByDegree(String keyword) {
        return educationRepository.findByDegreeContainingIgnoreCase(keyword);
    }

    /**
     * 搜索教育背景（主修領域）
     */
    public List<Education> searchByFieldOfStudy(String keyword) {
        return educationRepository.findByFieldOfStudyContainingIgnoreCase(keyword);
    }

    /**
     * 新增教育背景
     */
    @Transactional
    public Education createEducation(Education education) {
        return educationRepository.save(education);
    }

    /**
     * 更新教育背景
     */
    @Transactional
    public Education updateEducation(Long id, Education educationDetails) {
        return educationRepository.findById(id)
                .map(education -> {
                    education.setSchoolName(educationDetails.getSchoolName());
                    education.setDegree(educationDetails.getDegree());
                    education.setFieldOfStudy(educationDetails.getFieldOfStudy());
                    education.setLocation(educationDetails.getLocation());
                    education.setDescription(educationDetails.getDescription());
                    education.setStartDate(educationDetails.getStartDate());
                    education.setEndDate(educationDetails.getEndDate());
                    education.setGpa(educationDetails.getGpa());
                    education.setDisplayOrder(educationDetails.getDisplayOrder());
                    education.setIsVisible(educationDetails.getIsVisible());
                    return educationRepository.save(education);
                })
                .orElseThrow(() -> new RuntimeException("找不到教育背景 ID: " + id));
    }

    /**
     * 刪除教育背景
     */
    @Transactional
    public void deleteEducation(Long id) {
        educationRepository.deleteById(id);
    }

    /**
     * 計算教育背景數量
     */
    public long countEducations() {
        return educationRepository.count();
    }

    /**
     * 計算可見教育背景數量
     */
    public long countVisibleEducations() {
        return educationRepository.countVisibleEducations();
    }

    /**
     * 計算每個學位的數量
     */
    public List<Object[]> countEducationsByDegree() {
        return educationRepository.countEducationsByDegree();
    }
}