package com.portfolio.repository;

import com.portfolio.entity.ContactMessage;
import com.portfolio.entity.ContactMessage.MessageStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 聯絡訊息資料存取層
 * 
 * @author 陳小明
 * @version 1.0.0
 */
@Repository
public interface ContactMessageRepository extends JpaRepository<ContactMessage, Long> {

    /**
     * 根據狀態查詢訊息
     */
    Page<ContactMessage> findByStatus(MessageStatus status, Pageable pageable);

    /**
     * 查詢未讀訊息
     */
    Page<ContactMessage> findByStatusAndIsSpamFalse(MessageStatus status, Pageable pageable);

    /**
     * 查詢垃圾訊息
     */
    Page<ContactMessage> findByIsSpamTrue(Pageable pageable);

    /**
     * 根據電子郵件查詢訊息
     */
    List<ContactMessage> findByEmail(String email);

    /**
     * 根據發送者姓名模糊查詢
     */
    Page<ContactMessage> findByNameContainingIgnoreCase(String name, Pageable pageable);

    /**
     * 根據創建時間範圍查詢
     */
    Page<ContactMessage> findByCreatedAtBetween(LocalDateTime start, LocalDateTime end, Pageable pageable);

    /**
     * 計算未讀訊息數量
     */
    @Query("SELECT COUNT(m) FROM ContactMessage m WHERE m.status = :status AND m.isSpam = false")
    long countUnreadMessages(@Param("status") MessageStatus status);

    /**
     * 計算總訊息數量（排除垃圾訊息）
     */
    @Query("SELECT COUNT(m) FROM ContactMessage m WHERE m.isSpam = false")
    long countNonSpamMessages();

    /**
     * 將指定時間前的未讀訊息標記為已讀
     */
    @Modifying
    @Query("UPDATE ContactMessage m SET m.status = 'READ' WHERE m.status = 'NEW' AND m.createdAt < :date AND m.isSpam = false")
    void markOldMessagesAsRead(@Param("date") LocalDateTime date);

    /**
     * 刪除指定時間前的垃圾訊息
     */
    @Modifying
    @Query("DELETE FROM ContactMessage m WHERE m.isSpam = true AND m.createdAt < :date")
    void deleteOldSpamMessages(@Param("date") LocalDateTime date);

    /**
     * 根據主題模糊查詢
     */
    Page<ContactMessage> findBySubjectContainingIgnoreCase(String subject, Pageable pageable);
}