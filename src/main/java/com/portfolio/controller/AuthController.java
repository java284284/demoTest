package com.portfolio.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 認證控制器 - 處理登入/登出
 */
@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    // 預設管理員帳號（實際專案應存在資料庫並加密）
    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "admin123";

    /**
     * 登入
     * POST /api/auth/login
     */
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");

        Map<String, Object> response = new HashMap<>();

        if (ADMIN_USERNAME.equals(username) && ADMIN_PASSWORD.equals(password)) {
            // 登入成功 - 產生簡單 token（實際應使用 JWT）
            String token = "admin-token-" + System.currentTimeMillis();
            response.put("success", true);
            response.put("token", token);
            response.put("username", username);
            response.put("role", "ADMIN");
            response.put("message", "登入成功");
            return ResponseEntity.ok(response);
        } else {
            response.put("success", false);
            response.put("message", "使用者名稱或密碼錯誤");
            return ResponseEntity.status(401).body(response);
        }
    }

    /**
     * 取得當前使用者資訊
     * GET /api/auth/me
     */
    @GetMapping("/me")
    public ResponseEntity<Map<String, Object>> getCurrentUser(
            @RequestHeader(value = "Authorization", required = false) String authHeader) {

        Map<String, Object> response = new HashMap<>();

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            if (token.startsWith("admin-token-") || token.startsWith("demo-token-")) {
                response.put("username", "admin");
                response.put("role", "ADMIN");
                response.put("name", "管理員");
                return ResponseEntity.ok(response);
            }
        }

        response.put("message", "未授權");
        return ResponseEntity.status(401).body(response);
    }

    /**
     * 登出
     * POST /api/auth/logout
     */
    @PostMapping("/logout")
    public ResponseEntity<Map<String, Object>> logout() {
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "已登出");
        return ResponseEntity.ok(response);
    }
}
