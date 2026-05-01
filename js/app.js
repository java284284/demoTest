// 主應用程式邏輯 - 動態渲染頁面內容
document.addEventListener('DOMContentLoaded', function() {
    // 初始化應用程式
    initApp();
});

async function initApp() {
    try {
        // 根據當前頁面加載對應的數據
        const currentPage = getCurrentPage();
        
        switch(currentPage) {
            case 'index':
                await loadHomePageData();
                break;
            case 'about':
                await loadAboutPageData();
                break;
            case 'skills':
                await loadSkillsPageData();
                break;
            case 'projects':
                await loadProjectsPageData();
                break;
            case 'experience':
                await loadExperiencePageData();
                break;
            case 'contact':
                await loadContactPageData();
                break;
        }
    } catch (error) {
        console.error('初始化應用程式時發生錯誤:', error);
        utils.showError('載入資料時發生錯誤，請稍後再試');
    }
}

// 獲取當前頁面名稱
function getCurrentPage() {
    const path = window.location.pathname;
    const page = path.split('/').pop().replace('.html', '') || 'index';
    return page;
}

// 加載首頁數據
async function loadHomePageData() {
    try {
        // 加載專案
        const projectsData = await apiService.getProjects({ size: 6, direction: 'asc' });
        const projects = projectsData.content || projectsData || [];
        renderProjects(projects);
        
        // 加載技能
        const skillsData = await apiService.getSkills();
        const skills = skillsData.content || skillsData || [];
        renderSkills(skills);
        
        // 加載經歷
        const experiencesData = await apiService.getExperiences({ size: 3 });
        const experiences = experiencesData.content || experiencesData || [];
        renderExperiences(experiences);
        
    } catch (error) {
        console.error('加載首頁數據失敗:', error);
        // 如果 API 失敗，使用靜態數據
        console.log('使用靜態數據顯示');
    }
}

// 渲染專案卡片
function renderProjects(projects) {
    const container = document.getElementById('projects-grid');
    if (!container || projects.length === 0) return;
    
    container.innerHTML = projects.map(project => `
        <div class="project-card ${project.featured ? 'featured' : ''}">
            <div class="project-image">
                <div class="image-placeholder">
                    <i class="${project.icon || 'fas fa-code'}"></i>
                </div>
                ${project.imageUrl ? `<img src="${utils.escapeHtml(project.imageUrl)}" alt="${utils.escapeHtml(project.name)}">` : ''}
                <div class="project-overlay">
                    ${project.demoUrl ? `<a href="${utils.escapeHtml(project.demoUrl)}" class="project-link" title="查看網站" target="_blank">
                        <i class="fas fa-external-link-alt"></i>
                    </a>` : ''}
                    ${project.repoUrl ? `<a href="${utils.escapeHtml(project.repoUrl)}" class="project-link" title="查看程式碼" target="_blank">
                        <i class="fab fa-github"></i>
                    </a>` : ''}
                </div>
            </div>
            <div class="project-content">
                <div class="project-tags">
                    ${project.tags ? project.tags.map(tag => `<span>${utils.escapeHtml(tag)}</span>`).join('') : ''}
                </div>
                <h3>${utils.escapeHtml(project.name)}</h3>
                <p>${utils.escapeHtml(project.description || '')}</p>
                <div class="project-meta">
                    ${project.startDate ? `<span><i class="fas fa-calendar"></i> ${utils.formatDateRange(project.startDate, project.endDate)}</span>` : ''}
                    ${project.client ? `<span><i class="fas fa-users"></i> 服務客戶：${utils.escapeHtml(project.client)}</span>` : ''}
                </div>
            </div>
        </div>
    `).join('');
}

// 渲染技能卡片
function renderSkills(skills) {
    const container = document.querySelector('.skills-grid');
    if (!container || skills.length === 0) return;
    
    // 按類別分組
    const skillGroups = {};
    skills.forEach(skill => {
        const category = skill.category || '其他';
        if (!skillGroups[category]) {
            skillGroups[category] = [];
        }
        skillGroups[category].push(skill);
    });
    
    container.innerHTML = Object.entries(skillGroups).map(([category, categorySkills]) => `
        <div class="skill-card">
            <div class="skill-icon">
                <i class="${getCategoryIcon(category)}"></i>
            </div>
            <h3>${utils.escapeHtml(category)}</h3>
            <p>${categorySkills.map(s => s.name).join('、')}</p>
            <div class="skill-tags">
                ${categorySkills.map(skill => `<span>${utils.escapeHtml(skill.name)}</span>`).join('')}
            </div>
        </div>
    `).join('');
}

// 獲取類別圖標
function getCategoryIcon(category) {
    const icons = {
        '前端開發': 'fab fa-html5',
        '後端開發': 'fas fa-server',
        '資料庫': 'fas fa-database',
        'UI/UX 設計': 'fas fa-palette',
        '行動開發': 'fas fa-mobile-alt',
        '雲端部署': 'fas fa-cloud',
        '其他': 'fas fa-code'
    };
    return icons[category] || 'fas fa-code';
}

// 渲染經歷
function renderExperiences(experiences) {
    const container = document.querySelector('.timeline');
    if (!container || experiences.length === 0) return;
    
    container.innerHTML = experiences.map(exp => `
        <div class="timeline-item">
            <div class="timeline-marker">
                <span class="timeline-year">${utils.formatDateRange(exp.startDate, exp.endDate)}</span>
            </div>
            <div class="timeline-content">
                <div class="timeline-card">
                    <h3>${utils.escapeHtml(exp.position)}</h3>
                    <h4>${utils.escapeHtml(exp.company)}</h4>
                    <p>${utils.escapeHtml(exp.description || '')}</p>
                    ${exp.skills ? `<div class="timeline-skills">
                        ${exp.skills.map(skill => `<span>${utils.escapeHtml(skill)}</span>`).join('')}
                    </div>` : ''}
                </div>
            </div>
        </div>
    `).join('');
}

// 加載關於頁面數據
async function loadAboutPageData() {
    try {
        // 加載教育背景
        const educationsData = await apiService.getEducations();
        const educations = educationsData.content || educationsData || [];
        renderEducations(educations);
        
        // 加載認證
        const certificationsData = await apiService.getCertifications();
        const certifications = certificationsData.content || certificationsData || [];
        renderCertifications(certifications);
        
    } catch (error) {
        console.error('加載關於頁面數據失敗:', error);
    }
}

// 渲染教育背景
function renderEducations(educations) {
    const container = document.querySelector('.education-grid');
    if (!container || educations.length === 0) return;
    
    container.innerHTML = educations.map(edu => `
        <div class="education-card">
            <div class="education-icon">
                <i class="fas fa-graduation-cap"></i>
            </div>
            <div class="education-content">
                <h3>${utils.escapeHtml(edu.degree)}</h3>
                <h4>${utils.escapeHtml(edu.school)} · ${utils.escapeHtml(edu.field)}</h4>
                ${edu.description ? `<p>${utils.escapeHtml(edu.description)}</p>` : ''}
                <span class="education-year">${utils.formatDateRange(edu.startDate, edu.endDate)}</span>
            </div>
        </div>
    `).join('');
}

// 渲染認證
function renderCertifications(certifications) {
    const container = document.querySelector('.cert-grid');
    if (!container || certifications.length === 0) return;
    
    container.innerHTML = certifications.map(cert => `
        <div class="cert-card">
            <div class="cert-icon">
                <i class="${cert.icon || 'fas fa-certificate'}"></i>
            </div>
            <div class="cert-content">
                <h4>${utils.escapeHtml(cert.name)}</h4>
                <p>${utils.escapeHtml(cert.issuer)}</p>
            </div>
        </div>
    `).join('');
}

// 加載技能頁面數據
async function loadSkillsPageData() {
    try {
        const skillsData = await apiService.getSkills();
        const skills = skillsData.content || skillsData || [];
        renderAllSkills(skills);
    } catch (error) {
        console.error('加載技能頁面數據失敗:', error);
    }
}

// 渲染所有技能（詳細版）
function renderAllSkills(skills) {
    const container = document.getElementById('all-skills-grid');
    if (!container) return;
    
    const skillGroups = {};
    skills.forEach(skill => {
        const category = skill.category || '其他';
        if (!skillGroups[category]) {
            skillGroups[category] = [];
        }
        skillGroups[category].push(skill);
    });
    
    container.innerHTML = Object.entries(skillGroups).map(([category, categorySkills]) => `
        <div class="skill-category-section">
            <h3><i class="${getCategoryIcon(category)}"></i> ${utils.escapeHtml(category)}</h3>
            <div class="skill-items">
                ${categorySkills.map(skill => `
                    <div class="skill-item">
                        <div class="skill-info">
                            <h4>${utils.escapeHtml(skill.name)}</h4>
                            ${skill.level ? `<div class="skill-level">
                                <div class="level-bar" style="width: ${skill.level}%"></div>
                            </div>` : ''}
                        </div>
                        ${skill.description ? `<p>${utils.escapeHtml(skill.description)}</p>` : ''}
                    </div>
                `).join('')}
            </div>
        </div>
    `).join('');
}

// 加載專案頁面數據
async function loadProjectsPageData() {
    try {
        const projectsData = await apiService.getProjects();
        const projects = projectsData.content || projectsData || [];
        renderAllProjects(projects);
    } catch (error) {
        console.error('加載專案頁面數據失敗:', error);
    }
}

// 渲染所有專案
function renderAllProjects(projects) {
    const container = document.getElementById('all-projects-grid');
    if (!container) return;
    
    container.innerHTML = projects.map(project => `
        <div class="project-card">
            <div class="project-image">
                <div class="image-placeholder">
                    <i class="${project.icon || 'fas fa-code'}"></i>
                </div>
                ${project.imageUrl ? `<img src="${utils.escapeHtml(project.imageUrl)}" alt="${utils.escapeHtml(project.name)}">` : ''}
                <div class="project-overlay">
                    ${project.demoUrl ? `<a href="${utils.escapeHtml(project.demoUrl)}" class="project-link" title="查看網站" target="_blank">
                        <i class="fas fa-external-link-alt"></i>
                    </a>` : ''}
                    ${project.repoUrl ? `<a href="${utils.escapeHtml(project.repoUrl)}" class="project-link" title="查看程式碼" target="_blank">
                        <i class="fab fa-github"></i>
                    </a>` : ''}
                </div>
            </div>
            <div class="project-content">
                <div class="project-tags">
                    ${project.tags ? project.tags.map(tag => `<span>${utils.escapeHtml(tag)}</span>`).join('') : ''}
                </div>
                <h3>${utils.escapeHtml(project.name)}</h3>
                <p>${utils.escapeHtml(project.description || '')}</p>
                <div class="project-meta">
                    ${project.startDate ? `<span><i class="fas fa-calendar"></i> ${utils.formatDateRange(project.startDate, project.endDate)}</span>` : ''}
                    ${project.client ? `<span><i class="fas fa-users"></i> 服務客戶：${utils.escapeHtml(project.client)}</span>` : ''}
                </div>
            </div>
        </div>
    `).join('');
}

// 加載經歷頁面數據
async function loadExperiencePageData() {
    try {
        const experiencesData = await apiService.getExperiences();
        const experiences = experiencesData.content || experiencesData || [];
        renderAllExperiences(experiences);
    } catch (error) {
        console.error('加載經歷頁面數據失敗:', error);
    }
}

// 渲染所有經歷
function renderAllExperiences(experiences) {
    const container = document.getElementById('all-experiences');
    if (!container) return;
    
    container.innerHTML = experiences.map(exp => `
        <div class="experience-card">
            <div class="experience-header">
                <h3>${utils.escapeHtml(exp.position)}</h3>
                <h4>${utils.escapeHtml(exp.company)}</h4>
                <span class="experience-period">${utils.formatDateRange(exp.startDate, exp.endDate)}</span>
            </div>
            <div class="experience-body">
                <p>${utils.escapeHtml(exp.description || '')}</p>
                ${exp.skills ? `<div class="experience-skills">
                    ${exp.skills.map(skill => `<span>${utils.escapeHtml(skill)}</span>`).join('')}
                </div>` : ''}
            </div>
        </div>
    `).join('');
}

// 加載聯絡頁面數據
async function loadContactPageData() {
    // 聯絡頁面主要是表單，不需要加載數據
    // 但可以在這裡添加聯絡資訊的動態加載
}

// 處理表單提交
function handleContactFormSubmit(formData) {
    return apiService.post('/contact', formData);
}

// 導出函數供其他模組使用
window.renderProjects = renderProjects;
window.renderSkills = renderSkills;
window.renderExperiences = renderExperiences;
window.renderEducations = renderEducations;
window.renderCertifications = renderCertifications;
window.handleContactFormSubmit = handleContactFormSubmit;