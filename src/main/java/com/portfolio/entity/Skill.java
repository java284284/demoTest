package com.portfolio.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * 技能實體類
 * 
 * @author 陳小明
 * @version 1.0.0
 */
@Entity
@Table(name = "skills", indexes = {
    @Index(name = "idx_category", columnList = "category"),
    @Index(name = "idx_display_order", columnList = "display_order")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Skill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "技能名稱不能為空")
    @Size(min = 1, max = 100, message = "技能名稱長度必須在 1-100 字元之間")
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "category", nullable = false, length = 20)
    private SkillCategory category;

    @Column(name = "icon_class", length = 100)
    private String iconClass;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "proficiency_level", nullable = false)
    private Integer proficiencyLevel;

    @Column(name = "display_order", nullable = false)
    private Integer displayOrder;

    @Column(name = "is_visible", nullable = false)
    private Boolean isVisible;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @ManyToMany(mappedBy = "skills", fetch = FetchType.LAZY)
    private List<Project> projects = new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (isVisible == null) {
            isVisible = true;
        }
        if (displayOrder == null) {
            displayOrder = 0;
        }
        if (proficiencyLevel == null) {
            proficiencyLevel = 5;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    /**
     * 技能類別枚舉
     */
    public enum SkillCategory {
        FRONTEND, BACKEND, DATABASE, DEVOPS, DESIGN, OTHER
    }
}