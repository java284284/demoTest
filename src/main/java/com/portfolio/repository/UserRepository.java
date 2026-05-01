package com.portfolio.repository;

import com.portfolio.entity.User;
import com.portfolio.entity.User.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 用戶資料存取層
 * 
 * @author 陳小明
 * @version 1.0.0
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * 根據用戶名查詢用戶
     */
    Optional<User> findByUsername(String username);

    /**
     * 根據電子郵件查詢用戶
     */
    Optional<User> findByEmail(String email);

    /**
     * 檢查用戶名是否存在
     */
    boolean existsByUsername(String username);

    /**
     * 檢查電子郵件是否存在
     */
    boolean existsByEmail(String email);

    /**
     * 根據角色查詢用戶
     */
    List<User> findByRole(UserRole role);

    /**
     * 查詢所有啟用中的用戶
     */
    List<User> findByIsActiveTrue();

    /**
     * 根據角色和啟用狀態查詢用戶
     */
    List<User> findByRoleAndIsActiveTrue(UserRole role);

    /**
     * 計算用戶數量（按角色）
     */
    @Query("SELECT COUNT(u) FROM User u WHERE u.role = :role")
    long countByRole(UserRole role);

    /**
     * 計算啟用中的用戶數量
     */
    @Query("SELECT COUNT(u) FROM User u WHERE u.isActive = true")
    long countActiveUsers();

    /**
     * 根據全名模糊查詢
     */
    List<User> findByFullNameContainingIgnoreCase(String name);
}