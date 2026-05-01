package com.portfolio.controller;

import com.portfolio.entity.Education;
import com.portfolio.service.EducationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 教育背景 API 控制器
 * 
 * @author 陳小明
 * @version 1.0.0
 */
@RestController
@RequestMapping("/educations")
@RequiredArgsConstructor
@Tag(name = "教育背景管理", description = "教育背景相關 API")
public class EducationController {

    private final EducationService educationService;

    @GetMapping
    @Operation(summary = "獲取所有教育背景", description = "返回所有可見的教育背景列表")
    @ApiResponse(responseCode = "200", description = "成功獲取教育背景列表")
    public ResponseEntity<List<Education>> getAllEducations() {
        return ResponseEntity.ok(educationService.getVisibleEducations());
    }

    @GetMapping("/{id}")
    @Operation(summary = "根據 ID 獲取教育背景", description = "返回指定 ID 的教育背景詳情")
    @ApiResponse(responseCode = "200", description = "成功獲取教育背景")
    public ResponseEntity<Education> getEducationById(
            @Parameter(description = "教育背景 ID") @PathVariable Long id) {
        return educationService.getEducationById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search/school")
    @Operation(summary = "搜索學校名稱", description = "根據學校名稱關鍵字搜索教育背景")
    @ApiResponse(responseCode = "200", description = "成功獲取搜索結果")
    public ResponseEntity<List<Education>> searchBySchoolName(
            @Parameter(description = "學校名稱關鍵字") @RequestParam String keyword) {
        return ResponseEntity.ok(educationService.searchBySchoolName(keyword));
    }

    @GetMapping("/search/degree")
    @Operation(summary = "搜索學位", description = "根據學位關鍵字搜索教育背景")
    @ApiResponse(responseCode = "200", description = "成功獲取搜索結果")
    public ResponseEntity<List<Education>> searchByDegree(
            @Parameter(description = "學位關鍵字") @RequestParam String keyword) {
        return ResponseEntity.ok(educationService.searchByDegree(keyword));
    }

    @GetMapping("/search/field")
    @Operation(summary = "搜索主修領域", description = "根據主修領域關鍵字搜索教育背景")
    @ApiResponse(responseCode = "200", description = "成功獲取搜索結果")
    public ResponseEntity<List<Education>> searchByFieldOfStudy(
            @Parameter(description = "主修領域關鍵字") @RequestParam String keyword) {
        return ResponseEntity.ok(educationService.searchByFieldOfStudy(keyword));
    }

    @PostMapping
    @Operation(summary = "新增教育背景", description = "創建新的教育背景記錄")
    @ApiResponse(responseCode = "201", description = "教育背景創建成功")
    public ResponseEntity<Education> createEducation(
            @Parameter(description = "教育背景詳情") @RequestBody Education education) {
        return ResponseEntity.ok(educationService.createEducation(education));
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新教育背景", description = "更新指定 ID 的教育背景")
    @ApiResponse(responseCode = "200", description = "教育背景更新成功")
    public ResponseEntity<Education> updateEducation(
            @Parameter(description = "教育背景 ID") @PathVariable Long id,
            @Parameter(description = "教育背景詳情") @RequestBody Education educationDetails) {
        return ResponseEntity.ok(educationService.updateEducation(id, educationDetails));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "刪除教育背景", description = "刪除指定 ID 的教育背景")
    @ApiResponse(responseCode = "204", description = "教育背景刪除成功")
    public ResponseEntity<Void> deleteEducation(
            @Parameter(description = "教育背景 ID") @PathVariable Long id) {
        educationService.deleteEducation(id);
        return ResponseEntity.noContent().build();
    }
}