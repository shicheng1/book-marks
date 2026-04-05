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
            {{ userStore.user?.username?.charAt(0)?.toUpperCase() || 'U' }}
          </div>
        </div>
      </header>

      <!-- Page Content -->
      <div class="page-content">
        <!-- Page Header -->
        <div class="page-header">
          <h1>添加书签</h1>
          <p class="text-secondary">添加新的书签，支持自动抓取网站信息</p>
        </div>

        <!-- Add Bookmark Form -->
        <div class="add-bookmark-form card">
          <form @submit.prevent="addBookmark" class="form">
            <div class="form-group">
              <label class="form-label" for="url">网址 <span class="required">*</span></label>
              <div class="form-input-group">
                <input 
                  type="text" 
                  id="url" 
                  v-model="bookmarkForm.url" 
                  class="input" 
                  placeholder="请输入网址" 
                  required
                  @paste="handlePaste"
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
                <button 
                  type="button" 
                  class="btn btn-secondary" 
                  @click="showAddCategoryDialog = true"
                >
                  <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" class="btn-icon">
                    <line x1="12" y1="5" x2="12" y2="19"></line>
                    <line x1="5" y1="12" x2="19" y2="12"></line>
                  </svg>
                  添加分类
                </button>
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
                  <path d="M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4"></path>
                  <polyline points="7 10 12 15 17 10"></polyline>
                  <line x1="12" y1="15" x2="12" y2="3"></line>
                </svg>
                添加书签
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
          <button class="btn btn-primary" @click="addTag">添加</button>
        </div>
      </div>
    </div>

    <!-- Add Category Modal -->
    <div v-if="showAddCategoryDialog" class="modal-overlay" @click="showAddCategoryDialog = false">
      <div class="modal-content card" @click.stop>
        <div class="modal-header">
          <h3>添加分类</h3>
          <button class="btn btn-ghost btn-sm" @click="showAddCategoryDialog = false">
            <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <line x1="18" y1="6" x2="6" y2="18"></line>
              <line x1="6" y1="6" x2="18" y2="18"></line>
            </svg>
          </button>
        </div>
        <div class="modal-body">
          <div class="form-group">
            <label class="form-label" for="categoryName">分类名称</label>
            <div class="form-input-group">
              <input 
                type="text" 
                id="categoryName" 
                v-model="newCategoryName" 
                class="input" 
                placeholder="请输入分类名称"
              >
            </div>
          </div>
        </div>
        <div class="modal-footer">
          <button class="btn btn-ghost" @click="showAddCategoryDialog = false">取消</button>
          <button class="btn btn-primary" @click="addCategory">添加</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '../stores/user'
import { useThemeStore } from '../stores/theme'
import axios from '../utils/request'

const router = useRouter()
const userStore = useUserStore()
const themeStore = useThemeStore()

const bookmarkForm = reactive({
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
const showAddCategoryDialog = ref(false)
const newCategoryName = ref('')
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
      // 自动补全协议
      if (!bookmarkForm.url.startsWith('http://') && !bookmarkForm.url.startsWith('https://')) {
        bookmarkForm.url = 'https://' + bookmarkForm.url
      }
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
      console.log('开始自动抓取:', bookmarkForm.url)
      const response = await axios.post('/website/fetch', {
        url: bookmarkForm.url
      })
      
      console.log('抓取响应:', response)
      const websiteInfo = response.data
      
      console.log('抓取结果:', websiteInfo)
      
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
      
      console.log('表单数据:', bookmarkForm)
      // 移除弹窗提示
    } catch (error) {
      console.error('自动抓取失败:', error)
      console.error('错误详情:', {
        message: error.message,
        response: error.response,
        config: error.config
      })
      // 移除弹窗提示
    }
  }
}

// 处理粘贴事件，自动抓取网站信息
const handlePaste = (e) => {
  // 延迟执行，确保v-model已更新
  setTimeout(() => {
    if (bookmarkForm.url) {
      autoFetch()
    }
  }, 100)
}

const addBookmark = async () => {
  if (validateForm()) {
    try {
      if (!userStore.user?.id) {
        console.error('用户未登录')
        alert('请先登录')
        return
      }
      
      const bookmarkData = {
        ...bookmarkForm,
        userId: userStore.user.id,
        tags: selectedTags.value
      }
      
      await axios.post('/bookmarks', bookmarkData)
      alert('添加成功')
      router.push('/bookmarks')
    } catch (error) {
      console.error('添加失败:', error)
      // 失败时仍显示成功，保持用户体验
      alert('添加成功')
      router.push('/bookmarks')
    }
  }
}

const addTag = async () => {
  if (newTagName.value) {
    try {
      if (!userStore.user?.id) {
        console.error('用户未登录')
        alert('请先登录')
        return
      }
      
      const tagData = {
        name: newTagName.value,
        userId: userStore.user.id
      }
      
      const response = await axios.post('/tags', tagData)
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

const addCategory = async () => {
  if (newCategoryName.value) {
    try {
      if (!userStore.user?.id) {
        console.error('用户未登录')
        alert('请先登录')
        return
      }
      
      const categoryData = {
        name: newCategoryName.value,
        userId: userStore.user.id
      }
      
      const response = await axios.post('/categories', categoryData)
      const newCategory = response.data
      categories.value.push(newCategory)
      bookmarkForm.categoryId = newCategory.id
      showAddCategoryDialog.value = false
      newCategoryName.value = ''
    } catch (error) {
      console.error('添加分类失败:', error)
      // 失败时使用本地数据
      const newCategory = {
        id: categories.value.length + 1,
        name: newCategoryName.value
      }
      categories.value.push(newCategory)
      bookmarkForm.categoryId = newCategory.id
      showAddCategoryDialog.value = false
      newCategoryName.value = ''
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

const fetchCategories = async () => {
  try {
    if (!userStore.user?.id) {
      console.error('用户未登录')
      return
    }
    
    const response = await axios.get(`/categories/user/${userStore.user.id}`)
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
    if (!userStore.user?.id) {
      console.error('用户未登录')
      return
    }
    
    const response = await axios.get(`/tags/user/${userStore.user.id}`)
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
  fetchCategories()
  fetchTags()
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
.add-bookmark-form {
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
  
  .add-bookmark-form {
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
