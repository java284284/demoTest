// API 服務層 - 統一管理所有 API 調用
const API_CONFIG = {
    baseURL: 'http://localhost:8080/api',
    timeout: 10000,
    headers: {
        'Content-Type': 'application/json'
    }
};

// API 服務類
class APIService {
    constructor() {
        this.baseURL = API_CONFIG.baseURL;
        this.token = localStorage.getItem('authToken');
    }

    // 設置認證令牌
    setAuthToken(token) {
        this.token = token;
        localStorage.setItem('authToken', token);
    }

    // 移除認證令牌
    removeAuthToken() {
        this.token = null;
        localStorage.removeItem('authToken');
    }

    // 獲取請求頭
    getHeaders() {
        const headers = { ...API_CONFIG.headers };
        if (this.token) {
            headers['Authorization'] = `Bearer ${this.token}`;
        }
        return headers;
    }

    // 通用請求方法
    async request(endpoint, options = {}) {
        const url = `${this.baseURL}${endpoint}`;
        const config = {
            ...options,
            headers: {
                ...this.getHeaders(),
                ...options.headers
            }
        };

        try {
            const response = await fetch(url, config);
            
            // 處理錯誤響應
            if (!response.ok) {
                if (response.status === 401) {
                    this.removeAuthToken();
                    window.location.href = 'admin/login.html';
                    throw new Error('未授權，請重新登入');
                }
                const errorData = await response.json().catch(() => ({}));
                throw new Error(errorData.message || `請求失敗: ${response.status}`);
            }

            // 處理無內容響應
            if (response.status === 204) {
                return null;
            }

            return await response.json();
        } catch (error) {
            console.error('API 請求錯誤:', error);
            throw error;
        }
    }

    // GET 請求
    async get(endpoint, params = {}) {
        const queryString = new URLSearchParams(params).toString();
        const url = queryString ? `${endpoint}?${queryString}` : endpoint;
        return await this.request(url, { method: 'GET' });
    }

    // POST 請求
    async post(endpoint, data) {
        return await this.request(endpoint, {
            method: 'POST',
            body: JSON.stringify(data)
        });
    }

    // PUT 請求
    async put(endpoint, data) {
        return await this.request(endpoint, {
            method: 'PUT',
            body: JSON.stringify(data)
        });
    }

    // DELETE 請求
    async delete(endpoint) {
        return await this.request(endpoint, { method: 'DELETE' });
    }

    // 文件上傳
    async upload(endpoint, formData) {
        const url = `${this.baseURL}${endpoint}`;
        const headers = this.getHeaders();
        delete headers['Content-Type']; // 讓瀏覽器自動設置

        try {
            const response = await fetch(url, {
                method: 'POST',
                headers,
                body: formData
            });

            if (!response.ok) {
                const errorData = await response.json().catch(() => ({}));
                throw new Error(errorData.message || '上傳失敗');
            }

            return await response.json();
        } catch (error) {
            console.error('上傳錯誤:', error);
            throw error;
        }
    }

    // 專案相關 API
    async getProjects(params = {}) {
        return await this.get('/projects', params);
    }

    async getProjectById(id) {
        return await this.get(`/projects/${id}`);
    }

    async createProject(data) {
        return await this.post('/projects', data);
    }

    async updateProject(id, data) {
        return await this.put(`/projects/${id}`, data);
    }

    async deleteProject(id) {
        return await this.delete(`/projects/${id}`);
    }

    // 技能相關 API
    async getSkills(params = {}) {
        return await this.get('/skills', params);
    }

    async getSkillById(id) {
        return await this.get(`/skills/${id}`);
    }

    async createSkill(data) {
        return await this.post('/skills', data);
    }

    async updateSkill(id, data) {
        return await this.put(`/skills/${id}`, data);
    }

    async deleteSkill(id) {
        return await this.delete(`/skills/${id}`);
    }

    // 經歷相關 API
    async getExperiences(params = {}) {
        return await this.get('/experiences', params);
    }

    async getExperienceById(id) {
        return await this.get(`/experiences/${id}`);
    }

    async createExperience(data) {
        return await this.post('/experiences', data);
    }

    async updateExperience(id, data) {
        return await this.put(`/experiences/${id}`, data);
    }

    async deleteExperience(id) {
        return await this.delete(`/experiences/${id}`);
    }

    // 教育相關 API
    async getEducations(params = {}) {
        return await this.get('/educations', params);
    }

    async getEducationById(id) {
        return await this.get(`/educations/${id}`);
    }

    async createEducation(data) {
        return await this.post('/educations', data);
    }

    async updateEducation(id, data) {
        return await this.put(`/educations/${id}`, data);
    }

    async deleteEducation(id) {
        return await this.delete(`/educations/${id}`);
    }

    // 認證相關 API
    async getCertifications(params = {}) {
        return await this.get('/certifications', params);
    }

    async getCertificationById(id) {
        return await this.get(`/certifications/${id}`);
    }

    async createCertification(data) {
        return await this.post('/certifications', data);
    }

    async updateCertification(id, data) {
        return await this.put(`/certifications/${id}`, data);
    }

    async deleteCertification(id) {
        return await this.delete(`/certifications/${id}`);
    }

    // 聯絡訊息相關 API
    async getContactMessages(params = {}) {
        return await this.get('/contact-messages', params);
    }

    async updateContactMessageStatus(id, status) {
        return await this.put(`/contact-messages/${id}/status`, { status });
    }

    async deleteContactMessage(id) {
        return await this.delete(`/contact-messages/${id}`);
    }

    // 用戶認證 API
    async login(username, password) {
        const response = await this.request('/auth/login', {
            method: 'POST',
            body: JSON.stringify({ username, password })
        });
        if (response.token) {
            this.setAuthToken(response.token);
        }
        return response;
    }

    async logout() {
        this.removeAuthToken();
    }

    async getCurrentUser() {
        return await this.get('/auth/me');
    }
}

// 導出單一實例
const apiService = new APIService();

// 工具函數
const utils = {
    // 顯示加載中
    showLoading(containerId = 'loading') {
        const loading = document.getElementById(containerId);
        if (loading) {
            loading.style.display = 'flex';
        }
    },

    // 隱藏加載中
    hideLoading(containerId = 'loading') {
        const loading = document.getElementById(containerId);
        if (loading) {
            loading.style.display = 'none';
        }
    },

    // 顯示錯誤訊息
    showError(message, containerId = 'error-message') {
        const errorDiv = document.getElementById(containerId);
        if (errorDiv) {
            errorDiv.textContent = message;
            errorDiv.style.display = 'block';
            setTimeout(() => {
                errorDiv.style.display = 'none';
            }, 5000);
        } else {
            alert(message);
        }
    },

    // 格式化日期
    formatDate(dateString) {
        const options = { year: 'numeric', month: 'long', day: 'numeric' };
        return new Date(dateString).toLocaleDateString('zh-TW', options);
    },

    // 格式化日期範圍
    formatDateRange(startDate, endDate) {
        const start = new Date(startDate).toLocaleDateString('zh-TW', { 
            year: 'numeric', 
            month: 'long' 
        });
        
        if (!endDate || endDate === '至今' || endDate === 'Present') {
            return `${start} - 至今`;
        }
        
        const end = new Date(endDate).toLocaleDateString('zh-TW', { 
            year: 'numeric', 
            month: 'long' 
        });
        return `${start} - ${end}`;
    },

    // 防 XSS 攻擊
    escapeHtml(text) {
        const div = document.createElement('div');
        div.textContent = text;
        return div.innerHTML;
    }
};

// 導出工具函數
window.utils = utils;
window.apiService = apiService;