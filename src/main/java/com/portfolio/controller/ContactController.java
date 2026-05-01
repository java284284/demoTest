package com.portfolio.controller;

import com.portfolio.entity.ContactMessage;
import com.portfolio.entity.ContactMessage.MessageStatus;
import com.portfolio.service.ContactMessageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 聯絡訊息 API 控制器
 * 
 * @author 陳小明
 * @version 1.0.0
 */
@RestController
@RequestMapping("/contact")
@RequiredArgsConstructor
@Tag(name = "聯絡管理", description = "聯絡訊息相關 API")
public class ContactController {

    private final ContactMessageService contactMessageService;

    @GetMapping
    @Operation(summary = "獲取所有訊息", description = "返回所有聯絡訊息（支援分頁）")
    @ApiResponse(responseCode = "200", description = "成功獲取訊息列表")
    public ResponseEntity<Page<ContactMessage>> getAllMessages(
            @Parameter(description = "頁碼") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "每頁數量") @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(contactMessageService.getAllMessages(page, size, "createdAt", "desc"));
    }

    @GetMapping("/unread")
    @Operation(summary = "獲取未讀訊息", description = "返回所有未讀的聯絡訊息")
    @ApiResponse(responseCode = "200", description = "成功獲取未讀訊息")
    public ResponseEntity<Page<ContactMessage>> getUnreadMessages(
            @Parameter(description = "頁碼") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "每頁數量") @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(contactMessageService.getUnreadMessages(page, size));
    }

    @GetMapping("/spam")
    @Operation(summary = "獲取垃圾訊息", description = "返回所有垃圾訊息")
    @ApiResponse(responseCode = "200", description = "成功獲取垃圾訊息")
    public ResponseEntity<Page<ContactMessage>> getSpamMessages(
            @Parameter(description = "頁碼") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "每頁數量") @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(contactMessageService.getSpamMessages(page, size));
    }

    @GetMapping("/{id}")
    @Operation(summary = "根據 ID 獲取訊息", description = "返回指定 ID 的訊息詳情")
    @ApiResponse(responseCode = "200", description = "成功獲取訊息")
    public ResponseEntity<ContactMessage> getMessageById(
            @Parameter(description = "訊息 ID") @PathVariable Long id) {
        return contactMessageService.getMessageById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/email/{email}")
    @Operation(summary = "根據電子郵件獲取訊息", description = "返回指定電子郵件的所有訊息")
    @ApiResponse(responseCode = "200", description = "成功獲取訊息")
    public ResponseEntity<List<ContactMessage>> getMessagesByEmail(
            @Parameter(description = "電子郵件") @PathVariable String email) {
        return ResponseEntity.ok(contactMessageService.getMessagesByEmail(email));
    }

    @PostMapping
    @Operation(summary = "提交聯絡訊息", description = "提交新的聯絡訊息（前端表單）")
    @ApiResponse(responseCode = "201", description = "訊息提交成功")
    public ResponseEntity<ContactMessage> createMessage(
            @Parameter(description = "訊息內容") @RequestBody ContactMessage message) {
        return ResponseEntity.ok(contactMessageService.createMessage(message));
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "更新訊息狀態", description = "更新指定 ID 的訊息狀態")
    @ApiResponse(responseCode = "200", description = "狀態更新成功")
    public ResponseEntity<ContactMessage> updateMessageStatus(
            @Parameter(description = "訊息 ID") @PathVariable Long id,
            @Parameter(description = "新狀態") @RequestParam MessageStatus status) {
        return ResponseEntity.ok(contactMessageService.updateMessageStatus(id, status));
    }

    @PatchMapping("/{id}/spam")
    @Operation(summary = "標記為垃圾訊息", description = "將指定 ID 的訊息標記為垃圾訊息")
    @ApiResponse(responseCode = "200", description = "標記成功")
    public ResponseEntity<ContactMessage> markAsSpam(
            @Parameter(description = "訊息 ID") @PathVariable Long id) {
        return ResponseEntity.ok(contactMessageService.markAsSpam(id));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "刪除訊息", description = "刪除指定 ID 的訊息")
    @ApiResponse(responseCode = "204", description = "訊息刪除成功")
    public ResponseEntity<Void> deleteMessage(
            @Parameter(description = "訊息 ID") @PathVariable Long id) {
        contactMessageService.deleteMessage(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/stats/unread")
    @Operation(summary = "獲取未讀訊息數量", description = "返回未讀訊息的總數")
    @ApiResponse(responseCode = "200", description = "成功獲取數量")
    public ResponseEntity<Long> getUnreadCount() {
        return ResponseEntity.ok(contactMessageService.countUnreadMessages());
    }

    @GetMapping("/stats/total")
    @Operation(summary = "獲取總訊息數量", description = "返回非垃圾訊息的總數")
    @ApiResponse(responseCode = "200", description = "成功獲取數量")
    public ResponseEntity<Long> getTotalCount() {
        return ResponseEntity.ok(contactMessageService.countNonSpamMessages());
    }
}