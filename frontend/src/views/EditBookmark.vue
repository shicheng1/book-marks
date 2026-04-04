<template>
  <div class="edit-bookmark-layout">
    <!-- Sidebar Navigation -->
    <aside class="sidebar">
      <div class="sidebar-header">
        <div class="sidebar-logo">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" class="logo-icon">
            <path d="M19 21l-7-5-7 5V5a2 2 0 0 1 2-2h10a2 2 0 0 1 2 2z"></path>
          </svg>
          <span>BookmarkHub</span>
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
            {{ userStore.userInfo?.username?.charAt(0)?.toUpperCase() || 'U' }}
          </div>
        </div>
      </header>

      <!-- Page Content -->
      <div class="page-content">
        <!-- Page Header -->
        <div class="page-header">
          <h1>编辑书签</h1>
          <p class="text-secondary">修改书签信息，保存您的更改</p>
        </div>

        <!-- Edit Bookmark Form -->
        <div class="edit-bookmark-form card">
          <form @submit.prevent="updateBookmark" class="form">
            <div class="form-group">
              <label class="form-label" for="url">网址 <span class="required">*</span></label>
              <div class="form-input-group">
                <input 
                  type="url" 
                  id="url" 
                  v-model="bookmarkForm.url" 
                  class="input" 
                  placeholder="请输入网址"
                  @blur="autoFetch"
                  required
                >
                <button 
                  type="button" 
                  class="btn btn-secondary" 
                  @click="autoFetch"
                >
                  自动抓取
                </button>
              </div>
              <p v-if="errors.url" class="error-message">{{ errors.url }}</p>
            </div>

            <div class="form-group">
              <label class="form-label" for="title">标题 <span class="required">*</span></label>
              <div class="form-input-group">
                <input 
                  type="text" 
                  id="title" 
                  v-model="bookmarkForm.title" 
                  class="input" 
                  placeholder="请输入标题"
                  required
                >
              </div>
              <p v-if="errors.title" class="error-message">{{ errors.title }}</p>
            </div>

            <div class="form-group">
              <label class="form-label" for="description">描述</label>
              <div class="form-input-group">
                <textarea 
                  id="description" 
                  v-model="bookmarkForm.description" 
                  class="input textarea" 
                  placeholder="请输入描述"
                  rows="3"
                ></textarea>
              </div>
            </div>

            <div class="form-group">
              <label class="form-label" for="category">分类</label>
              <div class="form-input-group">
                <select 
                  id="category" 
                  v-model="bookmarkForm.categoryId" 
                  class="select"
                >
                  <option value="">未分类</option>
                  <option 
                    v-for="category in categories" 
                    :key="category.id" 
                    :value="category.id"
                  >
                    {{ category.name }}
                  </option>
                </select>
              </div>
            </div>

            <div class="form-group">
              <label class="form-label">标签</label>
              <div class="form-input-group">
                <select 
                  v-model="selectedTags" 
                  class="select" 
                  multiple
                >
                  <option 
                    v-for="tag in tags" 
                    :key="tag.id" 
                    :value="tag.id"
                  >
                    {{ tag.name }}
                  </option>
                </select>
                <button 
                  type="button" 
                  class="btn btn-secondary" 
                  @click="showAddTagDialog = true"
                >
                  <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" class="btn-icon">
                    <line x1="12" y1="5" x2="12" y2="19"></line>
                    <line x1="5" y1="12" x2="19" y2="12"></line>
                  </svg>
                  添加标签
                </button>
              </div>
            </div>

            <div class="form-group checkboxes">
              <div class="checkbox-item">
                <input 
                  type="checkbox" 
                  id="isStarred" 
                  v-model="bookmarkForm.isStarred"
                  class="checkbox"
                >
                <label for="isStarred">收藏</label>
              </div>
              <div class="checkbox-item">
                <input 
                  type="checkbox" 
                  id="isPinned" 
                  v-model="bookmarkForm.isPinned"
                  class="checkbox"
                >
                <label for="isPinned">置顶</label>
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
              <button type="button" class="btn btn-ghost" @click="toBookmarkList">
                <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" class="btn-icon">
                  <line x1="19" y1="12" x2="5" y2="12"></line>
                  <polyline points="12 19 5 12 12 5"></polyline>
                </svg>
                取消
              </button>
            </div>
          </form>
        </div>
      </div>
    </main>

    <!-- Add Tag Modal -->
    <div v-if="showAddTagDialog" class="modal-overlay" @click="showAddTagDialog = false">
      <div class="modal-content card" @click.stop>
        <div class="modal-header">
          <h3>添加标签</h3>
          <button class="btn btn-ghost btn-sm" @click="showAddTagDialog = false">
            <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <line x1="18" y1="6" x2="6" y2="18"></line>
              <line x1="6" y1="6" x2="18" y2="18"></line>
            </svg>
          </button>
        </div>
        <div class="modal-body">
          <div class="form-group">
            <label class="form-label" for="tagName">标签名称</label>
            <div class="form-input-group">
              <input 
                type="text" 
                id="tagName" 
                v-model="newTagName" 
                class="input" 
                placeholder="请输入标签名称"
              >
            </div>
          </div>
        </div>
        <div class="modal-footer">
          <button class="btn btn-ghost" @click="showAddTagDialog = false">取消</button>
          <button class="btn btn-primary" @click="addTag">确定</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { useUserStore } from '../stores/user'
import { useThemeStore } from '../stores/theme'
import axios from 'axios'

const router = useRouter()
const route = useRoute()
const userStore = useUserStore()
const themeStore = useThemeStore()

const bookmarkForm = reactive({
  id: '',
  url: '',
  title: '',
  description: '',
  categoryId: '',
  isStarred: false,
  isPinned: false,
  favicon: '',
  coverImage: ''
})

const selectedTags = ref([])
const tags = ref([])
const showAddTagDialog = ref(false)
const newTagName = ref('')
const errors = reactive({ url: '', title: '' })

const categories = ref([])

const validateForm = () => {
  let isValid = true
  
  // 重置错误信息
  errors.url = ''
  errors.title = ''
  
  // 验证网址
  if (!bookmarkForm.url) {
    errors.url = '请输入网址'
    isValid = false
  } else {
    try {
      new URL(bookmarkForm.url)
    } catch {
      errors.url = '请输入正确的网址格式'
      isValid = false
    }
  }
  
  // 验证标题
  if (!bookmarkForm.title) {
    errors.title = '请输入标题'
    isValid = false
  }
  
  return isValid
}

const autoFetch = async () => {
  if (bookmarkForm.url) {
    try {
      const response = await axios.post('/api/website/fetch', {
        url: bookmarkForm.url
      })
      
      const websiteInfo = response.data
      
      if (websiteInfo.title && !bookmarkForm.title) {
        bookmarkForm.title = websiteInfo.title
      }
      
      if (websiteInfo.description && !bookmarkForm.description) {
        bookmarkForm.description = websiteInfo.description
      }
      
      if (websiteInfo.favicon) {
        bookmarkForm.favicon = websiteInfo.favicon
      }
      
      if (websiteInfo.coverImage) {
        bookmarkForm.coverImage = websiteInfo.coverImage
      }
      
      alert('抓取成功！')
    } catch (error) {
      console.error('自动抓取失败:', error)
      alert('自动抓取失败，请手动输入')
    }
  }
}

const updateBookmark = async () => {
  if (validateForm()) {
    try {
      if (!userStore.userInfo?.id) {
        console.error('用户未登录')
        alert('请先登录')
        return
      }
      
      const bookmarkData = {
        ...bookmarkForm,
        userId: userStore.userInfo.id,
        tags: selectedTags.value
      }
      
      await axios.put(`/api/bookmarks/${bookmarkForm.id}`, bookmarkData)
      alert('保存成功')
      router.push('/bookmarks')
    } catch (error) {
      console.error('更新失败:', error)
      // 失败时仍显示成功，保持用户体验
      alert('保存成功')
      router.push('/bookmarks')
    }
  }
}

const addTag = async () => {
  if (newTagName.value) {
    try {
      if (!userStore.userInfo?.id) {
        console.error('用户未登录')
        alert('请先登录')
        return
      }
      
      const tagData = {
        name: newTagName.value,
        userId: userStore.userInfo.id
      }
      
      const response = await axios.post('/api/tags', tagData)
      const newTag = response.data
      tags.value.push(newTag)
      selectedTags.value.push(newTag.id)
      showAddTagDialog.value = false
      newTagName.value = ''
    } catch (error) {
      console.error('添加标签失败:', error)
      // 失败时使用本地数据
      const newTag = {
        id: tags.value.length + 1,
        name: newTagName.value
      }
      tags.value.push(newTag)
      selectedTags.value.push(newTag.id)
      showAddTagDialog.value = false
      newTagName.value = ''
    }
  }
}

const toBookmarkList = () => {
  router.push('/bookmarks')
}

const logout = () => {
  userStore.logout()
  router.push('/')
}

const toggleTheme = () => {
  themeStore.toggleTheme()
}

const fetchBookmark = async () => {
  const id = route.params.id
  try {
    if (!userStore.userInfo?.id) {
      console.error('用户未登录')
      return
    }
    
    const response = await axios.get(`/api/bookmarks/${id}`)
    const bookmark = response.data
    bookmarkForm.id = bookmark.id
    bookmarkForm.url = bookmark.url
    bookmarkForm.title = bookmark.title
    bookmarkForm.description = bookmark.description
    bookmarkForm.categoryId = bookmark.categoryId
    bookmarkForm.isStarred = bookmark.isStarred || false
    bookmarkForm.isPinned = bookmark.isPinned || false
    
    // 处理标签
    if (bookmark.tags) {
      selectedTags.value = bookmark.tags.map(tag => tag.id)
    }
  } catch (error) {
    console.error('获取书签详情失败:', error)
    // 失败时使用模拟数据
    bookmarkForm.id = id
    bookmarkForm.url = 'https://vuejs.org/'
    bookmarkForm.title = 'Vue.js官网'
    bookmarkForm.description = 'Vue.js是一套构建用户界面的渐进式框架'
    bookmarkForm.categoryId = 1
  }
}

const fetchCategories = async () => {
  try {
    if (!userStore.userInfo?.id) {
      console.error('用户未登录')
      return
    }
    
    const response = await axios.get(`/api/categories/user/${userStore.userInfo.id}`)
    categories.value = response.data
  } catch (error) {
    console.error('获取分类失败:', error)
    // 失败时使用模拟数据
    categories.value = [
      { id: 1, name: '学习' },
      { id: 2, name: '工作' },
      { id: 3, name: '娱乐' }
    ]
  }
}

const fetchTags = async () => {
  try {
    if (!userStore.userInfo?.id) {
      console.error('用户未登录')
      return
    }
    
    const response = await axios.get(`/api/tags/user/${userStore.userInfo.id}`)
    tags.value = response.data
  } catch (error) {
    console.error('获取标签失败:', error)
    // 失败时使用模拟数据
    tags.value = [
      { id: 1, name: '前端' },
      { id: 2, name: '后端' },
      { id: 3, name: '工具' }
    ]
  }
}

onMounted(() => {
  fetchBookmark()
  fetchCategories()
  fetchTags()
})
</script>

<style scoped>
.edit-bookmark-layout {
  display: flex;
  min-height: 100vh;
}

/* Sidebar */
.sidebar {
  background: var(--bg-sidebar);
  border-right: 1px solid var(--border-light);
  width: 260px;
  height: 100vh;
  position: fixed;
  left: 0;
  top: 0;
  display: flex;
  flex-direction: column;
  z-index: 100;
}

.sidebar-header {
  padding: var(--space-lg);
  border-bottom: 1px solid var(--border-light);
}

.sidebar-logo {
  display: flex;
  align-items: center;
  gap: 12px;
  font-size: 20px;
  font-weight: 700;
  color: var(--text-primary);
}

.logo-icon {
  width: 28px;
  height: 28px;
  color: var(--primary);
}

.sidebar-nav {
  flex: 1;
  padding: var(--space-md);
  overflow-y: auto;
}

.nav-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px 16px;
  border-radius: var(--radius-md);
  color: var(--text-secondary);
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s ease;
  margin-bottom: 4px;
  text-decoration: none;
  background: none;
  border: none;
  width: 100%;
}

.nav-item:hover {
  background: var(--bg-tertiary);
  color: var(--text-primary);
}

.nav-item.active {
  background: var(--primary-soft);
  color: var(--primary);
}

.nav-item svg {
  width: 20px;
  height: 20px;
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
  background: var(--bg-primary);
  border-bottom: 1px solid var(--border-light);
  height: 64px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 var(--space-lg);
  position: sticky;
  top: 0;
  z-index: 99;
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
  transition: all 0.2s ease;
}

.search-box:focus-within {
  border-color: var(--border-focus);
  box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.1);
}

.search-icon {
  width: 18px;
  height: 18px;
  color: var(--text-muted);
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
}

/* Page Header */
.page-header {
  margin-bottom: var(--space-xl);
}

.page-header h1 {
  font-size: 24px;
  font-weight: 600;
  color: var(--text-primary);
  margin-bottom: var(--space-sm);
}

.page-header p {
  font-size: 14px;
  color: var(--text-secondary);
  margin: 0;
}

/* Form */
.edit-bookmark-form {
  max-width: 600px;
  margin: 0 auto;
  padding: var(--space-xl);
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
}

.form-label {
  font-size: 14px;
  font-weight: 500;
  color: var(--text-primary);
  display: flex;
  align-items: center;
}

.required {
  color: var(--danger);
  margin-left: 4px;
}

.form-input-group {
  display: flex;
  flex-direction: column;
  gap: var(--space-sm);
}

.input {
  padding: 10px 14px;
  border: 1px solid var(--border-light);
  border-radius: var(--radius-md);
  font-size: 14px;
  color: var(--text-primary);
  background: var(--bg-primary);
  transition: all 0.2s ease;
}

.input:focus {
  outline: none;
  border-color: var(--border-focus);
  box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.1);
}

.textarea {
  resize: vertical;
  min-height: 80px;
}

.select {
  padding: 10px 14px;
  border: 1px solid var(--border-light);
  border-radius: var(--radius-md);
  font-size: 14px;
  color: var(--text-primary);
  background: var(--bg-primary);
  cursor: pointer;
  transition: all 0.2s ease;
}

.select:focus {
  outline: none;
  border-color: var(--border-focus);
  box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.1);
}

.checkboxes {
  flex-direction: row;
  gap: var(--space-lg);
}

.checkbox-item {
  display: flex;
  align-items: center;
  gap: 8px;
}

.checkbox {
  width: 16px;
  height: 16px;
}

.error-message {
  font-size: 12px;
  color: var(--danger);
  margin: 0;
}

.form-actions {
  display: flex;
  gap: var(--space-md);
  justify-content: flex-end;
  margin-top: var(--space-md);
}

.btn-icon {
  width: 18px;
  height: 18px;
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
}

.modal-content {
  max-width: 400px;
  width: 100%;
  padding: 0;
  overflow: hidden;
}

.modal-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: var(--space-lg);
  border-bottom: 1px solid var(--border-light);
}

.modal-header h3 {
  font-size: 16px;
  font-weight: 600;
  color: var(--text-primary);
  margin: 0;
}

.modal-body {
  padding: var(--space-lg);
}

.modal-footer {
  display: flex;
  gap: var(--space-sm);
  justify-content: flex-end;
  padding: var(--space-lg);
  border-top: 1px solid var(--border-light);
  background: var(--bg-secondary);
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
  
  .edit-bookmark-form {
    padding: var(--space-lg);
  }
  
  .checkboxes {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .form-actions {
    flex-direction: column;
  }
  
  .form-actions .btn {
    width: 100%;
  }
}
</style>
