package com.portfolio.controller;

import com.portfolio.entity.Certification;
import com.portfolio.service.CertificationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 認證證書 API 控制器
 * 
 * @author 陳小明
 * @version 1.0.0
 */
@RestController
@RequestMapping("/certifications")
@RequiredArgsConstructor
@Tag(name = "認證證書管理", description = "認證證書相關 API")
public class CertificationController {

    private final CertificationService certificationService;

    @GetMapping
    @Operation(summary = "獲取所有認證", description = "返回所有可見的認證列表")
    @ApiResponse(responseCode = "200", description = "成功獲取認證列表")
    public ResponseEntity<List<Certification>> getAllCertifications() {
        return ResponseEntity.ok(certificationService.getVisibleCertifications());
    }

    @GetMapping("/valid")
    @Operation(summary = "獲取有效認證", description = "返回所有有效的認證（未過期）")
    @ApiResponse(responseCode = "200", description = "成功獲取有效認證")
    public ResponseEntity<List<Certification>> getValidCertifications() {
        return ResponseEntity.ok(certificationService.getValidCertifications());
    }

    @GetMapping("/expired")
    @Operation(summary = "獲取已過期認證", description = "返回所有已過期的認證")
    @ApiResponse(responseCode = "200", description = "成功獲取已過期認證")
    public ResponseEntity<List<Certification>> getExpiredCertifications() {
        return ResponseEntity.ok(certificationService.getExpiredCertifications());
    }

    @GetMapping("/{id}")
    @Operation(summary = "根據 ID 獲取認證", description = "返回指定 ID 的認證詳情")
    @ApiResponse(responseCode = "200", description = "成功獲取認證")
    public ResponseEntity<Certification> getCertificationById(
            @Parameter(description = "認證 ID") @PathVariable Long id) {
        return certificationService.getCertificationById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search/name")
    @Operation(summary = "搜索認證名稱", description = "根據認證名稱關鍵字搜索")
    @ApiResponse(responseCode = "200", description = "成功獲取搜索結果")
    public ResponseEntity<List<Certification>> searchByName(
            @Parameter(description = "認證名稱關鍵字") @RequestParam String keyword) {
        return ResponseEntity.ok(certificationService.searchByName(keyword));
    }

    @GetMapping("/search/organization")
    @Operation(summary = "搜索發證機構", description = "根據發證機構關鍵字搜索")
    @ApiResponse(responseCode = "200", description = "成功獲取搜索結果")
    public ResponseEntity<List<Certification>> searchByOrganization(
            @Parameter(description = "發證機構關鍵字") @RequestParam String keyword) {
        return ResponseEntity.ok(certificationService.searchByOrganization(keyword));
    }

    @PostMapping
    @Operation(summary = "新增認證", description = "創建新的認證記錄")
    @ApiResponse(responseCode = "201", description = "認證創建成功")
    public ResponseEntity<Certification> createCertification(
            @Parameter(description = "認證詳情") @RequestBody Certification certification) {
        return ResponseEntity.ok(certificationService.createCertification(certification));
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新認證", description = "更新指定 ID 的認證")
    @ApiResponse(responseCode = "200", description = "認證更新成功")
    public ResponseEntity<Certification> updateCertification(
            @Parameter(description = "認證 ID") @PathVariable Long id,
            @Parameter(description = "認證詳情") @RequestBody Certification certificationDetails) {
        return ResponseEntity.ok(certificationService.updateCertification(id, certificationDetails));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "刪除認證", description = "刪除指定 ID 的認證")
    @ApiResponse(responseCode = "204", description = "認證刪除成功")
    public ResponseEntity<Void> deleteCertification(
            @Parameter(description = "認證 ID") @PathVariable Long id) {
        certificationService.deleteCertification(id);
        return ResponseEntity.noContent().build();
    }
}