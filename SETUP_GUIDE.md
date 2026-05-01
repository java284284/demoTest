# 作品集網站系統 - 安裝與設定指南

## 📋 系統概述

這是一個完整的作品集網站系統，包含：
- **前台展示網站**：響應式設計的作品集網站
- **後台管理系統**：完整的内容管理功能
- **RESTful API**：Spring Boot 後端服務
- **資料庫**：MySQL 儲存

## 🚀 快速開始

### 1. 環境需求

- **Java** 11+
- **Node.js** 14+ (可選，用於前端開發)
- **MySQL** 8.0+ 或 MariaDB 10.5+
- **Maven** 3.6+

### 2. 資料庫設定

#### 2.1 建立資料庫

```sql
CREATE DATABASE portfolio_db 
CHARACTER SET utf8mb4 
COLLATE utf8mb4_unicode_ci;

CREATE USER 'portfolio_user'@'localhost' IDENTIFIED BY 'your_password';
GRANT ALL PRIVILEGES ON portfolio_db.* TO 'portfolio_user'@'localhost';
FLUSH PRIVILEGES;
```

#### 2.2 執行資料庫腳本

```bash
# 進入資料庫目錄
cd database

# 執行 schema 腳本建立資料表
mysql -u portfolio_user -p portfolio_db < schema.sql

# 執行初始數據腳本（可選）
mysql -u portfolio_user -p portfolio_db < init-data.sql
```

#### 2.3 修改資料庫配置

編輯 `src/main/resources/application.yml`：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/portfolio_db?useSSL=false&serverTimezone=Asia/Taipei
    username: portfolio_user  # 修改為你的使用者名稱
    password: your_password   # 修改為你的密碼
```

### 3. 啟動後端服務

```bash
# 編譯專案
mvn clean compile

# 執行應用程式
mvn spring-boot:run

# 或者打包成 JAR 執行
mvn clean package
java -jar target/portfolio-backend-1.0.0.jar
```

應用程式將在以下網址啟動：
- **API**: http://localhost:8080/api
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **API 文件**: http://localhost:8080/v3/api-docs

### 4. 設定前台網站

#### 4.1 配置 API 端點

編輯 `js/api-service.js`：

```javascript
const API_CONFIG = {
    baseURL: 'http://localhost:8080/api',  // 確保與後端服務一致
    timeout: 10000,
    headers: {
        'Content-Type': 'application/json'
    }
};
```

#### 4.2 啟動前台網站

你可以使用任何靜態檔案伺服器：

**使用 Python：**
```bash
# Python 3
python -m http.server 3000

# Python 2
python -m SimpleHTTPServer 3000
```

**使用 Node.js：**
```bash
npx serve .
```

**使用 VS Code Live Server：**
安裝 Live Server 擴充功能，然後右鍵點擊 `index.html` 選擇 "Open with Live Server"

前台網站將在：http://localhost:3000

### 5. 使用後台管理系統

#### 5.1 登入後台

訪問：http://localhost:3000/admin/login.html

**預設管理員帳號：**
- 使用者名稱：`admin`
- 密碼：`admin123`

⚠️ **重要：** 首次登入後請立即修改密碼！

#### 5.2 後台功能

後台管理系統提供以下功能：
- **儀表板**：查看系統概覽和統計數據
- **專案管理**：新增、編輯、刪除作品集專案
- **技能管理**：管理專業技能列表
- **經歷管理**：管理工作和專案經歷
- **教育管理**：管理學歷和認證
- **聯絡訊息**：查看和管理訪客留言

## 📁 專案結構

```
portfolio/
├── index.html              # 前台首頁
├── about.html              # 關於頁面
├── skills.html             # 技能頁面（需創建）
├── projects.html           # 專案頁面（需創建）
├── experience.html         # 經歷頁面（需創建）
├── contact.html            # 聯絡頁面（需創建）
├── styles.css              # 全局樣式
├── script.js               # 前台 JavaScript
├── js/
│   ├── api-service.js      # API 服務層
│   ├── app.js              # 主應用程式邏輯
│   └── admin/              # 後台管理模組（可選）
├── admin/
│   ├── index.html          # 後台儀表板
│   ├── login.html          # 後台登入
│   ├── projects.html       # 專案管理
│   ├── skills.html         # 技能管理（需創建）
│   ├── experiences.html    # 經歷管理（需創建）
│   ├── educations.html     # 教育管理（需創建）
│   ├── certifications.html # 認證管理（需創建）
│   └── messages.html       # 聯絡訊息管理（需創建）
├── database/
│   ├── schema.sql          # 資料庫結構
│   ├── init-data.sql       # 初始數據
│   └── README.md           # 資料庫說明
├── src/                    # Spring Boot 後端
│   └── main/java/com/portfolio/
│       ├── controller/     # API 控制器
│       ├── service/        # 業務邏輯
│       ├── repository/     # 資料存取
│       └── entity/         # 資料模型
├── pom.xml                 # Maven 配置
└── application.yml         # 應用程式配置
```

## 🔧 常見問題排除

### 問題 1：後端啟動失敗

**錯誤訊息：** `Port 8080 already in use`

**解決方法：**
```bash
# 找出佔用 port 8080 的行程
lsof -i :8080

# 終止行程
kill -9 <PID>
```

### 問題 2：資料庫連接失敗

**錯誤訊息：** `Access denied for user`

**解決方法：**
1. 確認 MySQL 服務已啟動
2. 檢查 `application.yml` 中的使用者名稱和密碼
3. 確認資料庫和使用者已正確建立

### 問題 3：前台無法載入資料

**錯誤訊息：** `Failed to fetch` 或 `CORS error`

**解決方法：**
1. 確認後端服務已啟動
2. 檢查 `js/api-service.js` 中的 `baseURL` 是否正確
3. 確認 CORS 配置正確（已在 `CorsConfig.java` 中設定）

### 問題 4：圖片上傳失敗

**解決方法：**
1. 檢查 `application.yml` 中的上傳大小限制
2. 確保伺服器有足夠的儲存空間
3. 檢查檔案權限設定

## 🔐 安全性建議

### 1. 修改預設密碼

登入後台後立即修改管理員密碼。

### 2. 生產環境配置

在生產環境中：

```yaml
# application-prod.yml
spring:
  datasource:
    url: jdbc:mysql://your-production-db:3306/portfolio_db
    username: ${DB_USERNAME}  # 使用環境變數
    password: ${DB_PASSWORD}
  
  jpa:
    hibernate:
      ddl-auto: validate  # 不要使用 create
    show-sql: false

server:
  port: 8080
  servlet:
    context-path: /api
```

### 3. 啟用 HTTPS

在生產環境中務必使用 HTTPS：

```yaml
server:
  port: 8443
  ssl:
    key-store: classpath:keystore.p12
    key-store-password: your_password
    keyStoreType: PKCS12
    keyAlias: tomcat
```

## 📊 API 端點參考

### 公開端點（無需認證）

```
GET  /api/projects          # 獲取專案列表
GET  /api/projects/{id}     # 獲取專案詳情
GET  /api/skills            # 獲取技能列表
GET  /api/experiences       # 獲取經歷列表
GET  /api/educations        # 獲取教育列表
GET  /api/certifications    # 獲取認證列表
POST /api/contact           # 提交聯絡表單
```

### 需要認證的端點

```
POST /api/auth/login        # 登入
POST /api/projects          # 新增專案
PUT  /api/projects/{id}     # 更新專案
DELETE /api/projects/{id}   # 刪除專案
# ... 其他管理功能
```

## 🛠️ 開發指南

### 添加新的 API 端點

1. 在 `src/main/java/com/portfolio/controller/` 創建新的控制器
2. 定義 API 端點和方法
3. 在 `src/main/java/com/portfolio/service/` 實現業務邏輯
4. 使用 Swagger 註解添加 API 文件

### 修改前台顯示

1. 編輯對應的 HTML 檔案
2. 在 `js/app.js` 中添加或修改渲染邏輯
3. 在 `styles.css` 中調整樣式

### 擴展後台功能

1. 在 `admin/` 目錄下創建新的管理頁面
2. 使用現有的樣式和元件保持一致性
3. 呼叫 API 服務層進行資料操作

## 📞 支援與協助

如果在安裝或使用過程中遇到問題：

1. 檢查本文件是否有解答
2. 查看應用程式日誌（`logs/` 目錄）
3. 檢查資料庫錯誤訊息
4. 參考 Swagger API 文件

## 📝 版本資訊

- **系統版本**：1.0.0
- **Spring Boot**：2.7.x
- **MySQL**：8.0+
- **前端**：原生 HTML/CSS/JavaScript

---

**祝您使用愉快！** 🎉

如有任何問題或建議，歡迎聯繫我們。