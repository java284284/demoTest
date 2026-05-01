package com.portfolio.repository;

import com.portfolio.entity.Certification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * 認證證書資料存取層
 * 
 * @author 陳小明
 * @version 1.0.0
 */
@Repository
public interface CertificationRepository extends JpaRepository<Certification, Long> {

    /**
     * 查詢所有可見的認證，按顯示順序排序
     */
    List<Certification> findByIsVisibleTrueOrderByDisplayOrderAsc();

    /**
     * 根據認證名稱模糊查詢
     */
    List<Certification> findByNameContainingIgnoreCase(String name);

    /**
     * 根據發證機構模糊查詢
     */
    List<Certification> findByIssuingOrganizationContainingIgnoreCase(String organization);

    /**
     * 查詢有效的認證（未過期）
     */
    @Query("SELECT c FROM Certification c WHERE c.isVisible = true AND (c.expiryDate IS NULL OR c.expiryDate >= :today) ORDER BY c.displayOrder ASC")
    List<Certification> findValidCertifications(LocalDate today);

    /**
     * 查詢已過期的認證
     */
    @Query("SELECT c FROM Certification c WHERE c.isVisible = true AND c.expiryDate < :today ORDER BY c.expiryDate DESC")
    List<Certification> findExpiredCertifications(LocalDate today);

    /**
     * 計算可見的認證數量
     */
    @Query("SELECT COUNT(c) FROM Certification c WHERE c.isVisible = true")
    long countVisibleCertifications();

    /**
     * 計算有效認證數量
     */
    @Query("SELECT COUNT(c) FROM Certification c WHERE c.isVisible = true AND (c.expiryDate IS NULL OR c.expiryDate >= :today)")
    long countValidCertifications(LocalDate today);

    /**
     * 計算已過期認證數量
     */
    @Query("SELECT COUNT(c) FROM Certification c WHERE c.isVisible = true AND c.expiryDate < :today")
    long countExpiredCertifications(LocalDate today);

    /**
     * 根據發證日期範圍查詢
     */
    List<Certification> findByIssueDateBetweenOrderByIssueDateDesc(LocalDate startDate, LocalDate endDate);

    /**
     * 根據發證機構計算認證數量
     */
    @Query("SELECT c.issuingOrganization, COUNT(c) FROM Certification c WHERE c.isVisible = true GROUP BY c.issuingOrganization")
    List<Object[]> countCertificationsByOrganization();
}