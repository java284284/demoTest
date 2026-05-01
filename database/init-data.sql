-- ============================================
-- 作品集網站初始數據腳本
-- 用於初始化資料庫並插入範例數據
-- ============================================

-- 使用資料庫
USE portfolio_db;

-- ============================================
-- 1. 插入預設管理員用戶
-- ============================================
-- 密碼: admin123 (使用 BCrypt 加密)
INSERT INTO users (username, password, email, full_name, role, enabled, created_at, updated_at)
VALUES ('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lqkkO9QS3TzCjH3rS', 
        'admin@example.com', '系統管理員', 'ADMIN', true, NOW(), NOW())
ON DUPLICATE KEY UPDATE username = username;

-- ============================================
-- 2. 插入技能類別和技能
-- ============================================
-- 前端開發技能
INSERT INTO skills (name, category, level, description, icon, display_order, created_at) VALUES
('HTML5', '前端開發', 95, '語意化 HTML、無障礙網頁', 'fab fa-html5', 1, NOW()),
('CSS3', '前端開發', 90, 'Flexbox、Grid、動畫、RWD', 'fab fa-css3-alt', 2, NOW()),
('JavaScript', '前端開發', 92, 'ES6+、非同步程式設計、設計模式', 'fab fa-js', 3, NOW()),
('TypeScript', '前端開發', 85, '型別系統、泛型、模組化開發', 'fas fa-code', 4, NOW()),
('React', '前端開發', 88, 'Hooks、Redux、Next.js', 'fab fa-react', 5, NOW()),
('Vue.js', '前端開發', 80, 'Vue 3、Vuex、Nuxt.js', 'fab fa-vuejs', 6, NOW()),
('Tailwind CSS', '前端開發', 85, 'Utility-first CSS 框架', 'fas fa-wind', 7, NOW()),
('Bootstrap', '前端開發', 80, '響應式網頁框架', 'fab fa-bootstrap', 8, NOW())
ON DUPLICATE KEY UPDATE name = name;

-- 後端開發技能
INSERT INTO skills (name, category, level, description, icon, display_order, created_at) VALUES
('Node.js', '後端開發', 85, 'Express、Koa、非同步 I/O', 'fab fa-node-js', 1, NOW()),
('Java', '後端開發', 80, 'Spring Boot、Spring MVC、JPA', 'fab fa-java', 2, NOW()),
('Python', '後端開發', 75, 'Django、Flask、數據分析', 'fab fa-python', 3, NOW()),
('PHP', '後端開發', 70, 'Laravel、Symfony', 'fab fa-php', 4, NOW()),
('RESTful API', '後端開發', 90, 'API 設計、文件化、版本控制', 'fas fa-server', 5, NOW()),
('GraphQL', '後端開發', 75, '查詢語言、Apollo', 'fas fa-graphql', 6, NOW()),
('Microservices', '後端開發', 70, '服務架構、API Gateway', 'fas fa-network-wired', 7, NOW())
ON DUPLICATE KEY UPDATE name = name;

-- 資料庫技能
INSERT INTO skills (name, category, level, description, icon, display_order, created_at) VALUES
('MySQL', '資料庫', 85, '資料庫設計、最佳化、複寫', 'fas fa-database', 1, NOW()),
('PostgreSQL', '資料庫', 80, '進階查詢、延伸功能', 'fas fa-database', 2, NOW()),
('MongoDB', '資料庫', 75, 'NoSQL、文件導向資料庫', 'fas fa-database', 3, NOW()),
('Redis', '資料庫', 80, '快取、訊息佇列', 'fas fa-memory', 4, NOW()),
('Elasticsearch', '資料庫', 70, '全文搜尋、日誌分析', 'fas fa-search', 5, NOW())
ON DUPLICATE KEY UPDATE name = name;

-- UI/UX 設計技能
INSERT INTO skills (name, category, level, description, icon, display_order, created_at) VALUES
('Figma', 'UI/UX 設計', 90, '介面設計、原型製作、協作', 'fab fa-figma', 1, NOW()),
('Adobe XD', 'UI/UX 設計', 80, '互動設計、原型', 'fas fa-pen-nib', 2, NOW()),
('Photoshop', 'UI/UX 設計', 75, '影像編輯、圖形設計', 'fas fa-image', 3, NOW()),
('Illustrator', 'UI/UX 設計', 70, '向量圖形、Logo 設計', 'fas fa-bezier-curve', 4, NOW()),
('Wireframing', 'UI/UX 設計', 85, '線框圖、資訊架構', 'fas fa-sitemap', 5, NOW()),
('User Research', 'UI/UX 設計', 75, '使用者訪談、問卷調查', 'fas fa-users', 6, NOW())
ON DUPLICATE KEY UPDATE name = name;

-- 行動開發技能
INSERT INTO skills (name, category, level, description, icon, display_order, created_at) VALUES
('React Native', '行動開發', 80, '跨平台行動應用開發', 'fab fa-react', 1, NOW()),
('Flutter', '行動開發', 75, 'Dart、跨平台框架', 'fas fa-mobile-alt', 2, NOW()),
('iOS Development', '行動開發', 70, 'Swift、SwiftUI', 'fab fa-apple', 3, NOW()),
('Android Development', '行動開發', 65, 'Kotlin、Jetpack Compose', 'fab fa-android', 4, NOW())
ON DUPLICATE KEY UPDATE name = name;

-- 雲端部署技能
INSERT INTO skills (name, category, level, description, icon, display_order, created_at) VALUES
('AWS', '雲端部署', 85, 'EC2、S3、Lambda、RDS', 'fab fa-aws', 1, NOW()),
('Docker', '雲端部署', 85, '容器化、Docker Compose', 'fab fa-docker', 2, NOW()),
('Kubernetes', '雲端部署', 75, '容器編排、 Helm', 'fas fa-dharmachakra', 3, NOW()),
('CI/CD', '雲端部署', 80, 'GitHub Actions、Jenkins', 'fas fa-infinity', 4, NOW()),
('Nginx', '雲端部署', 80, '反向代理、負載平衡', 'fas fa-server', 5, NOW()),
('Linux', '雲端部署', 85, '伺服器管理、Shell Script', 'fab fa-linux', 6, NOW())
ON DUPLICATE KEY UPDATE name = name;

-- ============================================
-- 3. 插入專案範例
-- ============================================
INSERT INTO projects (name, slug, description, type, status, client, start_date, end_date, 
                     demo_url, repo_url, image_url, featured, display_order, view_count, created_at, updated_at) VALUES
('現代電商平台', 'modern-ecommerce-platform', 
 '完整的電商解決方案，包含商品管理、購物車、金流整合、會員系統等功能。支援多門市管理、庫存同步、訂單追蹤等進階功能。技術棧：React、Node.js、MongoDB、Stripe 金流。',
 'ecommerce', 'completed', '知名品牌電商', '2023-03-01', '2023-08-15',
 'https://demo-ecommerce.example.com', 'https://github.com/example/ecommerce', NULL, true, 1, 1250, NOW(), NOW()),

('企業管理儀表板', 'enterprise-dashboard',
 '為企業打造的數據分析平台，提供即時數據監控、報表生成、權限管理等功能。支援多租戶架構、自定義儀表板、數據匯出等特性。技術棧：Vue.js、Spring Boot、PostgreSQL、Redis。',
 'dashboard', 'completed', '科技公司', '2023-01-15', '2023-06-30',
 'https://demo-dashboard.example.com', 'https://github.com/example/dashboard', NULL, true, 2, 890, NOW(), NOW()),

('健康生活管理 App', 'health-management-app',
 '整合運動追蹤、飲食記錄、健康數據分析的行動應用。支援 Apple Health、Google Fit 整合，提供個人化健康建議和目標設定。技術棧：React Native、Node.js、MongoDB。',
 'mobile', 'completed', '新創公司', '2022-09-01', '2023-02-28',
 'https://demo-health.example.com', 'https://github.com/example/health-app', NULL, false, 3, 650, NOW(), NOW()),

('智慧餐廳點餐系統', 'smart-restaurant-system',
 '餐廳點餐與管理系統，包含顧客點餐、廚房顯示、庫存管理、報表分析等功能。支援QR Code點餐、線上支付、外送整合。技術棧：React、Node.js、MySQL、Socket.io。',
 'website', 'completed', '餐飲集團', '2023-05-01', '2023-10-15',
 'https://demo-restaurant.example.com', NULL, NULL, false, 4, 420, NOW(), NOW()),

('不動產管理平台', 'real-estate-platform',
 '不動產仲介管理平台，提供物件管理、客戶配對、合約管理、數據分析等功能。整合地圖服務、虛擬導覽、線上簽約等進階功能。技術棧：Next.js、Python、PostgreSQL。',
 'website', 'in_progress', '不動產公司', '2023-08-01', NULL,
 NULL, NULL, NULL, false, 5, 0, NOW(), NOW()),

('AI 客服聊天機器人', 'ai-chatbot',
 '基於自然語言處理的客服聊天機器人，支援多輪對話、意圖識別、情感分析。可整合多種通訊平台，提供 24/7 自動客服服務。技術棧：Python、TensorFlow、FastAPI。',
 'other', 'in_progress', '電商平台', '2023-09-01', NULL,
 NULL, NULL, NULL, false, 6, 0, NOW(), NOW())
ON DUPLICATE KEY UPDATE name = name;

-- 插入專案標籤
INSERT INTO project_tags (project_id, tag) 
SELECT id, 'React' FROM projects WHERE slug = 'modern-ecommerce-platform'
UNION ALL SELECT id, 'Node.js' FROM projects WHERE slug = 'modern-ecommerce-platform'
UNION ALL SELECT id, 'MongoDB' FROM projects WHERE slug = 'modern-ecommerce-platform'
UNION ALL SELECT id, '電商' FROM projects WHERE slug = 'modern-ecommerce-platform'
UNION ALL SELECT id, '金流整合' FROM projects WHERE slug = 'modern-ecommerce-platform'
ON DUPLICATE KEY UPDATE tag = tag;

-- ============================================
-- 4. 插入經歷範例
-- ============================================
INSERT INTO experiences (position, company, start_date, end_date, description, display_order, created_at) VALUES
('資深前端工程師', '科技股份有限公司', '2022-03-01', NULL,
 '負責公司核心產品的前端架構設計與開發，帶領 5 人團隊完成多個重要專案。推動技術棧升級，引入 React 和 TypeScript，提升開發效率 40%。建立前端元件庫和開發規範，提升程式碼品質和維護性。',
 1, NOW()),

('前端工程師', '創新網路公司', '2020-06-01', '2022-02-28',
 '參與電商平台開發，負責使用者介面開發和效能優化。與設計團隊緊密合作，實現高品質的使用者體驗，提升轉換率 25%。導入自動化測試，提升程式碼穩定度。',
 2, NOW()),

('初級工程師', '數位解決方案公司', '2019-07-01', '2020-05-31',
 '參與多個客戶專案的開發，累積了紮實的網頁開發基礎。學習並實踐敏捷開發方法，與團隊合作交付高品質的解決方案。負責維護和優化現有系統。',
 3, NOW())
ON DUPLICATE KEY UPDATE position = position;

-- ============================================
-- 5. 插入教育背景範例
-- ============================================
INSERT INTO educations (degree, school, field, start_date, end_date, description, display_order, created_at) VALUES
('碩士', '國立台灣大學', '資訊工程學系', '2017-09-01', '2019-06-30',
 '研究領域：人機互動、使用者體驗設計。論文主題：基於深度學習的使用者行為預測模型。',
 1, NOW()),

('學士', '國立台灣科技大學', '資訊管理學系', '2013-09-01', '2017-06-30',
 '主修資訊系統開發，輔修設計相關課程。畢業製作：智慧型購物推薦系統。',
 2, NOW())
ON DUPLICATE KEY UPDATE degree = degree;

-- ============================================
-- 6. 插入認證範例
-- ============================================
INSERT INTO certifications (name, issuer, issue_date, expiry_date, credential_id, credential_url, icon, display_order, created_at) VALUES
('AWS Certified Developer - Associate', 'Amazon Web Services', '2023-01-15', '2026-01-15',
 'AWS-CDA-12345', 'https://aws.amazon.com/verification', 'fab fa-aws', 1, NOW()),

('Google UX Design Professional Certificate', 'Google', '2022-08-20', NULL,
 'GOOGLE-UX-67890', 'https://coursera.org/verify', 'fab fa-google', 2, NOW()),

('Meta Front-End Developer Professional Certificate', 'Meta', '2022-12-10', NULL,
 'META-FE-11111', 'https://coursera.org/verify', 'fab fa-meta', 3, NOW()),

('Oracle Certified Professional, Java SE 11 Developer', 'Oracle', '2021-05-25', NULL,
 'ORACLE-JAVA-22222', 'https://oracle.com/certification', 'fab fa-java', 4, NOW())
ON DUPLICATE KEY UPDATE name = name;

-- ============================================
-- 7. 插入聯絡訊息範例（測試用）
-- ============================================
INSERT INTO contact_messages (name, email, subject, message, status, ip_address, user_agent, created_at, updated_at) VALUES
('王小明', 'wang@example.com', '專案合作諮詢', 
 '您好，我們公司對您的作品集印象深刻，希望能與您合作開發新的電商平台。請問您目前是否有接案的檔期？預計專案規模約 3-6 個月。',
 'unread', '192.168.1.100', 'Mozilla/5.0', NOW(), NOW()),

('李大華', 'li@company.com', '技術顧問服務',
 '我們是一家新創公司，正在尋找有經驗的前端工程師擔任技術顧問。希望能協助我們建立前端架構和開發流程。',
 'read', '192.168.1.101', 'Chrome/91.0', NOW(), NOW()),

('張美美', 'zhang@design.tw', 'UI/UX 設計合作',
 '我是一名 UI/UX 設計師，看到您的作品集後很想與您合作。我們在設計理念上很契合，希望能一起接一些有趣的專案。',
 'unread', '192.168.1.102', 'Firefox/89.0', NOW(), NOW())
ON DUPLICATE KEY UPDATE name = name;

-- ============================================
-- 8. 插入系統日誌範例
-- ============================================
INSERT INTO system_logs (action_type, entity_type, entity_id, description, user_id, ip_address, user_agent, created_at) VALUES
('CREATE', 'PROJECT', 1, '創建專案：現代電商平台', 1, '127.0.0.1', 'System', NOW()),
('CREATE', 'SKILL', 1, '批量匯入技能資料', 1, '127.0.0.1', 'System', NOW()),
('CREATE', 'EXPERIENCE', 1, '批量匯入經歷資料', 1, '127.0.0.1', 'System', NOW()),
('CREATE', 'EDUCATION', 1, '批量匯入教育資料', 1, '127.0.0.1', 'System', NOW()),
('CREATE', 'CERTIFICATION', 1, '批量匯入認證資料', 1, '127.0.0.1', 'System', NOW())
ON DUPLICATE KEY UPDATE action_type = action_type;

-- ============================================
-- 完成提示
-- ============================================
SELECT '✅ 初始數據匯入完成！' as message,
       CONCAT(
         '管理員帳號: admin / admin123\n',
         '技能總數: ', (SELECT COUNT(*) FROM skills), '\n',
         '專案總數: ', (SELECT COUNT(*) FROM projects), '\n',
         '經歷總數: ', (SELECT COUNT(*) FROM experiences), '\n',
         '教育總數: ', (SELECT COUNT(*) FROM educations), '\n',
         '認證總數: ', (SELECT COUNT(*) FROM certifications)
       ) as details;