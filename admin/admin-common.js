// ===== 後台管理系統共用 JavaScript =====

// 檢查登入狀態（login.html 不需要檢查）
if (!window.location.pathname.includes('login.html') && !localStorage.getItem('authToken')) {
    window.location.href = 'login.html';
}

// HTML 轉義
function esc(str) {
    if (!str) return '';
    return String(str)
        .replace(/&/g, '&amp;')
        .replace(/</g, '&lt;')
        .replace(/>/g, '&gt;')
        .replace(/"/g, '&quot;');
}

// 日期格式化
function formatDate(dateStr) {
    if (!dateStr) return '-';
    const d = new Date(dateStr);
    return `${d.getFullYear()}/${String(d.getMonth()+1).padStart(2,'0')}/${String(d.getDate()).padStart(2,'0')}`;
}

// 日期範圍格式化
function formatDateRange(start, end) {
    if (!start) return '-';
    const fmt = d => {
        const date = new Date(d);
        return `${date.getFullYear()} 年 ${date.getMonth()+1} 月`;
    };
    return `${fmt(start)} ～ ${end ? fmt(end) : '至今'}`;
}

// 顯示 Loading
function showLoading() {
    const el = document.getElementById('loadingOverlay');
    if (el) el.style.display = 'flex';
}

// 隱藏 Loading
function hideLoading() {
    const el = document.getElementById('loadingOverlay');
    if (el) el.style.display = 'none';
}

// Toast 通知
function showToast(message, type = 'info') {
    let toast = document.getElementById('adminToast');
    if (!toast) {
        toast = document.createElement('div');
        toast.id = 'adminToast';
        toast.className = 'toast';
        document.body.appendChild(toast);
    }
    const icons = { success: 'fa-check-circle', error: 'fa-exclamation-circle', info: 'fa-info-circle' };
    toast.innerHTML = `<i class="fas ${icons[type] || icons.info}"></i> ${message}`;
    toast.className = `toast ${type} show`;
    setTimeout(() => { toast.className = 'toast'; }, 3500);
}

// 登出
function logout() {
    if (confirm('確定要登出嗎？')) {
        localStorage.removeItem('authToken');
        window.location.href = 'login.html';
    }
}

// 切換 Sidebar（手機版）
function toggleSidebar() {
    const sidebar = document.getElementById('sidebar');
    if (sidebar) sidebar.classList.toggle('open');
}
