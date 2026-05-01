package com.portfolio.service;

import com.portfolio.entity.Certification;
import com.portfolio.repository.CertificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * 認證證書服務層
 * 
 * @author 陳小明
 * @version 1.0.0
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CertificationService {

    private final CertificationRepository certificationRepository;

    /**
     * 獲取所有可見的認證
     */
    public List<Certification> getVisibleCertifications() {
        return certificationRepository.findByIsVisibleTrueOrderByDisplayOrderAsc();
    }

    /**
     * 獲取有效的認證（未過期）
     */
    public List<Certification> getValidCertifications() {
        return certificationRepository.findValidCertifications(LocalDate.now());
    }

    /**
     * 獲取已過期的認證
     */
    public List<Certification> getExpiredCertifications() {
        return certificationRepository.findExpiredCertifications(LocalDate.now());
    }

    /**
     * 根據 ID 獲取認證
     */
    public Optional<Certification> getCertificationById(Long id) {
        return certificationRepository.findById(id);
    }

    /**
     * 搜索認證（名稱）
     */
    public List<Certification> searchByName(String keyword) {
        return certificationRepository.findByNameContainingIgnoreCase(keyword);
    }

    /**
     * 搜索認證（發證機構）
     */
    public List<Certification> searchByOrganization(String keyword) {
        return certificationRepository.findByIssuingOrganizationContainingIgnoreCase(keyword);
    }

    /**
     * 新增認證
     */
    @Transactional
    public Certification createCertification(Certification certification) {
        return certificationRepository.save(certification);
    }

    /**
     * 更新認證
     */
    @Transactional
    public Certification updateCertification(Long id, Certification certificationDetails) {
        return certificationRepository.findById(id)
                .map(certification -> {
                    certification.setName(certificationDetails.getName());
                    certification.setIssuingOrganization(certificationDetails.getIssuingOrganization());
                    certification.setIssueDate(certificationDetails.getIssueDate());
                    certification.setExpiryDate(certificationDetails.getExpiryDate());
                    certification.setCredentialId(certificationDetails.getCredentialId());
                    certification.setCredentialUrl(certificationDetails.getCredentialUrl());
                    certification.setDescription(certificationDetails.getDescription());
                    certification.setDisplayOrder(certificationDetails.getDisplayOrder());
                    certification.setIsVisible(certificationDetails.getIsVisible());
                    return certificationRepository.save(certification);
                })
                .orElseThrow(() -> new RuntimeException("找不到認證 ID: " + id));
    }

    /**
     * 刪除認證
     */
    @Transactional
    public void deleteCertification(Long id) {
        certificationRepository.deleteById(id);
    }

    /**
     * 計算認證數量
     */
    public long countCertifications() {
        return certificationRepository.count();
    }

    /**
     * 計算可見認證數量
     */
    public long countVisibleCertifications() {
        return certificationRepository.countVisibleCertifications();
    }

    /**
     * 計算有效認證數量
     */
    public long countValidCertifications() {
        return certificationRepository.countValidCertifications(LocalDate.now());
    }

    /**
     * 計算已過期認證數量
     */
    public long countExpiredCertifications() {
        return certificationRepository.countExpiredCertifications(LocalDate.now());
    }

    /**
     * 計算每個機構的認證數量
     */
    public List<Object[]> countCertificationsByOrganization() {
        return certificationRepository.countCertificationsByOrganization();
    }
}