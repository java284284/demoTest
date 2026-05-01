package com.portfolio.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 教育背景實體類
 * 
 * @author 陳小明
 * @version 1.0.0
 */
@Entity
@Table(name = "educations", indexes = {
    @Index(name = "idx_dates", columnList = "start_date, end_date"),
    @Index(name = "idx_display_order", columnList = "display_order")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Education {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "學校名稱不能為空")
    @Size(min = 1, max = 200, message = "學校名稱長度必須在 1-200 字元之間")
    @Column(name = "school_name", nullable = false, length = 200)
    private String schoolName;

    @Size(max = 200, message = "學位長度不能超過 200 字元")
    @Column(name = "degree", length = 200)
    private String degree;

    @Size(max = 200, message = "主修領域長度不能超過 200 字元")
    @Column(name = "field_of_study", length = 200)
    private String fieldOfStudy;

    @Size(max = 200, message = "學校地點長度不能超過 200 字元")
    @Column(name = "location", length = 200)
    private String location;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(name = "gpa", precision = 3, scale = 2)
    private BigDecimal gpa;

    @Column(name = "display_order", nullable = false)
    private Integer displayOrder;

    @Column(name = "is_visible", nullable = false)
    private Boolean isVisible;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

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
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}