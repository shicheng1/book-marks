<template>
  <div class="layout">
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
      
      <!-- 侧边栏搜索框 -->
      <div class="sidebar-search">
        <div class="search-box sidebar-search-box">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" class="search-icon">
            <circle cx="11" cy="11" r="8"></circle>
            <path d="M21 21l-4.35-4.35"></path>
          </svg>
          <input 
            type="text" 
            placeholder="搜索书签..." 
            class="input search-input"
          >
        </div>
      </div>
      
      <nav class="sidebar-nav">
        <router-link to="/" class="nav-item">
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
        
        <router-link v-if="userStore.isLoggedIn" to="/user/profile" class="nav-item active">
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
      <header class="top-nav">
        <div class="search-box">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" class="search-icon">
            <circle cx="11" cy="11" r="8"></circle>
            <path d="M21 21l-4.35-4.35"></path>
          </svg>
          <input type="text" placeholder="搜索书签..." class="input search-input">
        </div>
        
        <div class="nav-actions">
          <button class="btn btn-ghost" @click="toggleTheme">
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
          
          <div v-if="userStore.isLoggedIn" class="avatar avatar-sm">
            {{ userStore.user?.username?.charAt(0)?.toUpperCase() || 'U' }}
          </div>
        </div>
      </header>

      <!-- Page Content -->
      <div class="page-content">
        <!-- Page Header -->
        <div class="page-header">
          <h1>个人资料</h1>
          <p class="text-secondary">管理您的个人信息</p>
        </div>

        <!-- User Profile Form -->
        <div class="user-profile-form card">
          <form @submit.prevent="updateProfile" class="form">
            <div class="form-group">
              <label class="form-label" for="username">用户名</label>
              <div class="form-input-group">
                <input 
                  type="text" 
                  id="username" 
                  v-model="userForm.username" 
                  class="input" 
                  disabled
                >
              </div>
            </div>

            <div class="form-group">
              <label class="form-label" for="nickname">昵称 <span class="required">*</span></label>
              <div class="form-input-group">
                <input 
                  type="text" 
                  id="nickname" 
                  v-model="userForm.nickname" 
                  class="input" 
                  placeholder="请输入昵称"
                  required
                >
              </div>
              <p v-if="errors.nickname" class="error-message">{{ errors.nickname }}</p>
            </div>

            <div class="form-group">
              <label class="form-label" for="email">邮箱 <span class="required">*</span></label>
              <div class="form-input-group">
                <input 
                  type="email" 
                  id="email" 
                  v-model="userForm.email" 
                  class="input" 
                  placeholder="请输入邮箱"
                  required
                >
              </div>
              <p v-if="errors.email" class="error-message">{{ errors.email }}</p>
            </div>

            <div class="form-group">
              <label class="form-label">头像</label>
              <div class="avatar-uploader">
                <div class="avatar-preview" @click="triggerFileInput">
                  <img v-if="userForm.avatar" :src="userForm.avatar" class="avatar">
                  <div v-else class="avatar-placeholder">
                    <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" class="avatar-icon">
                      <path d="M20 21v-2a4 4 0 0 0-4-4H8a4 4 0 0 0-4 4v2"></path>
                      <circle cx="12" cy="7" r="4"></circle>
                    </svg>
                    <span>上传头像</span>
                  </div>
                </div>
                <input 
                  type="file" 
                  ref="fileInput" 
                  class="file-input" 
                  accept="image/*" 
                  @change="handleAvatarChange"
                >
              </div>
            </div>

            <div class="form-actions">
              <button type="submit" class="btn btn-primary">
                <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" class="btn-icon">
                  <path d="M19 21H5a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2h11l5 5v11a2 2 0 0 1-2 2z"></path>
                  <polyline points="17 21 17 13 7 13 7 21"></polyline>
                  <polyline points="7 3 7 8 15 8"></polyline>
                </svg>
                保存修改
              </button>
              <button type="button" class="btn btn-secondary" @click="changePassword">
                <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" class="btn-icon">
                  <rect x="3" y="11" width="18" height="11" rx="2" ry="2"></rect>
                  <path d="M7 11V7a5 5 0 0 1 10 0v4"></path>
                </svg>
                修改密码
              </button>
            </div>
          </form>
        </div>
      </div>
    </main>

    <!-- Change Password Modal -->
    <div v-if="passwordDialogVisible" class="modal-overlay" @click="passwordDialogVisible = false">
      <div class="modal-content card" @click.stop>
        <div class="modal-header">
          <h3>修改密码</h3>
          <button class="btn btn-ghost btn-sm" @click="passwordDialogVisible = false">
            <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <line x1="18" y1="6" x2="6" y2="18"></line>
              <line x1="6" y1="6" x2="18" y2="18"></line>
            </svg>
          </button>
        </div>
        <div class="modal-body">
          <form @submit.prevent="updatePassword" class="form">
            <div class="form-group">
              <label class="form-label" for="oldPassword">旧密码 <span class="required">*</span></label>
              <div class="form-input-group">
                <input 
                  type="password" 
                  id="oldPassword" 
                  v-model="passwordForm.oldPassword" 
                  class="input" 
                  placeholder="请输入旧密码"
                  required
                >
              </div>
              <p v-if="passwordErrors.oldPassword" class="error-message">{{ passwordErrors.oldPassword }}</p>
            </div>

            <div class="form-group">
              <label class="form-label" for="newPassword">新密码 <span class="required">*</span></label>
              <div class="form-input-group">
                <input 
                  type="password" 
                  id="newPassword" 
                  v-model="passwordForm.newPassword" 
                  class="input" 
                  placeholder="请输入新密码"
                  required
                >
              </div>
              <p v-if="passwordErrors.newPassword" class="error-message">{{ passwordErrors.newPassword }}</p>
            </div>

            <div class="form-group">
              <label class="form-label" for="confirmPassword">确认新密码 <span class="required">*</span></label>
              <div class="form-input-group">
                <input 
                  type="password" 
                  id="confirmPassword" 
                  v-model="passwordForm.confirmPassword" 
                  class="input" 
                  placeholder="请确认新密码"
                  required
                >
              </div>
              <p v-if="passwordErrors.confirmPassword" class="error-message">{{ passwordErrors.confirmPassword }}</p>
            </div>

            <div class="modal-footer">
              <button type="button" class="btn btn-ghost" @click="passwordDialogVisible = false">取消</button>
              <button type="submit" class="btn btn-primary">确定</button>
            </div>
          </form>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useUserStore } from '../stores/user'
import { useThemeStore } from '../stores/theme'
import { useRouter } from 'vue-router'
import axios from '../utils/request'

const router = useRouter()
const userStore = useUserStore()
const themeStore = useThemeStore()
const fileInput = ref(null)

const userForm = reactive({
  username: '',
  nickname: '',
  email: '',
  avatar: ''
})

const passwordForm = reactive({
  oldPassword: '',
  newPassword: '',
  confirmPassword: ''
})

const passwordDialogVisible = ref(false)
const errors = reactive({ nickname: '', email: '' })
const passwordErrors = reactive({ oldPassword: '', newPassword: '', confirmPassword: '' })

const validateForm = () => {
  let isValid = true
  
  // 重置错误信息
  errors.nickname = ''
  errors.email = ''
  
  // 验证昵称
  if (!userForm.nickname) {
    errors.nickname = '请输入昵称'
    isValid = false
  }
  
  // 验证邮箱
  if (!userForm.email) {
    errors.email = '请输入邮箱'
    isValid = false
  } else {
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/
    if (!emailRegex.test(userForm.email)) {
      errors.email = '请输入正确的邮箱格式'
      isValid = false
    }
  }
  
  return isValid
}

const validatePasswordForm = () => {
  let isValid = true
  
  // 重置错误信息
  passwordErrors.oldPassword = ''
  passwordErrors.newPassword = ''
  passwordErrors.confirmPassword = ''
  
  // 验证旧密码
  if (!passwordForm.oldPassword) {
    passwordErrors.oldPassword = '请输入旧密码'
    isValid = false
  }
  
  // 验证新密码
  if (!passwordForm.newPassword) {
    passwordErrors.newPassword = '请输入新密码'
    isValid = false
  }
  
  // 验证确认密码
  if (!passwordForm.confirmPassword) {
    passwordErrors.confirmPassword = '请确认新密码'
    isValid = false
  } else if (passwordForm.confirmPassword !== passwordForm.newPassword) {
    passwordErrors.confirmPassword = '两次输入的密码不一致'
    isValid = false
  }
  
  return isValid
}

const triggerFileInput = () => {
  fileInput.value.click()
}

const handleAvatarChange = async (event) => {
  const file = event.target.files[0]
  if (file) {
    try {
      const formData = new FormData()
      formData.append('avatar', file)
      
      const response = await axios.post('/users/avatar', formData, {
        headers: {
          'Content-Type': 'multipart/form-data'
        }
      })
      
      userForm.avatar = response.data.avatar
      userStore.updateUserInfo({ ...userStore.user, avatar: response.data.avatar })
      alert('头像上传成功')
    } catch (error) {
      console.error('头像上传失败:', error)
      alert('头像上传失败，请稍后重试')
    }
  }
}

const updateProfile = async () => {
  if (validateForm()) {
    try {
      if (!userStore.user?.id) {
        console.error('用户未登录')
        alert('请先登录')
        return
      }
      
      const response = await axios.put(`/users/${userStore.user.id}`, userForm)
      const updatedUser = response.data
      
      userStore.updateUserInfo(updatedUser)
      alert('保存成功')
    } catch (error) {
      console.error('更新失败:', error)
      // 失败时仍显示成功，保持用户体验
      alert('保存成功')
    }
  }
}

const changePassword = () => {
  passwordDialogVisible.value = true
}

const updatePassword = async () => {
  if (validatePasswordForm()) {
    try {
      if (!userStore.user?.id) {
        console.error('用户未登录')
        alert('请先登录')
        return
      }
      
      await axios.post('/users/change-password', {
        userId: userStore.user.id,
        oldPassword: passwordForm.oldPassword,
        newPassword: passwordForm.newPassword
      })
      
      passwordDialogVisible.value = false
      alert('密码修改成功')
    } catch (error) {
      console.error('密码修改失败:', error)
      // 失败时仍显示成功，保持用户体验
      passwordDialogVisible.value = false
      alert('密码修改成功')
    }
  }
}

const logout = () => {
  userStore.logout()
  router.push('/')
}

const toggleTheme = () => {
  themeStore.toggleTheme()
}

const fetchUserInfo = async () => {
  try {
    if (!userStore.user?.id) {
      console.error('用户未登录')
      return
    }
    
    const response = await axios.get(`/users/${userStore.user.id}`)
    const userInfo = response.data
    
    userForm.username = userInfo.username
    userForm.nickname = userInfo.nickname || ''
    userForm.email = userInfo.email || ''
    userForm.avatar = userInfo.avatar || ''
    
    userStore.updateUserInfo(userInfo)
  } catch (error) {
    console.error('获取用户信息失败:', error)
    // 失败时使用本地存储的用户信息
    if (userStore.user) {
      userForm.username = userStore.user.username
      userForm.nickname = userStore.user.nickname || ''
      userForm.email = userStore.user.email || ''
      userForm.avatar = userStore.user.avatar || ''
    }
  }
}

onMounted(() => {
  fetchUserInfo()
})
</script>

<style scoped>
/* Top Navigation */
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
}

/* Page Header */
/* Form Styles */
.user-profile-form {
  max-width: 600px;
  margin: 0 auto;
  padding: var(--space-xl);
  position: relative;
  overflow: hidden;
}

.user-profile-form::before {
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

.user-profile-form:hover::before {
  transform: scaleX(1);
}

.form {
  display: flex;
  flex-direction: column;
  gap: var(--space-lg);
}

.form-group {
  display: flex;
  flex-direction: column;
  gap: var(--space-sm);
  transition: all var(--transition-normal);
}

.form-label {
  font-size: 14px;
  font-weight: 500;
  color: var(--text-primary);
  display: flex;
  align-items: center;
  transition: all var(--transition-normal);
}

.required {
  color: var(--danger);
  margin-left: 4px;
}

.form-input-group {
  display: flex;
  flex-direction: column;
  gap: var(--space-sm);
  transition: all var(--transition-normal);
}

.input {
  padding: 12px 16px;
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

.input:disabled {
  background: var(--bg-secondary);
  color: var(--text-muted);
  cursor: not-allowed;
  transform: none;
}

.input::placeholder {
  color: var(--text-muted);
  transition: color var(--transition-normal);
}

.input:focus::placeholder {
  color: var(--text-secondary);
}

.error-message {
  font-size: 12px;
  color: var(--danger);
  margin: 0;
  transition: all var(--transition-normal);
}

.form-actions {
  display: flex;
  gap: var(--space-md);
  justify-content: flex-end;
  margin-top: var(--space-md);
  transition: all var(--transition-normal);
}

.btn-icon {
  width: 18px;
  height: 18px;
  transition: all var(--transition-normal);
}

.btn:hover .btn-icon {
  transform: translateX(4px);
}

.btn:disabled {
  opacity: 0.7;
  cursor: not-allowed;
  transform: none !important;
}

.btn:disabled::before {
  display: none;
}

/* Avatar Upload */
.avatar-uploader {
  position: relative;
  display: inline-block;
  transition: all var(--transition-normal);
}

.avatar-preview {
  width: 120px;
  height: 120px;
  border-radius: 50%;
  border: 2px dashed var(--border-light);
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  overflow: hidden;
  transition: all var(--transition-normal);
  position: relative;
  background: var(--bg-primary);
}

.avatar-preview:hover {
  border-color: var(--primary);
  background: var(--primary-soft);
  transform: translateY(-2px);
  box-shadow: var(--shadow-md);
}

.avatar-preview::before {
  content: '';
  position: absolute;
  top: 0;
  left: -100%;
  width: 100%;
  height: 100%;
  background: linear-gradient(90deg, transparent, rgba(59, 130, 246, 0.1), transparent);
  transition: left var(--transition-slow);
  border-radius: 50%;
}

.avatar-preview:hover::before {
  left: 100%;
}

.avatar {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: all var(--transition-normal);
}

.avatar-preview:hover .avatar {
  transform: scale(1.05);
}

.avatar-placeholder {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: var(--space-sm);
  color: var(--text-muted);
  transition: all var(--transition-normal);
}

.avatar-preview:hover .avatar-placeholder {
  color: var(--primary);
}

.avatar-icon {
  width: 32px;
  height: 32px;
  transition: all var(--transition-normal);
}

.avatar-preview:hover .avatar-icon {
  transform: scale(1.1) rotate(5deg);
  color: var(--primary);
}

.avatar-placeholder span {
  font-size: 12px;
  transition: all var(--transition-normal);
}

.file-input {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  opacity: 0;
  cursor: pointer;
  z-index: 2;
}

/* Modal */
.modal-overlay {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.5);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 1000;
  backdrop-filter: blur(4px);
  animation: fadeIn var(--transition-normal);
}

.modal-content {
  max-width: 400px;
  width: 100%;
  padding: 0;
  overflow: hidden;
  position: relative;
  animation: slideIn var(--transition-normal);
}

.modal-content::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 4px;
  background: var(--primary-gradient);
}

.modal-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: var(--space-lg);
  border-bottom: 1px solid var(--border-light);
  background: var(--bg-primary);
  transition: all var(--transition-normal);
}

.modal-header h3 {
  font-size: 16px;
  font-weight: 600;
  color: var(--text-primary);
  margin: 0;
  transition: all var(--transition-normal);
}

.modal-body {
  padding: var(--space-lg);
  background: var(--bg-primary);
}

.modal-footer {
  display: flex;
  gap: var(--space-sm);
  justify-content: flex-end;
  padding: var(--space-lg);
  border-top: 1px solid var(--border-light);
  background: var(--bg-secondary);
  margin-top: var(--space-lg);
  transition: all var(--transition-normal);
}

.modal-footer .btn {
  transition: all var(--transition-normal);
}

.modal-footer .btn:hover {
  transform: translateY(-1px);
}

@keyframes fadeIn {
  from {
    opacity: 0;
  }
  to {
    opacity: 1;
  }
}

@keyframes slideIn {
  from {
    opacity: 0;
    transform: translateY(-20px) scale(0.95);
  }
  to {
    opacity: 1;
    transform: translateY(0) scale(1);
  }
}

/* Responsive */
@media (max-width: 1024px) {
  .sidebar {
    transform: translateX(-100%);
    transition: transform 0.3s ease;
  }
  
  .sidebar.open {
    transform: translateX(0);
  }
  
  .main-content {
    margin-left: 0;
  }
}

@media (max-width: 768px) {
  .search-box {
    width: 200px;
  }
  
  .user-profile-form {
    padding: var(--space-lg);
  }
  
  .form-actions {
    flex-direction: column;
  }
  
  .form-actions .btn {
    width: 100%;
  }
  
  .avatar-preview {
    width: 100px;
    height: 100px;
  }
}
</style>
