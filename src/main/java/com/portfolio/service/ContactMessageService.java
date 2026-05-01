package com.portfolio.service;

import com.portfolio.entity.ContactMessage;
import com.portfolio.entity.ContactMessage.MessageStatus;
import com.portfolio.repository.ContactMessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * 聯絡訊息服務層
 * 
 * @author 陳小明
 * @version 1.0.0
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ContactMessageService {

    private final ContactMessageRepository contactMessageRepository;

    /**
     * 獲取所有訊息（分頁）
     */
    public Page<ContactMessage> getAllMessages(int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("asc") ? 
                Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return contactMessageRepository.findAll(pageable);
    }

    /**
     * 根據 ID 獲取訊息
     */
    public Optional<ContactMessage> getMessageById(Long id) {
        return contactMessageRepository.findById(id);
    }

    /**
     * 根據狀態獲取訊息
     */
    public Page<ContactMessage> getMessagesByStatus(MessageStatus status, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return contactMessageRepository.findByStatus(status, pageable);
    }

    /**
     * 獲取未讀訊息
     */
    public Page<ContactMessage> getUnreadMessages(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return contactMessageRepository.findByStatusAndIsSpamFalse(MessageStatus.NEW, pageable);
    }

    /**
     * 獲取垃圾訊息
     */
    public Page<ContactMessage> getSpamMessages(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return contactMessageRepository.findByIsSpamTrue(pageable);
    }

    /**
     * 根據電子郵件獲取訊息
     */
    public List<ContactMessage> getMessagesByEmail(String email) {
        return contactMessageRepository.findByEmail(email);
    }

    /**
     * 搜索訊息
     */
    public Page<ContactMessage> searchMessages(String keyword, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return contactMessageRepository.findByNameContainingIgnoreCase(keyword, pageable);
    }

    /**
     * 新增訊息
     */
    @Transactional
    public ContactMessage createMessage(ContactMessage message) {
        return contactMessageRepository.save(message);
    }

    /**
     * 更新訊息狀態
     */
    @Transactional
    public ContactMessage updateMessageStatus(Long id, MessageStatus status) {
        return contactMessageRepository.findById(id)
                .map(message -> {
                    message.setStatus(status);
                    if (status == MessageStatus.REPLIED) {
                        message.setRepliedAt(LocalDateTime.now());
                    }
                    return contactMessageRepository.save(message);
                })
                .orElseThrow(() -> new RuntimeException("找不到訊息 ID: " + id));
    }

    /**
     * 標記為垃圾訊息
     */
    @Transactional
    public ContactMessage markAsSpam(Long id) {
        return contactMessageRepository.findById(id)
                .map(message -> {
                    message.setIsSpam(true);
                    message.setStatus(MessageStatus.ARCHIVED);
                    return contactMessageRepository.save(message);
                })
                .orElseThrow(() -> new RuntimeException("找不到訊息 ID: " + id));
    }

    /**
     * 刪除訊息
     */
    @Transactional
    public void deleteMessage(Long id) {
        contactMessageRepository.deleteById(id);
    }

    /**
     * 計算未讀訊息數量
     */
    public long countUnreadMessages() {
        return contactMessageRepository.countUnreadMessages(MessageStatus.NEW);
    }

    /**
     * 計算總訊息數量（排除垃圾訊息）
     */
    public long countNonSpamMessages() {
        return contactMessageRepository.countNonSpamMessages();
    }

    /**
     * 將舊訊息標記為已讀
     */
    @Transactional
    public void markOldMessagesAsRead(LocalDateTime date) {
        contactMessageRepository.markOldMessagesAsRead(date);
    }

    /**
     * 刪除舊的垃圾訊息
     */
    @Transactional
    public void deleteOldSpamMessages(LocalDateTime date) {
        contactMessageRepository.deleteOldSpamMessages(date);
    }
}