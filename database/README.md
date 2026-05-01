# 作品集網站資料庫架構說明

## 概述

本文檔描述了作品集網站的完整資料庫架構設計，包含 11 個核心資料表、視圖、存儲過程和觸發器。

## 資料庫表結構

### 1. users (用戶表)
管理網站管理員和用戶賬戶。

| 欄位 | 類型 | 說明 |
|------|------|------|
| id | INT | 主鍵，自動遞增 |
| username | VARCHAR(50) | 用戶名（唯一） |
| email | VARCHAR(100) | 電子郵件（唯一） |
| password_hash | VARCHAR(255) | 密碼哈希 |
| full_name | VARCHAR(100) | 全名 |
| role | ENUM | 用戶角色 (admin/editor/viewer) |
| avatar_url | VARCHAR(500) | 頭像URL |
| bio | TEXT | 個人簡介 |
| is_active | BOOLEAN | 賬戶是否啟用 |
| created_at | TIMESTAMP | 創建時間 |
| updated_at | TIMESTAMP | 更新時間 |
| last_login | TIMESTAMP | 最後登入時間 |

### 2. skills (技能表)
存儲技能專長資訊。

| 欄位 | 類型 | 說明 |
|------|------|------|
| id | INT | 主鍵 |
| name | VARCHAR(100) | 技能名稱 |
| category | ENUM | 技能類別 |
| icon_class | VARCHAR(100) | Font Awesome 圖標類名 |
| description | TEXT | 技能描述 |
| proficiency_level | TINYINT | 熟練程度 (1-5) |
| display_order | INT | 顯示順序 |
| is_visible | BOOLEAN | 是否顯示 |

### 3. projects (專案表)
存儲作品集專案資訊。

| 欄位 | 類型 | 說明 |
|------|------|------|
| id | INT | 主鍵 |
| title | VARCHAR(200) | 專案標題 |
| slug | VARCHAR(200) | URL友好的標識符 |
| short_description | VARCHAR(500) | 簡短描述 |
| description | TEXT | 詳細描述 |
| thumbnail_url | VARCHAR(500) | 縮圖URL |
| demo_url | VARCHAR(500) | 演示網址 |
| github_url | VARCHAR(500) | GitHub網址 |
| project_type | ENUM | 專案類型 |
| status | ENUM | 專案狀態 |
| display_order | INT | 顯示順序 |
| is_featured | BOOLEAN | 是否為精選專案 |
| view_count | INT | 瀏覽次數 |

### 4. project_skills (專案技能關聯表)
專案與技能的多對多關係。

| 欄位 | 類型 | 說明 |
|------|------|------|
| id | INT | 主鍵 |
| project_id | INT | 專案ID（外鍵） |
| skill_id | INT | 技能ID（外鍵） |

### 5. contact_messages (聯絡訊息表)
存儲聯絡表單提交的訊息。

| 欄位 | 類型 | 說明 |
|------|------|------|
| id | INT | 主鍵 |
| name | VARCHAR(100) | 發送者姓名 |
| email | VARCHAR(100) | 發送者電子郵件 |
| subject | VARCHAR(200) | 主題 |
| message | TEXT | 訊息內容 |
| status | ENUM | 訊息狀態 |
| is_spam | BOOLEAN | 是否為垃圾訊息 |

### 6. guestbook_entries (訪客留言表)
訪客留言功能。

| 欄位 | 類型 | 說明 |
|------|------|------|
| id | INT | 主鍵 |
| name | VARCHAR(100) | 留言者姓名 |
| email | VARCHAR(100) | 留言者電子郵件 |
| message | TEXT | 留言內容 |
| is_approved | BOOLEAN | 是否已審核 |
| parent_id | INT | 父留言ID（回覆功能） |

### 7. project_images (專案圖片表)
專案的多張圖片。

| 欄位 | 類型 | 說明 |
|------|------|------|
| id | INT | 主鍵 |
| project_id | INT | 專案ID（外鍵） |
| image_url | VARCHAR(500) | 圖片URL |
| alt_text | VARCHAR(200) | 圖片替代文字 |
| is_thumbnail | BOOLEAN | 是否為縮圖 |

### 8. experiences (工作經歷表)
工作經歷資訊。

| 欄位 | 類型 | 說明 |
|------|------|------|
| id | INT | 主鍵 |
| company_name | VARCHAR(200) | 公司名稱 |
| position | VARCHAR(200) | 職位 |
| location | VARCHAR(200) | 工作地點 |
| description | TEXT | 工作描述 |
| start_date | DATE | 開始日期 |
| end_date | DATE | 結束日期 |
| is_current | BOOLEAN | 是否為現職 |

### 9. educations (教育背景表)
教育背景資訊。

| 欄位 | 類型 | 說明 |
|------|------|------|
| id | INT | 主鍵 |
| school_name | VARCHAR(200) | 學校名稱 |
| degree | VARCHAR(200) | 學位 |
| field_of_study | VARCHAR(200) | 主修領域 |
| start_date | DATE | 開始日期 |
| end_date | DATE | 結束日期 |
| gpa | DECIMAL(3,2) | 成績（GPA） |

### 10. certifications (認證證書表)
認證和證書資訊。

| 欄位 | 類型 | 說明 |
|------|------|------|
| id | INT | 主鍵 |
| name | VARCHAR(200) | 認證名稱 |
| issuing_organization | VARCHAR(200) | 發證機構 |
| issue_date | DATE | 發證日期 |
| expiry_date | DATE | 過期日期 |
| credential_id | VARCHAR(100) | 認證編號 |
| credential_url | VARCHAR(500) | 認證網址 |

### 11. system_logs (系統日誌表)
記錄系統操作日誌。

| 欄位 | 類型 | 說明 |
|------|------|------|
| id | BIGINT | 主鍵 |
| user_id | INT | 用戶ID（外鍵） |
| action | VARCHAR(100) | 操作類型 |
| entity_type | VARCHAR(50) | 實體類型 |
| entity_id | INT | 實體ID |
| old_value | JSON | 修改前的值 |
| new_value | JSON | 修改後的值 |

## 視圖 (Views)

### project_overview
提供專案的總覽視圖，包含關聯的技能名稱。

```sql
SELECT * FROM project_overview;
```

## 存儲過程 (Stored Procedures)

### increment_project_views
更新專案瀏覽次數。

```sql
CALL increment_project_views(1);
```

### insert_contact_message
插入聯絡訊息。

```sql
CALL insert_contact_message('張三', 'zhangsan@example.com', '合作詢問', '您好，我想與您合作...', '192.168.1.1');
```

## 觸發器 (Triggers)

### after_project_update
自動記錄專案更新日誌。

### after_contact_insert
自動記錄聯絡訊息插入日誌。

## 使用方式

### 1. 創建資料庫
```bash
mysql -u root -p < database/schema.sql
```

### 2. 連接資料庫
```bash
mysql -u root -p portfolio_db
```

### 3. 預設管理員賬戶
- 用戶名：`admin`
- 密碼：`admin123`
- Email：`admin@example.com`

**注意：請在生產環境中立即修改預設密碼！**

## API 端點建議

基於此資料庫架構，建議的 RESTful API 端點：

### 用戶相關
- `POST /api/auth/login` - 用戶登入
- `POST /api/auth/logout` - 用戶登出
- `GET /api/users/profile` - 獲取用戶資料

### 技能相關
- `GET /api/skills` - 獲取所有技能
- `GET /api/skills/:id` - 獲取單一技能
- `POST /api/skills` - 新增技能（管理員）
- `PUT /api/skills/:id` - 更新技能（管理員）
- `DELETE /api/skills/:id` - 刪除技能（管理員）

### 專案相關
- `GET /api/projects` - 獲取所有專案
- `GET /api/projects/:slug` - 獲取單一專案
- `POST /api/projects` - 新增專案（管理員）
- `PUT /api/projects/:id` - 更新專案（管理員）
- `DELETE /api/projects/:id` - 刪除專案（管理員）

### 聯絡相關
- `POST /api/contact` - 提交聯絡表單
- `GET /api/contact/messages` - 獲取聯絡訊息（管理員）
- `PUT /api/contact/messages/:id/status` - 更新訊息狀態（管理員）

### 經歷相關
- `GET /api/experiences` - 獲取所有工作經歷
- `GET /api/educations` - 獲取所有教育背景
- `GET /api/certifications` - 獲取所有認證證書

## 安全性建議

1. **密碼安全**：使用 bcrypt 或 Argon2 進行密碼哈希
2. **SQL 注入防護**：使用參數化查詢或 ORM
3. **XSS 防護**：對用戶輸入進行適當的轉義
4. **CSRF 防護**：實施 CSRF token 驗證
5. **速率限制**：對 API 端點實施速率限制
6. **HTTPS**：在生產環境中使用 HTTPS
7. **資料庫備份**：定期備份資料庫
8. **訪問控制**：實施適當的權限管理

## 效能優化建議

1. **索引**：已為常用查詢欄位建立索引
2. **分頁**：對大量數據的查詢實施分頁
3. **快取**：對不常變化的數據使用快取
4. **CDN**：對靜態資源使用 CDN
5. **資料庫連接池**：使用連接池管理資料庫連接