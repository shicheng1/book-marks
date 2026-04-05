<template>
  <div class="home-layout">
    <!-- Sidebar Navigation -->
    <aside class="sidebar">
      <div class="sidebar-header">
        <div class="sidebar-logo">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" class="logo-icon">
            <path d="M19 21l-7-5-7 5V5a2 2 0 0 1 2-2h10a2 2 0 0 1 2 2z"></path>
          </svg>
          <span class="gradient-text">BookmarkHub</span>
        </div>
      </div>
      
      <nav class="sidebar-nav">
        <router-link to="/" class="nav-item active">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <rect x="3" y="3" width="7" height="7"></rect>
            <rect x="14" y="3" width="7" height="7"></rect>
            <rect x="14" y="14" width="7" height="7"></rect>
            <rect x="3" y="14" width="7" height="7"></rect>
          </svg>
          <span>首页</span>
        </router-link>
        
        <router-link v-if="userStore.isLoggedIn" to="/bookmarks" class="nav-item">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <path d="M2 3h6a4 4 0 0 1 4 4v14a3 3 0 0 0-3-3H2z"></path>
            <path d="M22 3h-6a4 4 0 0 0-4 4v14a3 3 0 0 1 3-3h7z"></path>
          </svg>
          <span>书签管理</span>
        </router-link>
        
        <router-link v-if="userStore.isLoggedIn" to="/bookmark-view" class="nav-item">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <path d="M1 12s4-8 11-8 11 8 11 8-4 8-11 8-11-8-11-8z"></path>
            <circle cx="12" cy="12" r="3"></circle>
          </svg>
          <span>书签查看</span>
        </router-link>
        
        <router-link v-if="userStore.isLoggedIn" to="/user/profile" class="nav-item">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <path d="M20 21v-2a4 4 0 0 0-4-4H8a4 4 0 0 0-4 4v2"></path>
            <circle cx="12" cy="7" r="4"></circle>
          </svg>
          <span>个人资料</span>
        </router-link>
        
        <div class="divider"></div>
        
        <router-link v-if="!userStore.isLoggedIn" to="/login" class="nav-item">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <path d="M15 3h4a2 2 0 0 1 2 2v14a2 2 0 0 1-2 2h-4"></path>
            <polyline points="10 17 15 12 10 7"></polyline>
            <line x1="15" y1="12" x2="3" y2="12"></line>
          </svg>
          <span>登录</span>
        </router-link>
        
        <router-link v-if="!userStore.isLoggedIn" to="/register" class="nav-item">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <path d="M16 21v-2a4 4 0 0 0-4-4H5a4 4 0 0 0-4 4v2"></path>
            <circle cx="8.5" cy="7" r="4"></circle>
            <line x1="20" y1="8" x2="20" y2="14"></line>
            <line x1="23" y1="11" x2="17" y2="11"></line>
          </svg>
          <span>注册</span>
        </router-link>
        
        <button v-if="userStore.isLoggedIn" @click="logout" class="nav-item">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <path d="M9 21H5a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2h4"></path>
            <polyline points="16 17 21 12 16 7"></polyline>
            <line x1="21" y1="12" x2="9" y2="12"></line>
          </svg>
          <span>退出</span>
        </button>
      </nav>
    </aside>

    <!-- Main Content -->
    <main class="main-content">
      <!-- Top Navigation -->
      <header class="top-nav glassmorphism">
        <div class="search-box">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" class="search-icon">
            <circle cx="11" cy="11" r="8"></circle>
            <path d="M21 21l-4.35-4.35"></path>
          </svg>
          <input type="text" placeholder="搜索书签..." class="input search-input">
        </div>
        
        <div class="nav-actions">
          <button class="btn btn-ghost tooltip" data-tooltip="切换主题">
            <svg v-if="themeStore.isDark" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <circle cx="12" cy="12" r="5"></circle>
              <line x1="12" y1="1" x2="12" y2="3"></line>
              <line x1="12" y1="21" x2="12" y2="23"></line>
              <line x1="4.22" y1="4.22" x2="5.64" y2="5.64"></line>
              <line x1="18.36" y1="18.36" x2="19.78" y2="19.78"></line>
              <line x1="1" y1="12" x2="3" y2="12"></line>
              <line x1="21" y1="12" x2="23" y2="12"></line>
            </svg>
            <svg v-else viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <path d="M21 12.79A9 9 0 1 1 11.21 3 7 7 0 0 0 21 12.79z"></path>
            </svg>
          </button>
          
          <div v-if="userStore.isLoggedIn" class="avatar avatar-sm tooltip" data-tooltip="个人资料">
            {{ userStore.user?.username?.charAt(0)?.toUpperCase() || 'U' }}
          </div>
        </div>
      </header>

      <!-- Page Content -->
      <div class="page-content">
        <!-- Welcome Section -->
        <section class="welcome-section animate-fade-in">
          <div class="welcome-header">
            <h1>管理您的<span class="gradient-text">数字世界</span></h1>
            <p class="text-secondary">一个优雅、智能的书签管理系统，帮助您收藏、分类、搜索和分享您喜爱的网页。</p>
          </div>
          
          <div class="action-bar">
            <button v-if="!userStore.isLoggedIn" @click="toLogin" class="btn btn-primary">
              <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" class="btn-icon">
                <line x1="5" y1="12" x2="19" y2="12"></line>
                <polyline points="12 5 19 12 12 19"></polyline>
              </svg>
              立即开始
            </button>
            <button v-else @click="toBookmarks" class="btn btn-primary">
              <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" class="btn-icon">
                <path d="M2 3h6a4 4 0 0 1 4 4v14a3 3 0 0 0-3-3H2z"></path>
                <path d="M22 3h-6a4 4 0 0 0-4 4v14a3 3 0 0 1 3-3h7z"></path>
              </svg>
              管理书签
            </button>
            <button class="btn btn-secondary">了解更多</button>
          </div>
        </section>

        <!-- Features Grid -->
        <section class="features-section">
          <h2 class="section-title">核心功能</h2>
          
          <div class="features-grid">
            <div class="feature-card card card-hover-lift animate-fade-in" style="animation-delay: 0.1s;">
              <div class="feature-icon blue">
                <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                  <path d="M12 2L2 7l10 5 10-5-10-5zM2 17l10 5 10-5M2 12l10 5 10-5"></path>
                </svg>
              </div>
              <h3>智能分类</h3>
              <p class="text-secondary">自动识别网页内容，智能分类整理您的书签</p>
            </div>
            
            <div class="feature-card card card-hover-lift animate-fade-in" style="animation-delay: 0.2s;">
              <div class="feature-icon purple">
                <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                  <circle cx="11" cy="11" r="8"></circle>
                  <path d="M21 21l-4.35-4.35"></path>
                </svg>
              </div>
              <h3>全文搜索</h3>
              <p class="text-secondary">支持标题、描述、标签等多维度搜索</p>
            </div>
            
            <div class="feature-card card card-hover-lift animate-fade-in" style="animation-delay: 0.3s;">
              <div class="feature-icon green">
                <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                  <path d="M4 12v8a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2v-8"></path>
                  <polyline points="16 6 12 2 8 6"></polyline>
                  <line x1="12" y1="2" x2="12" y2="15"></line>
                </svg>
              </div>
              <h3>云端同步</h3>
              <p class="text-secondary">多设备实时同步，随时随地访问您的书签</p>
            </div>
            
            <div class="feature-card card card-hover-lift animate-fade-in" style="animation-delay: 0.4s;">
              <div class="feature-icon orange">
                <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                  <path d="M17 21v-2a4 4 0 0 0-4-4H5a4 4 0 0 0-4 4v2"></path>
                  <circle cx="9" cy="7" r="4"></circle>
                  <path d="M23 21v-2a4 4 0 0 0-3-3.87"></path>
                  <path d="M16 3.13a4 4 0 0 1 0 7.75"></path>
                </svg>
              </div>
              <h3>分享协作</h3>
              <p class="text-secondary">一键分享书签，与团队高效协作</p>
            </div>
          </div>
        </section>

        <!-- Stats Section -->
        <section class="stats-section">
          <div class="stats-grid">
            <div class="stat-card card card-hover-scale animate-fade-in" style="animation-delay: 0.5s;">
              <div class="stat-value">10K+</div>
              <div class="stat-label text-secondary">活跃用户</div>
            </div>
            <div class="stat-card card card-hover-scale animate-fade-in" style="animation-delay: 0.6s;">
              <div class="stat-value">1M+</div>
              <div class="stat-label text-secondary">书签管理</div>
            </div>
            <div class="stat-card card card-hover-scale animate-fade-in" style="animation-delay: 0.7s;">
              <div class="stat-value">99.9%</div>
              <div class="stat-label text-secondary">服务可用性</div>
            </div>
          </div>
        </section>

        <!-- CTA Section -->
        <section class="cta-section card glassmorphism animate-fade-in" style="animation-delay: 0.8s;">
          <div class="cta-content">
            <h2>开始管理您的书签</h2>
            <p class="text-secondary">立即注册，体验智能书签管理的便捷</p>
          </div>
          <div class="cta-actions">
            <button v-if="!userStore.isLoggedIn" @click="toRegister" class="btn btn-primary">
              免费注册
            </button>
            <button v-else @click="toBookmarks" class="btn btn-primary">
              管理书签
            </button>
          </div>
        </section>
      </div>
    </main>
  </div>
</template>

<script setup>
import { useRouter } from 'vue-router'
import { useUserStore } from '../stores/user'
import { useThemeStore } from '../stores/theme'

const router = useRouter()
const userStore = useUserStore()
const themeStore = useThemeStore()

const toLogin = () => {
  router.push('/login')
}

const toRegister = () => {
  router.push('/register')
}

const toBookmarks = () => {
  router.push('/bookmarks')
}

const logout = () => {
  userStore.logout()
  router.push('/')
}

const toggleTheme = () => {
  themeStore.toggleTheme()
}
</script>

<style scoped>
.home-layout {
  display: flex;
  min-height: 100vh;
}

/* Main Content */
.main-content {
  flex: 1;
  margin-left: 260px;
  display: flex;
  flex-direction: column;
}

/* Top Navigation */
.top-nav {
  height: 64px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 var(--space-lg);
  position: sticky;
  top: 0;
  z-index: var(--z-sticky);
  transition: all var(--transition-normal);
}

.search-box {
  display: flex;
  align-items: center;
  gap: 10px;
  background: var(--bg-secondary);
  border: 1px solid var(--border-light);
  border-radius: var(--radius-md);
  padding: 8px 14px;
  width: 320px;
  transition: all var(--transition-normal);
}

.search-box:focus-within {
  border-color: var(--border-focus);
  box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.1);
  transform: translateY(-1px);
}

.search-icon {
  width: 18px;
  height: 18px;
  color: var(--text-muted);
  transition: all var(--transition-normal);
}

.search-box:focus-within .search-icon {
  color: var(--primary);
  transform: scale(1.1);
}

.search-input {
  border: none;
  background: transparent;
  padding: 0;
  font-size: 14px;
  color: var(--text-primary);
  width: 100%;
}

.search-input:focus {
  outline: none;
  box-shadow: none;
}

.search-input::placeholder {
  color: var(--text-muted);
}

.nav-actions {
  display: flex;
  align-items: center;
  gap: var(--space-md);
}

/* Page Content */
.page-content {
  flex: 1;
  padding: var(--space-xl);
  overflow-y: auto;
  background: var(--bg-gradient);
}

/* Welcome Section */
.welcome-section {
  margin-bottom: var(--space-2xl);
  padding: var(--space-3xl) var(--space-xl);
  background: var(--bg-gradient);
  border-radius: var(--radius-2xl);
  text-align: center;
  position: relative;
  overflow: hidden;
}

.welcome-section::before {
  content: '';
  position: absolute;
  top: -50%;
  left: -50%;
  width: 200%;
  height: 200%;
  background: radial-gradient(circle, rgba(59, 130, 246, 0.05) 0%, transparent 70%);
  animation: pulse 8s infinite;
}

.welcome-header {
  margin-bottom: var(--space-lg);
  position: relative;
  z-index: 1;
}

.welcome-header h1 {
  font-size: 48px;
  font-weight: 700;
  color: var(--text-primary);
  margin-bottom: var(--space-sm);
  line-height: 1.2;
}

.welcome-header p {
  font-size: 18px;
  max-width: 600px;
  margin: 0 auto;
  line-height: 1.6;
}

.action-bar {
  display: flex;
  gap: var(--space-md);
  justify-content: center;
  position: relative;
  z-index: 1;
  margin-top: var(--space-xl);
}

.btn-icon {
  width: 18px;
  height: 18px;
}

/* Features Section */
.features-section {
  margin-bottom: var(--space-2xl);
}

.section-title {
  font-size: 24px;
  font-weight: 600;
  color: var(--text-primary);
  margin-bottom: var(--space-lg);
  text-align: center;
}

.features-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
  gap: var(--space-lg);
}

.feature-card {
  padding: var(--space-xl);
  text-align: center;
  transition: all var(--transition-normal);
  position: relative;
  overflow: hidden;
}

.feature-card::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 4px;
  background: var(--primary-gradient);
  transform: scaleX(0);
  transition: transform var(--transition-normal);
}

.feature-card:hover::before {
  transform: scaleX(1);
}

.feature-icon {
  width: 64px;
  height: 64px;
  border-radius: var(--radius-xl);
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 0 auto var(--space-md);
  transition: all var(--transition-normal);
}

.feature-card:hover .feature-icon {
  transform: scale(1.1);
  box-shadow: var(--shadow-md);
}

.feature-icon svg {
  width: 28px;
  height: 28px;
}

.feature-icon.blue {
  background: var(--primary-soft);
  color: var(--primary);
}

.feature-icon.purple {
  background: var(--secondary-soft);
  color: var(--secondary);
}

.feature-icon.green {
  background: #d1fae5;
  color: #059669;
}

.feature-icon.orange {
  background: #fef3c7;
  color: #d97706;
}

.feature-card h3 {
  font-size: 18px;
  font-weight: 600;
  color: var(--text-primary);
  margin-bottom: var(--space-xs);
}

.feature-card p {
  font-size: 14px;
  line-height: 1.6;
  color: var(--text-secondary);
}

/* Stats Section */
.stats-section {
  margin-bottom: var(--space-2xl);
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: var(--space-lg);
}

.stat-card {
  padding: var(--space-xl);
  text-align: center;
  transition: all var(--transition-normal);
  position: relative;
  overflow: hidden;
}

.stat-card::after {
  content: '';
  position: absolute;
  bottom: 0;
  right: 0;
  width: 60px;
  height: 60px;
  background: var(--primary-gradient);
  opacity: 0.1;
  border-radius: var(--radius-full) 0 0 0;
  transition: all var(--transition-normal);
}

.stat-card:hover::after {
  width: 100%;
  height: 100%;
  opacity: 0.05;
}

.stat-value {
  font-size: 36px;
  font-weight: 700;
  color: var(--primary);
  margin-bottom: var(--space-xs);
  transition: all var(--transition-normal);
}

.stat-card:hover .stat-value {
  transform: scale(1.05);
}

.stat-label {
  font-size: 14px;
  font-weight: 500;
}

/* CTA Section */
.cta-section {
  margin-bottom: var(--space-xl);
  padding: var(--space-2xl);
  border-radius: var(--radius-xl);
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: var(--space-lg);
  position: relative;
  overflow: hidden;
}

.cta-section::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: var(--primary-gradient);
  opacity: 0.05;
  z-index: 0;
}

.cta-content {
  flex: 1;
  position: relative;
  z-index: 1;
}

.cta-content h2 {
  font-size: 24px;
  font-weight: 600;
  color: var(--text-primary);
  margin-bottom: var(--space-sm);
}

.cta-content p {
  font-size: 16px;
  color: var(--text-secondary);
}

.cta-actions {
  position: relative;
  z-index: 1;
}

/* Responsive */
@media (max-width: 1024px) {
  .main-content {
    margin-left: 0;
  }
  
  .stats-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .welcome-header h1 {
    font-size: 36px;
  }
  
  .cta-section {
    flex-direction: column;
    text-align: center;
  }
}

@media (max-width: 768px) {
  .search-box {
    width: 200px;
  }
  
  .page-content {
    padding: var(--space-lg);
  }
  
  .welcome-section {
    padding: var(--space-2xl) var(--space-md);
  }
  
  .welcome-header h1 {
    font-size: 28px;
  }
  
  .welcome-header p {
    font-size: 16px;
  }
  
  .action-bar {
    flex-direction: column;
    align-items: center;
  }
  
  .features-grid {
    grid-template-columns: 1fr;
  }
  
  .stats-grid {
    grid-template-columns: 1fr;
  }
  
  .cta-section {
    padding: var(--space-xl);
  }
  
  .cta-content h2 {
    font-size: 20px;
  }
}

@media (max-width: 480px) {
  .search-box {
    width: 150px;
  }
  
  .welcome-header h1 {
    font-size: 24px;
  }
  
  .feature-card {
    padding: var(--space-lg);
  }
  
  .stat-card {
    padding: var(--space-lg);
  }
}
</style>
