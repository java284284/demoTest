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

/**
 * 認證證書實體類
 * 
 * @author 陳小明
 * @version 1.0.0
 */
@Entity
@Table(name = "certifications", indexes = {
    @Index(name = "idx_issue_date", columnList = "issue_date"),
    @Index(name = "idx_expiry_date", columnList = "expiry_date"),
    @Index(name = "idx_display_order", columnList = "display_order")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Certification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "認證名稱不能為空")
    @Size(min = 1, max = 200, message = "認證名稱長度必須在 1-200 字元之間")
    @Column(name = "name", nullable = false, length = 200)
    private String name;

    @NotBlank(message = "發證機構不能為空")
    @Size(min = 1, max = 200, message = "發證機構長度必須在 1-200 字元之間")
    @Column(name = "issuing_organization", nullable = false, length = 200)
    private String issuingOrganization;

    @Column(name = "issue_date")
    private LocalDate issueDate;

    @Column(name = "expiry_date")
    private LocalDate expiryDate;

    @Size(max = 100, message = "認證編號長度不能超過 100 字元")
    @Column(name = "credential_id", length = 100)
    private String credentialId;

    @Size(max = 500, message = "認證網址長度不能超過 500 字元")
    @Column(name = "credential_url", length = 500)
    private String credentialUrl;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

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

    /**
     * 檢查認證是否已過期
     */
    public boolean isExpired() {
        if (expiryDate == null) {
            return false;
        }
        return expiryDate.isBefore(LocalDate.now());
    }
}