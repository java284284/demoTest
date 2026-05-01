-- ============================================
-- 作品集網站資料庫架構
-- ============================================

-- 創建資料庫
CREATE DATABASE IF NOT EXISTS portfolio_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE portfolio_db;

-- ============================================
-- 1. 用戶表 (users)
-- 用於管理網站管理員和用戶賬戶
-- ============================================
CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL COMMENT '用戶名',
    email VARCHAR(100) UNIQUE NOT NULL COMMENT '電子郵件',
    password_hash VARCHAR(255) NOT NULL COMMENT '密碼哈希',
    full_name VARCHAR(100) NOT NULL COMMENT '全名',
    role ENUM('admin', 'editor', 'viewer') DEFAULT 'viewer' COMMENT '用戶角色',
    avatar_url VARCHAR(500) COMMENT '頭像URL',
    bio TEXT COMMENT '個人簡介',
    is_active BOOLEAN DEFAULT TRUE COMMENT '賬戶是否啟用',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '創建時間',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新時間',
    last_login TIMESTAMP NULL COMMENT '最後登入時間',
    INDEX idx_email (email),
    INDEX idx_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用戶表';

-- ============================================
-- 2. 技能表 (skills)
-- 存儲技能專長資訊
-- ============================================
CREATE TABLE IF NOT EXISTS skills (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL COMMENT '技能名稱',
    category ENUM('frontend', 'backend', 'database', 'devops', 'design', 'other') 
        DEFAULT 'other' COMMENT '技能類別',
    icon_class VARCHAR(100) COMMENT 'Font Awesome 圖標類名',
    description TEXT COMMENT '技能描述',
    proficiency_level TINYINT UNSIGNED DEFAULT 5 COMMENT '熟練程度 (1-新手, 5-專家)',
    display_order INT DEFAULT 0 COMMENT '顯示順序',
    is_visible BOOLEAN DEFAULT TRUE COMMENT '是否在前端顯示',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '創建時間',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新時間',
    INDEX idx_category (category),
    INDEX idx_display_order (display_order)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='技能表';

-- ============================================
-- 3. 專案表 (projects)
-- 存儲作品集專案資訊
-- ============================================
CREATE TABLE IF NOT EXISTS projects (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL COMMENT '專案標題',
    slug VARCHAR(200) UNIQUE NOT NULL COMMENT 'URL友好的標識符',
    short_description VARCHAR(500) COMMENT '簡短描述',
    description TEXT COMMENT '詳細描述',
    thumbnail_url VARCHAR(500) COMMENT '縮圖URL',
    demo_url VARCHAR(500) COMMENT '演示網址',
    github_url VARCHAR(500) COMMENT 'GitHub網址',
    project_type ENUM('web', 'mobile', 'desktop', 'design', 'other') 
        DEFAULT 'web' COMMENT '專案類型',
    status ENUM('completed', 'in_progress', 'planned') 
        DEFAULT 'completed' COMMENT '專案狀態',
    start_date DATE COMMENT '開始日期',
    end_date DATE COMMENT '結束日期',
    display_order INT DEFAULT 0 COMMENT '顯示順序',
    is_featured BOOLEAN DEFAULT FALSE COMMENT '是否為精選專案',
    is_visible BOOLEAN DEFAULT TRUE COMMENT '是否在前端顯示',
    view_count INT DEFAULT 0 COMMENT '瀏覽次數',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '創建時間',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新時間',
    INDEX idx_slug (slug),
    INDEX idx_type (project_type),
    INDEX idx_status (status),
    INDEX idx_display_order (display_order),
    INDEX idx_featured (is_featured)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='專案表';

-- ============================================
-- 4. 專案技能關聯表 (project_skills)
-- 專案與技能的多對多關係
-- ============================================
CREATE TABLE IF NOT EXISTS project_skills (
    id INT AUTO_INCREMENT PRIMARY KEY,
    project_id INT NOT NULL COMMENT '專案ID',
    skill_id INT NOT NULL COMMENT '技能ID',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '創建時間',
    FOREIGN KEY (project_id) REFERENCES projects(id) ON DELETE CASCADE,
    FOREIGN KEY (skill_id) REFERENCES skills(id) ON DELETE CASCADE,
    UNIQUE KEY unique_project_skill (project_id, skill_id),
    INDEX idx_project (project_id),
    INDEX idx_skill (skill_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='專案技能關聯表';

-- ============================================
-- 5. 聯絡訊息表 (contact_messages)
-- 存儲聯絡表單提交的訊息
-- ============================================
CREATE TABLE IF NOT EXISTS contact_messages (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL COMMENT '發送者姓名',
    email VARCHAR(100) NOT NULL COMMENT '發送者電子郵件',
    subject VARCHAR(200) COMMENT '主題',
    message TEXT NOT NULL COMMENT '訊息內容',
    ip_address VARCHAR(45) COMMENT '發送者IP地址',
    user_agent TEXT COMMENT '用戶代理',
    status ENUM('new', 'read', 'replied', 'archived') 
        DEFAULT 'new' COMMENT '訊息狀態',
    is_spam BOOLEAN DEFAULT FALSE COMMENT '是否為垃圾訊息',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '創建時間',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新時間',
    replied_at TIMESTAMP NULL COMMENT '回覆時間',
    INDEX idx_email (email),
    INDEX idx_status (status),
    INDEX idx_created_at (created_at),
    INDEX idx_spam (is_spam)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='聯絡訊息表';

-- ============================================
-- 6. 訪客留言表 (guestbook_entries)
-- 訪客留言功能
-- ============================================
CREATE TABLE IF NOT EXISTS guestbook_entries (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL COMMENT '留言者姓名',
    email VARCHAR(100) COMMENT '留言者電子郵件',
    website VARCHAR(500) COMMENT '留言者網站',
    message TEXT NOT NULL COMMENT '留言內容',
    ip_address VARCHAR(45) COMMENT '留言者IP地址',
    is_approved BOOLEAN DEFAULT FALSE COMMENT '是否已審核',
    is_visible BOOLEAN DEFAULT TRUE COMMENT '是否顯示',
    parent_id INT NULL COMMENT '父留言ID（用於回覆功能）',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '創建時間',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新時間',
    FOREIGN KEY (parent_id) REFERENCES guestbook_entries(id) ON DELETE CASCADE,
    INDEX idx_approved (is_approved),
    INDEX idx_visible (is_visible),
    INDEX idx_created_at (created_at),
    INDEX idx_parent (parent_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='訪客留言表';

-- ============================================
-- 7. 專案圖片表 (project_images)
-- 專案的多張圖片
-- ============================================
CREATE TABLE IF NOT EXISTS project_images (
    id INT AUTO_INCREMENT PRIMARY KEY,
    project_id INT NOT NULL COMMENT '專案ID',
    image_url VARCHAR(500) NOT NULL COMMENT '圖片URL',
    alt_text VARCHAR(200) COMMENT '圖片替代文字',
    display_order INT DEFAULT 0 COMMENT '顯示順序',
    is_thumbnail BOOLEAN DEFAULT FALSE COMMENT '是否為縮圖',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '創建時間',
    FOREIGN KEY (project_id) REFERENCES projects(id) ON DELETE CASCADE,
    INDEX idx_project (project_id),
    INDEX idx_order (display_order)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='專案圖片表';

-- ============================================
-- 8. 工作經歷表 (experiences)
-- 工作經歷資訊
-- ============================================
CREATE TABLE IF NOT EXISTS experiences (
    id INT AUTO_INCREMENT PRIMARY KEY,
    company_name VARCHAR(200) NOT NULL COMMENT '公司名稱',
    position VARCHAR(200) NOT NULL COMMENT '職位',
    location VARCHAR(200) COMMENT '工作地點',
    description TEXT COMMENT '工作描述',
    start_date DATE NOT NULL COMMENT '開始日期',
    end_date DATE NULL COMMENT '結束日期（NULL表示現職）',
    is_current BOOLEAN DEFAULT FALSE COMMENT '是否為現職',
    display_order INT DEFAULT 0 COMMENT '顯示順序',
    is_visible BOOLEAN DEFAULT TRUE COMMENT '是否顯示',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '創建時間',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新時間',
    INDEX idx_dates (start_date, end_date),
    INDEX idx_display_order (display_order)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='工作經歷表';

-- ============================================
-- 9. 教育背景表 (educations)
-- 教育背景資訊
-- ============================================
CREATE TABLE IF NOT EXISTS educations (
    id INT AUTO_INCREMENT PRIMARY KEY,
    school_name VARCHAR(200) NOT NULL COMMENT '學校名稱',
    degree VARCHAR(200) COMMENT '學位',
    field_of_study VARCHAR(200) COMMENT '主修領域',
    location VARCHAR(200) COMMENT '學校地點',
    description TEXT COMMENT '描述',
    start_date DATE NOT NULL COMMENT '開始日期',
    end_date DATE NULL COMMENT '結束日期',
    gpa DECIMAL(3,2) COMMENT '成績（GPA）',
    display_order INT DEFAULT 0 COMMENT '顯示順序',
    is_visible BOOLEAN DEFAULT TRUE COMMENT '是否顯示',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '創建時間',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新時間',
    INDEX idx_dates (start_date, end_date),
    INDEX idx_display_order (display_order)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='教育背景表';

-- ============================================
-- 10. 認證證書表 (certifications)
-- 認證和證書資訊
-- ============================================
CREATE TABLE IF NOT EXISTS certifications (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(200) NOT NULL COMMENT '認證名稱',
    issuing_organization VARCHAR(200) NOT NULL COMMENT '發證機構',
    issue_date DATE COMMENT '發證日期',
    expiry_date DATE COMMENT '過期日期',
    credential_id VARCHAR(100) COMMENT '認證編號',
    credential_url VARCHAR(500) COMMENT '認證網址',
    description TEXT COMMENT '描述',
    display_order INT DEFAULT 0 COMMENT '顯示順序',
    is_visible BOOLEAN DEFAULT TRUE COMMENT '是否顯示',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '創建時間',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新時間',
    INDEX idx_issue_date (issue_date),
    INDEX idx_expiry_date (expiry_date),
    INDEX idx_display_order (display_order)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='認證證書表';

-- ============================================
-- 11. 系統日誌表 (system_logs)
-- 記錄系統操作日誌
-- ============================================
CREATE TABLE IF NOT EXISTS system_logs (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NULL COMMENT '用戶ID',
    action VARCHAR(100) NOT NULL COMMENT '操作類型',
    entity_type VARCHAR(50) COMMENT '實體類型',
    entity_id INT NULL COMMENT '實體ID',
    old_value JSON COMMENT '修改前的值',
    new_value JSON COMMENT '修改後的值',
    ip_address VARCHAR(45) COMMENT 'IP地址',
    user_agent TEXT COMMENT '用戶代理',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '創建時間',
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE SET NULL,
    INDEX idx_user (user_id),
    INDEX idx_action (action),
    INDEX idx_entity (entity_type, entity_id),
    INDEX idx_created_at (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系統日誌表';

-- ============================================
-- 插入範例數據
-- ============================================

-- 插入預設管理員用戶（密碼為 admin123 的 bcrypt 哈希）
INSERT INTO users (username, email, password_hash, full_name, role, bio, avatar_url) VALUES
('admin', 'admin@example.com', '$2b$12$LQv3c1yqBWVHxkd0LHAkCOYz6TtxMQJqhN8/LewdBPj8YKFqOk0zK', '陳小明', 'admin', 
 '熱情的前端工程師，擁有 3 年的網頁開發經驗。專注於創造美觀且實用的使用者體驗。',
 'https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?ixlib=rb-4.0.3&auto=format&fit=crop&w=400&q=80');

-- 插入範例技能
INSERT INTO skills (name, category, icon_class, description, proficiency_level, display_order) VALUES
('HTML5', 'frontend', 'fab fa-html5', '語意化標籤、可訪問性、現代網頁結構', 5, 1),
('CSS3', 'frontend', 'fab fa-css3-alt', '彈性盒模型、網格布局、動畫效果', 5, 2),
('JavaScript', 'frontend', 'fab fa-js-square', 'ES6+、非同步程式設計、DOM 操作', 5, 3),
('React', 'frontend', 'fab fa-react', '組件化開發、Hooks、狀態管理', 4, 4),
('Node.js', 'backend', 'fab fa-node-js', 'Express、RESTful API、微服務', 4, 5),
('MySQL', 'database', 'fas fa-database', '資料庫設計、優化、備份', 4, 6),
('Git', 'devops', 'fab fa-git-alt', '版本控制、分支管理、CI/CD', 4, 7),
('Docker', 'devops', 'fab fa-docker', '容器化、Docker Compose、Kubernetes基礎', 3, 8),
('Figma', 'design', 'fab fa-figma', 'UI/UX設計、原型製作、設計系統', 3, 9),
('TypeScript', 'frontend', 'fab fa-js-square', '類型安全、泛型、模組化開發', 4, 10);

-- 插入範例專案
INSERT INTO projects (title, slug, short_description, description, thumbnail_url, demo_url, github_url, project_type, status, display_order, is_featured) VALUES
('現代電商網站', 'modern-ecommerce', '使用 React 和 Redux 構建的完整電商平台', 
 '這是一個完整的電商平台，包含商品展示、購物車、結帳流程、用戶管理等功能。採用前後端分離架構，提供優質的使用者體驗。',
 'https://images.unsplash.com/photo-1551288049-bebda4e38f71?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80',
 'https://demo.example.com/ecommerce', 'https://github.com/example/ecommerce', 'web', 'completed', 1, TRUE),
('管理後台系統', 'admin-dashboard', '基於 Vue.js 的管理後台',
 '提供數據可視化、用戶管理、權限控制等功能的後台管理系統。支援多主題切換和響應式布局。',
 'https://images.unsplash.com/photo-1551650975-87deedd944c3?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80',
 'https://demo.example.com/admin', 'https://github.com/example/admin', 'web', 'completed', 2, TRUE),
('行動應用程式', 'mobile-app', '使用 React Native 開發的跨平台行動應用',
 '支援 iOS 和 Android 平台的跨平台行動應用，提供流暢的用戶體驗和原生級效能。',
 'https://images.unsplash.com/photo-1516116216624-53e697fedbea?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80',
 NULL, 'https://github.com/example/mobile-app', 'mobile', 'completed', 3, FALSE);

-- 插入專案技能關聯
INSERT INTO project_skills (project_id, skill_id) VALUES
(1, 1), (1, 2), (1, 3), (1, 4), (1, 5), (1, 6),
(2, 1), (2, 2), (2, 3), (2, 5), (2, 6),
(3, 1), (3, 2), (3, 3), (3, 4), (3, 5);

-- 插入範例工作經歷
INSERT INTO experiences (company_name, position, location, description, start_date, end_date, is_current, display_order) VALUES
('科技股份有限公司', '資深前端工程師', '台北市', 
 '負責公司主要產品的前端開發，帶領 5 人團隊完成多個重要專案。推動技術棧升級，引入 React 和 TypeScript。',
 '2022-01-01', NULL, TRUE, 1),
('創新網路公司', '前端工程師', '台北市',
 '參與電商平台開發，負責使用者介面開發和效能優化。與設計團隊緊密合作，實現高品質的使用者體驗。',
 '2020-06-01', '2021-12-31', FALSE, 2),
('數位解決方案公司', '初級工程師', '新北市',
 '參與多個客戶專案的開發，累積了紮實的網頁開發基礎。學習並實踐敏捷開發方法。',
 '2019-01-01', '2020-05-31', FALSE, 3);

-- 插入範例教育背景
INSERT INTO educations (school_name, degree, field_of_study, location, description, start_date, end_date, display_order) VALUES
('國立台灣大學', '碩士', '資訊工程學系', '台北市',
 '研究領域：人機互動、使用者體驗設計。論文：《基於深度學習的介面設計優化》。',
 '2017-09-01', '2019-06-30', 1),
('國立台灣科技大學', '學士', '資訊管理學系', '台北市',
 '主修資訊系統開發，輔修設計相關課程。畢業專題：行動應用程式開發。',
 '2013-09-01', '2017-06-30', 2);

-- 插入範例認證
INSERT INTO certifications (name, issuing_organization, issue_date, credential_id, credential_url, display_order) VALUES
('AWS Certified Developer - Associate', 'Amazon Web Services', '2023-01-15', 'AWS-123456', 'https://aws.amazon.com/verification', 1),
('Google UX Design Professional Certificate', 'Google', '2022-06-01', 'GUX-789012', 'https://coursera.org/verify', 2),
('Meta Front-End Developer Professional Certificate', 'Meta', '2021-12-01', 'META-345678', 'https://coursera.org/verify', 3);

-- ============================================
-- 創建視圖 (Views)
-- ============================================

-- 專案總覽視圖
CREATE OR REPLACE VIEW project_overview AS
SELECT 
    p.id,
    p.title,
    p.slug,
    p.short_description,
    p.project_type,
    p.status,
    p.is_featured,
    p.is_visible,
    p.view_count,
    p.created_at,
    p.updated_at,
    GROUP_CONCAT(s.name ORDER BY sk.display_order SEPARATOR ', ') as skills
FROM projects p
LEFT JOIN project_skills sk ON p.id = sk.project_id
LEFT JOIN skills s ON sk.skill_id = s.id
WHERE p.is_visible = TRUE
GROUP BY p.id
ORDER BY p.display_order, p.created_at DESC;

-- ============================================
-- 創建存儲過程 (Stored Procedures)
-- ============================================

-- 更新專案瀏覽次數
DELIMITER //
CREATE PROCEDURE increment_project_views(IN project_id_param INT)
BEGIN
    UPDATE projects 
    SET view_count = view_count + 1 
    WHERE id = project_id_param;
END //
DELIMITER ;

-- 插入聯絡訊息
DELIMITER //
CREATE PROCEDURE insert_contact_message(
    IN name_param VARCHAR(100),
    IN email_param VARCHAR(100),
    IN subject_param VARCHAR(200),
    IN message_param TEXT,
    IN ip_param VARCHAR(45)
)
BEGIN
    INSERT INTO contact_messages (name, email, subject, message, ip_address)
    VALUES (name_param, email_param, subject_param, message_param, ip_param);
END //
DELIMITER ;

-- ============================================
-- 創建觸發器 (Triggers)
-- ============================================

-- 自動記錄專案更新日誌
DELIMITER //
CREATE TRIGGER after_project_update
AFTER UPDATE ON projects
FOR EACH ROW
BEGIN
    INSERT INTO system_logs (action, entity_type, entity_id, old_value, new_value)
    VALUES ('UPDATE', 'project', NEW.id, 
            JSON_OBJECT('title', OLD.title, 'status', OLD.status),
            JSON_OBJECT('title', NEW.title, 'status', NEW.status));
END //
DELIMITER ;

-- 自動記錄聯絡訊息插入日誌
DELIMITER //
CREATE TRIGGER after_contact_insert
AFTER INSERT ON contact_messages
FOR EACH ROW
BEGIN
    INSERT INTO system_logs (action, entity_type, entity_id, new_value)
    VALUES ('CREATE', 'contact_message', NEW.id,
            JSON_OBJECT('name', NEW.name, 'email', NEW.email, 'subject', NEW.subject));
END //
DELIMITER ;