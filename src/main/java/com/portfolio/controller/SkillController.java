package com.portfolio.controller;

import com.portfolio.entity.Skill;
import com.portfolio.entity.Skill.SkillCategory;
import com.portfolio.service.SkillService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 技能 API 控制器
 * 
 * @author 陳小明
 * @version 1.0.0
 */
@RestController
@RequestMapping("/skills")
@RequiredArgsConstructor
@Tag(name = "技能管理", description = "技能相關 API")
public class SkillController {

    private final SkillService skillService;

    @GetMapping
    @Operation(summary = "獲取所有技能", description = "返回所有可見的技能列表")
    @ApiResponse(responseCode = "200", description = "成功獲取技能列表")
    public ResponseEntity<List<Skill>> getAllSkills() {
        return ResponseEntity.ok(skillService.getVisibleSkills());
    }

    @GetMapping("/{id}")
    @Operation(summary = "根據 ID 獲取技能", description = "返回指定 ID 的技能詳情")
    @ApiResponse(responseCode = "200", description = "成功獲取技能")
    public ResponseEntity<Skill> getSkillById(
            @Parameter(description = "技能 ID") @PathVariable Long id) {
        return skillService.getSkillById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/category/{category}")
    @Operation(summary = "根據類別獲取技能", description = "返回指定類別的技能列表")
    @ApiResponse(responseCode = "200", description = "成功獲取技能列表")
    public ResponseEntity<List<Skill>> getSkillsByCategory(
            @Parameter(description = "技能類別") @PathVariable SkillCategory category) {
        return ResponseEntity.ok(skillService.getSkillsByCategory(category));
    }

    @GetMapping("/search")
    @Operation(summary = "搜索技能", description = "根據關鍵字搜索技能")
    @ApiResponse(responseCode = "200", description = "成功獲取搜索結果")
    public ResponseEntity<List<Skill>> searchSkills(
            @Parameter(description = "搜索關鍵字") @RequestParam String keyword) {
        return ResponseEntity.ok(skillService.searchSkills(keyword));
    }

    @PostMapping
    @Operation(summary = "新增技能", description = "創建新的技能記錄")
    @ApiResponse(responseCode = "201", description = "技能創建成功")
    public ResponseEntity<Skill> createSkill(
            @Parameter(description = "技能詳情") @RequestBody Skill skill) {
        return ResponseEntity.ok(skillService.createSkill(skill));
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新技能", description = "更新指定 ID 的技能")
    @ApiResponse(responseCode = "200", description = "技能更新成功")
    public ResponseEntity<Skill> updateSkill(
            @Parameter(description = "技能 ID") @PathVariable Long id,
            @Parameter(description = "技能詳情") @RequestBody Skill skillDetails) {
        return ResponseEntity.ok(skillService.updateSkill(id, skillDetails));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "刪除技能", description = "刪除指定 ID 的技能")
    @ApiResponse(responseCode = "204", description = "技能刪除成功")
    public ResponseEntity<Void> deleteSkill(
            @Parameter(description = "技能 ID") @PathVariable Long id) {
        skillService.deleteSkill(id);
        return ResponseEntity.noContent().build();
    }
}