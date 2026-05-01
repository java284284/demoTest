package com.portfolio.controller;

import com.portfolio.entity.Project;
import com.portfolio.entity.Project.ProjectStatus;
import com.portfolio.entity.Project.ProjectType;
import com.portfolio.service.ProjectService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 專案 API 控制器
 * 
 * @author 陳小明
 * @version 1.0.0
 */
@RestController
@RequestMapping("/projects")
@RequiredArgsConstructor
@Tag(name = "專案管理", description = "專案相關 API")
public class ProjectController {

    private final ProjectService projectService;

    @GetMapping
    @Operation(summary = "獲取所有專案", description = "返回所有可見的專案列表（支援分頁）")
    @ApiResponse(responseCode = "200", description = "成功獲取專案列表")
    public ResponseEntity<Page<Project>> getAllProjects(
            @Parameter(description = "頁碼（從 0 開始）") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "每頁數量") @RequestParam(defaultValue = "10") int size,
            @Parameter(description = "排序欄位") @RequestParam(defaultValue = "displayOrder") String sortBy,
            @Parameter(description = "排序方向（asc/desc）") @RequestParam(defaultValue = "asc") String direction) {
        return ResponseEntity.ok(projectService.getAllProjects(page, size, sortBy, direction));
    }

    @GetMapping("/featured")
    @Operation(summary = "獲取精選專案", description = "返回所有精選的專案")
    @ApiResponse(responseCode = "200", description = "成功獲取精選專案")
    public ResponseEntity<List<Project>> getFeaturedProjects() {
        return ResponseEntity.ok(projectService.getFeaturedProjects());
    }

    @GetMapping("/{id}")
    @Operation(summary = "根據 ID 獲取專案", description = "返回指定 ID 的專案詳情")
    @ApiResponse(responseCode = "200", description = "成功獲取專案")
    public ResponseEntity<Project> getProjectById(
            @Parameter(description = "專案 ID") @PathVariable Long id) {
        return projectService.getProjectById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/slug/{slug}")
    @Operation(summary = "根據 slug 獲取專案", description = "返回指定 slug 的專案詳情")
    @ApiResponse(responseCode = "200", description = "成功獲取專案")
    public ResponseEntity<Project> getProjectBySlug(
            @Parameter(description = "專案 slug") @PathVariable String slug) {
        return projectService.getProjectBySlug(slug)
                .map(project -> {
                    projectService.incrementViewCount(project.getId());
                    return ResponseEntity.ok(project);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/type/{type}")
    @Operation(summary = "根據類型獲取專案", description = "返回指定類型的專案列表")
    @ApiResponse(responseCode = "200", description = "成功獲取專案列表")
    public ResponseEntity<List<Project>> getProjectsByType(
            @Parameter(description = "專案類型") @PathVariable ProjectType type) {
        return ResponseEntity.ok(projectService.getProjectsByType(type));
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "根據狀態獲取專案", description = "返回指定狀態的專案列表")
    @ApiResponse(responseCode = "200", description = "成功獲取專案列表")
    public ResponseEntity<List<Project>> getProjectsByStatus(
            @Parameter(description = "專案狀態") @PathVariable ProjectStatus status) {
        return ResponseEntity.ok(projectService.getProjectsByStatus(status));
    }

    @GetMapping("/search")
    @Operation(summary = "搜索專案", description = "根據關鍵字搜索專案")
    @ApiResponse(responseCode = "200", description = "成功獲取搜索結果")
    public ResponseEntity<Page<Project>> searchProjects(
            @Parameter(description = "搜索關鍵字") @RequestParam String keyword,
            @Parameter(description = "頁碼") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "每頁數量") @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(projectService.searchProjects(keyword, page, size));
    }

    @PostMapping
    @Operation(summary = "新增專案", description = "創建新的專案記錄")
    @ApiResponse(responseCode = "201", description = "專案創建成功")
    public ResponseEntity<Project> createProject(
            @Parameter(description = "專案詳情") @RequestBody Project project) {
        return ResponseEntity.ok(projectService.createProject(project));
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新專案", description = "更新指定 ID 的專案")
    @ApiResponse(responseCode = "200", description = "專案更新成功")
    public ResponseEntity<Project> updateProject(
            @Parameter(description = "專案 ID") @PathVariable Long id,
            @Parameter(description = "專案詳情") @RequestBody Project projectDetails) {
        return ResponseEntity.ok(projectService.updateProject(id, projectDetails));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "刪除專案", description = "刪除指定 ID 的專案")
    @ApiResponse(responseCode = "204", description = "專案刪除成功")
    public ResponseEntity<Void> deleteProject(
            @Parameter(description = "專案 ID") @PathVariable Long id) {
        projectService.deleteProject(id);
        return ResponseEntity.noContent().build();
    }
}