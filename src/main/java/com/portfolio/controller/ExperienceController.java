package com.portfolio.controller;

import com.portfolio.entity.Experience;
import com.portfolio.service.ExperienceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 工作經歷 API 控制器
 * 
 * @author 陳小明
 * @version 1.0.0
 */
@RestController
@RequestMapping("/experiences")
@RequiredArgsConstructor
@Tag(name = "工作經歷管理", description = "工作經歷相關 API")
public class ExperienceController {

    private final ExperienceService experienceService;

    @GetMapping
    @Operation(summary = "獲取所有工作經歷", description = "返回所有可見的工作經歷列表")
    @ApiResponse(responseCode = "200", description = "成功獲取工作經歷列表")
    public ResponseEntity<List<Experience>> getAllExperiences() {
        return ResponseEntity.ok(experienceService.getVisibleExperiences());
    }

    @GetMapping("/current")
    @Operation(summary = "獲取現職工作", description = "返回當前正在從事的工作")
    @ApiResponse(responseCode = "200", description = "成功獲取現職工作")
    public ResponseEntity<List<Experience>> getCurrentJobs() {
        return ResponseEntity.ok(experienceService.getCurrentJobs());
    }

    @GetMapping("/{id}")
    @Operation(summary = "根據 ID 獲取工作經歷", description = "返回指定 ID 的工作經歷詳情")
    @ApiResponse(responseCode = "200", description = "成功獲取工作經歷")
    public ResponseEntity<Experience> getExperienceById(
            @Parameter(description = "工作經歷 ID") @PathVariable Long id) {
        return experienceService.getExperienceById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search/company")
    @Operation(summary = "搜索公司名稱", description = "根據公司名稱關鍵字搜索工作經歷")
    @ApiResponse(responseCode = "200", description = "成功獲取搜索結果")
    public ResponseEntity<List<Experience>> searchByCompanyName(
            @Parameter(description = "公司名稱關鍵字") @RequestParam String keyword) {
        return ResponseEntity.ok(experienceService.searchByCompanyName(keyword));
    }

    @GetMapping("/search/position")
    @Operation(summary = "搜索職位", description = "根據職位關鍵字搜索工作經歷")
    @ApiResponse(responseCode = "200", description = "成功獲取搜索結果")
    public ResponseEntity<List<Experience>> searchByPosition(
            @Parameter(description = "職位關鍵字") @RequestParam String keyword) {
        return ResponseEntity.ok(experienceService.searchByPosition(keyword));
    }

    @PostMapping
    @Operation(summary = "新增工作經歷", description = "創建新的工作經歷記錄")
    @ApiResponse(responseCode = "201", description = "工作經歷創建成功")
    public ResponseEntity<Experience> createExperience(
            @Parameter(description = "工作經歷詳情") @RequestBody Experience experience) {
        return ResponseEntity.ok(experienceService.createExperience(experience));
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新工作經歷", description = "更新指定 ID 的工作經歷")
    @ApiResponse(responseCode = "200", description = "工作經歷更新成功")
    public ResponseEntity<Experience> updateExperience(
            @Parameter(description = "工作經歷 ID") @PathVariable Long id,
            @Parameter(description = "工作經歷詳情") @RequestBody Experience experienceDetails) {
        return ResponseEntity.ok(experienceService.updateExperience(id, experienceDetails));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "刪除工作經歷", description = "刪除指定 ID 的工作經歷")
    @ApiResponse(responseCode = "204", description = "工作經歷刪除成功")
    public ResponseEntity<Void> deleteExperience(
            @Parameter(description = "工作經歷 ID") @PathVariable Long id) {
        experienceService.deleteExperience(id);
        return ResponseEntity.noContent().build();
    }
}