package com.portfolio.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 專案實體類
 * 
 * @author 陳小明
 * @version 1.0.0
 */
@Entity
@Table(name = "projects", indexes = {
    @Index(name = "idx_slug", columnList = "slug"),
    @Index(name = "idx_type", columnList = "project_type"),
    @Index(name = "idx_status", columnList = "status"),
    @Index(name = "idx_display_order", columnList = "display_order"),
    @Index(name = "idx_featured", columnList = "is_featured")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "專案標題不能為空")
    @Size(min = 1, max = 200, message = "專案標題長度必須在 1-200 字元之間")
    @Column(name = "title", nullable = false, length = 200)
    private String title;

    @NotBlank(message = "專案 slug 不能為空")
    @Size(min = 1, max = 200, message = "專案 slug 長度必須在 1-200 字元之間")
    @Column(name = "slug", unique = true, nullable = false, length = 200)
    private String slug;

    @Size(max = 500, message = "簡短描述長度不能超過 500 字元")
    @Column(name = "short_description", length = 500)
    private String shortDescription;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "thumbnail_url", length = 500)
    private String thumbnailUrl;

    @Column(name = "demo_url", length = 500)
    private String demoUrl;

    @Column(name = "github_url", length = 500)
    private String githubUrl;

    @Enumerated(EnumType.STRING)
    @Column(name = "project_type", nullable = false, length = 20)
    private ProjectType projectType;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private ProjectStatus status;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(name = "display_order", nullable = false)
    private Integer displayOrder;

    @Column(name = "is_featured", nullable = false)
    private Boolean isFeatured;

    @Column(name = "is_visible", nullable = false)
    private Boolean isVisible;

    @Column(name = "view_count", nullable = false)
    private Integer viewCount;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "project_skills",
        joinColumns = @JoinColumn(name = "project_id"),
        inverseJoinColumns = @JoinColumn(name = "skill_id")
    )
    private Set<Skill> skills = new HashSet<>();

    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
    private List<ProjectImage> images = new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (isFeatured == null) {
            isFeatured = false;
        }
        if (isVisible == null) {
            isVisible = true;
        }
        if (viewCount == null) {
            viewCount = 0;
        }
        if (displayOrder == null) {
            displayOrder = 0;
        }
        if (status == null) {
            status = ProjectStatus.COMPLETED;
        }
        if (projectType == null) {
            projectType = ProjectType.WEB;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    /**
     * 專案類型枚舉
     */
    public enum ProjectType {
        WEB, MOBILE, DESKTOP, DESIGN, OTHER
    }

    /**
     * 專案狀態枚舉
     */
    public enum ProjectStatus {
        COMPLETED, IN_PROGRESS, PLANNED
    }

    /**
     * 增加瀏覽次數
     */
    public void incrementViewCount() {
        this.viewCount = (this.viewCount == null ? 0 : this.viewCount) + 1;
    }
}