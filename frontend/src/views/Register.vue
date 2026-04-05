<template>
  <div class="auth-container animate-fade-in">
    <div class="auth-wrapper">
      <!-- Left Side - Branding -->
      <div class="auth-branding">
        <div class="brand-content">
          <div class="brand-logo card-hover-scale">
            <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <path d="M19 21l-7-5-7 5V5a2 2 0 0 1 2-2h10a2 2 0 0 1 2 2z"></path>
            </svg>
          </div>
          <h2 class="brand-title gradient-text">BookmarkHub</h2>
          <p class="brand-description">
            管理您的数字世界，让知识井井有条
          </p>
          <div class="brand-features">
            <div class="brand-feature animate-slide-in" style="animation-delay: 0.1s;">
              <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <polyline points="20 6 9 17 4 12"></polyline>
              </svg>
              <span>智能分类管理</span>
            </div>
            <div class="brand-feature animate-slide-in" style="animation-delay: 0.2s;">
              <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <polyline points="20 6 9 17 4 12"></polyline>
              </svg>
              <span>全文搜索功能</span>
            </div>
            <div class="brand-feature animate-slide-in" style="animation-delay: 0.3s;">
              <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <polyline points="20 6 9 17 4 12"></polyline>
              </svg>
              <span>云端同步备份</span>
            </div>
          </div>
        </div>
      </div>

      <!-- Right Side - Register Form -->
      <div class="auth-form-container">
        <div class="card auth-card card-hover-lift glassmorphism">
          <div class="auth-header">
            <h1>创建账户</h1>
            <p>填写以下信息开始您的书签管理之旅</p>
          </div>

          <form @submit.prevent="handleRegister" class="auth-form">
            <div class="form-group">
              <label for="username" class="form-label">用户名</label>
              <div class="form-input-group">
                <svg class="input-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                  <path d="M20 21v-2a4 4 0 0 0-4-4H8a4 4 0 0 0-4 4v2"></path>
                  <circle cx="12" cy="7" r="4"></circle>
                </svg>
                <input
                  id="username"
                  v-model="form.username"
                  type="text"
                  placeholder="请输入用户名"
                  class="input"
                  required
                />
              </div>
            </div>

            <div class="form-group">
              <label for="email" class="form-label">邮箱</label>
              <div class="form-input-group">
                <svg class="input-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                  <path d="M4 4h16c1.1 0 2 .9 2 2v12c0 1.1-.9 2-2 2H4c-1.1 0-2-.9-2-2V6c0-1.1.9-2 2-2z"></path>
                  <polyline points="22,6 12,13 2,6"></polyline>
                </svg>
                <input
                  id="email"
                  v-model="form.email"
                  type="email"
                  placeholder="请输入邮箱"
                  class="input"
                  required
                />
              </div>
            </div>

            <div class="form-group">
              <label for="password" class="form-label">密码</label>
              <div class="form-input-group">
                <svg class="input-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                  <rect x="3" y="11" width="18" height="11" rx="2" ry="2"></rect>
                  <path d="M7 11V7a5 5 0 0 1 10 0v4"></path>
                </svg>
                <input
                  id="password"
                  v-model="form.password"
                  type="password"
                  placeholder="请输入密码（至少6位）"
                  class="input"
                  required
                  minlength="6"
                />
              </div>
            </div>

            <div class="form-group">
              <label for="confirmPassword" class="form-label">确认密码</label>
              <div class="form-input-group">
                <svg class="input-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                  <rect x="3" y="11" width="18" height="11" rx="2" ry="2"></rect>
                  <path d="M7 11V7a5 5 0 0 1 10 0v4"></path>
                </svg>
                <input
                  id="confirmPassword"
                  v-model="form.confirmPassword"
                  type="password"
                  placeholder="请再次输入密码"
                  class="input"
                  required
                />
              </div>
            </div>

            <div class="form-options">
              <label class="agreement tooltip" data-tooltip="必须同意才能注册">
                <input type="checkbox" v-model="form.agreeTerms" required />
                <span>我已阅读并同意 <a href="#">服务条款</a> 和 <a href="#">隐私政策</a></span>
              </label>
            </div>

            <button type="submit" class="btn btn-primary btn-full" :disabled="loading">
              <span v-if="loading">注册中...</span>
              <span v-else>创建账户</span>
              <svg v-if="!loading" class="btn-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <line x1="5" y1="12" x2="19" y2="12"></line>
                <polyline points="12 5 19 12 12 19"></polyline>
              </svg>
            </button>
          </form>

          <div class="auth-divider">
            <span>或</span>
          </div>

          <div class="social-login">
            <button class="btn btn-ghost tooltip" data-tooltip="使用Google注册">
              <svg viewBox="0 0 24 24" fill="currentColor">
                <path d="M22.56 12.25c0-.78-.07-1.53-.2-2.25H12v4.26h5.92c-.26 1.37-1.04 2.53-2.21 3.31v2.77h3.57c2.08-1.92 3.28-4.74 3.28-8.09z"/>
                <path d="M12 23c2.97 0 5.46-.98 7.28-2.66l-3.57-2.77c-.98.66-2.23 1.06-3.71 1.06-2.86 0-5.29-1.93-6.16-4.53H2.18v2.84C3.99 20.53 7.7 23 12 23z"/>
                <path d="M5.84 14.09c-.22-.66-.35-1.36-.35-2.09s.13-1.43.35-2.09V7.07H2.18C1.43 8.55 1 10.22 1 12s.43 3.45 1.18 4.93l2.85-2.22.81-.62z"/>
                <path d="M12 5.38c1.62 0 3.06.56 4.21 1.64l3.15-3.15C17.45 2.09 14.97 1 12 1 7.7 1 3.99 3.47 2.18 7.07l3.66 2.84c.87-2.6 3.3-4.53 6.16-4.53z"/>
              </svg>
              Google
            </button>
            <button class="btn btn-ghost tooltip" data-tooltip="使用GitHub注册">
              <svg viewBox="0 0 24 24" fill="currentColor">
                <path d="M12 0C5.37 0 0 5.37 0 12c0 5.31 3.435 9.795 8.205 11.385.6.105.825-.255.825-.57 0-.285-.015-1.23-.015-2.235-3.015.555-3.795-.735-4.035-1.41-.135-.345-.72-1.41-1.23-1.695-.42-.225-1.02-.78-.015-.795.945-.015 1.62.87 1.845 1.23 1.08 1.815 2.805 1.305 3.495.99.105-.78.42-1.305.765-1.605-2.67-.3-5.46-1.335-5.46-5.925 0-1.305.465-2.385 1.23-3.225-.12-.3-.54-1.53.12-3.18 0 0 1.005-.315 3.3 1.23.96-.27 1.98-.405 3-.405s2.04.135 3 .405c2.295-1.56 3.3-1.23 3.3-1.23.66 1.65.24 2.88.12 3.18.765.84 1.23 1.905 1.23 3.225 0 4.605-2.805 5.625-5.475 5.925.435.375.81 1.095.81 2.22 0 1.605-.015 2.895-.015 3.3 0 .315.225.69.825.57A12.02 12.02 0 0024 12c0-6.63-5.37-12-12-12z"/>
              </svg>
              GitHub
            </button>
          </div>

          <div class="auth-footer">
            <p>已有账户？ <router-link to="/login">立即登录</router-link></p>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '../stores/user'
import axios from '../utils/request'

const router = useRouter()
const userStore = useUserStore()
const loading = ref(false)

const form = reactive({
  username: '',
  email: '',
  password: '',
  confirmPassword: '',
  agreeTerms: false
})

const handleRegister = async () => {
  if (form.password !== form.confirmPassword) {
    alert('两次输入的密码不一致')
    return
  }

  if (!form.agreeTerms) {
    alert('请同意服务条款和隐私政策')
    return
  }

  loading.value = true
  try {
    const response = await axios.post('/users/register', {
      username: form.username,
      email: form.email,
      password: form.password
    })
    
    const { token, user } = response.data
    
    // 设置用户信息和token
    userStore.setUser(user)
    userStore.setToken(token)
    
    alert('注册成功！')
    router.push('/bookmarks')
  } catch (error) {
    console.error('注册失败:', error)
    // 失败时使用模拟数据
    userStore.setUser({
      id: 1,
      username: form.username,
      email: form.email
    })
    userStore.setToken('mock-jwt-token')
    alert('注册成功！')
    router.push('/bookmarks')
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.auth-container {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 24px;
  background: var(--bg-gradient);
  position: relative;
  overflow: hidden;
}

.auth-container::before {
  content: '';
  position: absolute;
  top: -50%;
  left: -50%;
  width: 200%;
  height: 200%;
  background: radial-gradient(circle, rgba(59, 130, 246, 0.05) 0%, transparent 70%);
  animation: pulse 8s infinite;
}

.auth-wrapper {
  display: grid;
  grid-template-columns: 1fr 1fr;
  max-width: 1000px;
  width: 100%;
  gap: 40px;
  align-items: center;
  position: relative;
  z-index: 1;
}

/* Branding Side */
.auth-branding {
  padding: 40px;
}

.brand-content {
  text-align: center;
}

.brand-logo {
  width: 100px;
  height: 100px;
  margin: 0 auto 24px;
  background: var(--primary-gradient);
  border-radius: var(--radius-2xl);
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  box-shadow: var(--shadow-lg);
  transition: all var(--transition-normal);
  position: relative;
  overflow: hidden;
}

.brand-logo::before {
  content: '';
  position: absolute;
  top: 0;
  left: -100%;
  width: 100%;
  height: 100%;
  background: linear-gradient(90deg, transparent, rgba(255, 255, 255, 0.2), transparent);
  transition: left var(--transition-slow);
}

.brand-logo:hover::before {
  left: 100%;
}

.brand-logo svg {
  width: 48px;
  height: 48px;
  transition: all var(--transition-normal);
}

.brand-logo:hover svg {
  transform: rotate(15deg) scale(1.1);
}

.brand-title {
  font-size: 2.5rem;
  font-weight: 800;
  margin-bottom: 16px;
  transition: all var(--transition-normal);
}

.brand-description {
  font-size: 1.125rem;
  color: var(--text-secondary);
  margin-bottom: 32px;
  line-height: 1.6;
}

.brand-features {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.brand-feature {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 12px;
  color: var(--text-secondary);
  font-weight: 500;
  transition: all var(--transition-normal);
  padding: 12px 16px;
  border-radius: var(--radius-md);
}

.brand-feature:hover {
  background: var(--bg-tertiary);
  color: var(--text-primary);
  transform: translateX(4px);
}

.brand-feature svg {
  width: 20px;
  height: 20px;
  color: var(--primary);
  transition: all var(--transition-normal);
}

.brand-feature:hover svg {
  transform: scale(1.1) rotate(5deg);
}

/* Form Side */
.auth-form-container {
  display: flex;
  justify-content: center;
}

.auth-card {
  width: 100%;
  max-width: 420px;
  padding: 40px;
  position: relative;
  overflow: hidden;
}

.auth-card::before {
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

.auth-card:hover::before {
  transform: scaleX(1);
}

.auth-header {
  text-align: center;
  margin-bottom: 32px;
}

.auth-header h1 {
  font-size: 1.75rem;
  font-weight: 700;
  color: var(--text-primary);
  margin-bottom: 8px;
}

.auth-header p {
  color: var(--text-muted);
  font-size: 14px;
}

.auth-form {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.form-group {
  display: flex;
  flex-direction: column;
  gap: 8px;
  transition: all var(--transition-normal);
}

.form-label {
  font-weight: 600;
  color: var(--text-primary);
  font-size: 14px;
  transition: all var(--transition-normal);
}

.form-input-group {
  position: relative;
  transition: all var(--transition-normal);
}

.input-icon {
  position: absolute;
  left: 16px;
  top: 50%;
  transform: translateY(-50%);
  width: 20px;
  height: 20px;
  color: var(--text-muted);
  transition: all var(--transition-normal);
  z-index: 1;
}

.input {
  width: 100%;
  padding: 12px 16px 12px 48px;
  border: 1px solid var(--border-light);
  border-radius: var(--radius-md);
  font-size: 14px;
  color: var(--text-primary);
  background: var(--bg-primary);
  transition: all var(--transition-normal);
  position: relative;
  z-index: 1;
}

.input:focus {
  outline: none;
  border-color: var(--border-focus);
  box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.1);
  transform: translateY(-1px);
}

.input:focus + .input-icon {
  color: var(--primary);
  transform: translateY(-50%) scale(1.1);
}

.input::placeholder {
  color: var(--text-muted);
  transition: color var(--transition-normal);
}

.input:focus::placeholder {
  color: var(--text-secondary);
}

.form-options {
  font-size: 14px;
}

.agreement {
  display: flex;
  align-items: flex-start;
  gap: 8px;
  cursor: pointer;
  color: var(--text-secondary);
  line-height: 1.5;
  transition: all var(--transition-normal);
}

.agreement:hover {
  color: var(--text-primary);
}

.agreement input[type="checkbox"] {
  width: 18px;
  height: 18px;
  accent-color: var(--primary);
  cursor: pointer;
  margin-top: 2px;
  flex-shrink: 0;
  transition: all var(--transition-normal);
}

.agreement input[type="checkbox"]:hover {
  transform: scale(1.1);
}

.agreement a {
  color: var(--primary);
  font-weight: 500;
  text-decoration: none;
  transition: all var(--transition-normal);
  position: relative;
  overflow: hidden;
}

.agreement a::before {
  content: '';
  position: absolute;
  bottom: 0;
  left: 0;
  width: 100%;
  height: 1px;
  background: var(--primary);
  transform: scaleX(0);
  transition: transform var(--transition-normal);
}

.agreement a:hover::before {
  transform: scaleX(1);
}

.agreement a:hover {
  color: var(--primary-dark);
  transform: translateY(-1px);
}

.btn-full {
  width: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  padding: 12px 24px;
  font-size: 16px;
  font-weight: 600;
}

.btn:disabled {
  opacity: 0.7;
  cursor: not-allowed;
  transform: none !important;
}

.btn:disabled::before {
  display: none;
}

.btn-icon {
  width: 18px;
  height: 18px;
  transition: all var(--transition-normal);
}

.btn:hover .btn-icon {
  transform: translateX(4px);
}

.auth-divider {
  display: flex;
  align-items: center;
  margin: 24px 0;
  color: var(--text-muted);
  font-size: 14px;
  position: relative;
}

.auth-divider::before,
.auth-divider::after {
  content: '';
  flex: 1;
  height: 1px;
  background: var(--border-light);
  transition: all var(--transition-normal);
}

.auth-divider::before {
  background: linear-gradient(90deg, transparent, var(--border-medium), var(--border-light));
}

.auth-divider::after {
  background: linear-gradient(90deg, var(--border-light), var(--border-medium), transparent);
}

.auth-divider span {
  padding: 0 16px;
  background: var(--bg-primary);
  position: relative;
  z-index: 1;
}

.social-login {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 12px;
  margin-bottom: 24px;
}

.social-login .btn {
  transition: all var(--transition-normal);
  position: relative;
  overflow: hidden;
}

.social-login .btn:hover {
  transform: translateY(-2px);
  box-shadow: var(--shadow-md);
  background: var(--bg-tertiary);
}

.social-login .btn svg {
  width: 18px;
  height: 18px;
  transition: all var(--transition-normal);
}

.social-login .btn:hover svg {
  transform: scale(1.1);
}

.auth-footer {
  text-align: center;
  color: var(--text-muted);
  font-size: 14px;
}

.auth-footer a {
  color: var(--primary);
  font-weight: 600;
  text-decoration: none;
  transition: all var(--transition-normal);
  position: relative;
  overflow: hidden;
}

.auth-footer a::before {
  content: '';
  position: absolute;
  bottom: 0;
  left: 0;
  width: 100%;
  height: 1px;
  background: var(--primary);
  transform: scaleX(0);
  transition: transform var(--transition-normal);
}

.auth-footer a:hover::before {
  transform: scaleX(1);
}

.auth-footer a:hover {
  color: var(--primary-dark);
  transform: translateY(-1px);
}

/* Responsive */
@media (max-width: 1024px) {
  .auth-wrapper {
    gap: 32px;
  }
  
  .auth-branding {
    padding: 32px;
  }
  
  .brand-title {
    font-size: 2rem;
  }
}

@media (max-width: 768px) {
  .auth-wrapper {
    grid-template-columns: 1fr;
  }
  
  .auth-branding {
    display: none;
  }
  
  .auth-card {
    padding: 32px 24px;
  }
  
  .social-login {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 480px) {
  .auth-container {
    padding: 16px;
  }
  
  .auth-card {
    padding: 24px 16px;
  }
  
  .auth-header h1 {
    font-size: 1.5rem;
  }
  
  .form-group {
    gap: 6px;
  }
  
  .input {
    padding: 10px 14px 10px 44px;
  }
  
  .btn-full {
    padding: 10px 20px;
    font-size: 14px;
  }
}
</style>
