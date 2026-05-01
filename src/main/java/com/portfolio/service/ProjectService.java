package com.portfolio.service;

import com.portfolio.entity.Project;
import com.portfolio.entity.Project.ProjectStatus;
import com.portfolio.entity.Project.ProjectType;
import com.portfolio.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * 專案服務層
 * 
 * @author 陳小明
 * @version 1.0.0
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProjectService {

    private final ProjectRepository projectRepository;

    /**
     * 獲取所有專案（分頁）
     */
    public Page<Project> getAllProjects(int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("asc") ? 
                Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return projectRepository.findByIsVisibleTrue(pageable);
    }

    /**
     * 獲取所有可見的專案
     */
    public List<Project> getVisibleProjects() {
        return projectRepository.findByIsVisibleTrueOrderByDisplayOrderAsc();
    }

    /**
     * 根據 ID 獲取專案
     */
    public Optional<Project> getProjectById(Long id) {
        return projectRepository.findById(id);
    }

    /**
     * 根據 slug 獲取專案
     */
    public Optional<Project> getProjectBySlug(String slug) {
        return projectRepository.findBySlug(slug);
    }

    /**
     * 獲取精選專案
     */
    public List<Project> getFeaturedProjects() {
        return projectRepository.findByIsFeaturedTrueOrderByDisplayOrderAsc();
    }

    /**
     * 根據類型獲取專案
     */
    public List<Project> getProjectsByType(ProjectType projectType) {
        return projectRepository.findByProjectType(projectType);
    }

    /**
     * 根據狀態獲取專案
     */
    public List<Project> getProjectsByStatus(ProjectStatus status) {
        return projectRepository.findByStatus(status);
    }

    /**
     * 搜索專案
     */
    public Page<Project> searchProjects(String keyword, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return projectRepository.findByTitleContainingIgnoreCase(keyword, pageable);
    }

    /**
     * 新增專案
     */
    @Transactional
    public Project createProject(Project project) {
        return projectRepository.save(project);
    }

    /**
     * 更新專案
     */
    @Transactional
    public Project updateProject(Long id, Project projectDetails) {
        return projectRepository.findById(id)
                .map(project -> {
                    project.setTitle(projectDetails.getTitle());
                    project.setSlug(projectDetails.getSlug());
                    project.setShortDescription(projectDetails.getShortDescription());
                    project.setDescription(projectDetails.getDescription());
                    project.setThumbnailUrl(projectDetails.getThumbnailUrl());
                    project.setDemoUrl(projectDetails.getDemoUrl());
                    project.setGithubUrl(projectDetails.getGithubUrl());
                    project.setProjectType(projectDetails.getProjectType());
                    project.setStatus(projectDetails.getStatus());
                    project.setStartDate(projectDetails.getStartDate());
                    project.setEndDate(projectDetails.getEndDate());
                    project.setDisplayOrder(projectDetails.getDisplayOrder());
                    project.setIsFeatured(projectDetails.getIsFeatured());
                    project.setIsVisible(projectDetails.getIsVisible());
                    return projectRepository.save(project);
                })
                .orElseThrow(() -> new RuntimeException("找不到專案 ID: " + id));
    }

    /**
     * 刪除專案
     */
    @Transactional
    public void deleteProject(Long id) {
        projectRepository.deleteById(id);
    }

    /**
     * 增加專案瀏覽次數
     */
    @Transactional
    public void incrementViewCount(Long id) {
        projectRepository.incrementViewCount(id);
    }

    /**
     * 計算專案數量
     */
    public long countProjects() {
        return projectRepository.count();
    }

    /**
     * 計算可見專案數量
     */
    public long countVisibleProjects() {
        return projectRepository.countVisibleProjects();
    }

    /**
     * 計算每個類型的專案數量
     */
    public List<Object[]> countProjectsByType() {
        return projectRepository.countProjectsByType();
    }
}