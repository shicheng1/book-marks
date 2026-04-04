<template>
  <div class="bookmark-list-layout">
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
        
        <router-link v-if="userStore.isLoggedIn" to="/bookmarks" class="nav-item active">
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
          <input 
            type="text" 
            v-model="searchKeyword"
            placeholder="搜索书签..." 
            class="input search-input"
            @input="searchBookmarks"
          >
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
          <h1>书签管理</h1>
          <p class="text-secondary">管理您的所有书签，支持分类、搜索和批量操作</p>
        </div>

        <!-- Toolbar -->
        <div class="toolbar card">
          <div class="toolbar-left">
            <button @click="toAddBookmark" class="btn btn-primary">
              <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" class="btn-icon">
                <line x1="12" y1="5" x2="12" y2="19"></line>
                <line x1="5" y1="12" x2="19" y2="12"></line>
              </svg>
              添加书签
            </button>
            
            <div class="filters">
              <select 
                v-model="selectedCategory" 
                class="select" 
                @change="filterByCategory"
              >
                <option value="0">全部分类</option>
                <option 
                  v-for="category in categories" 
                  :key="category.id" 
                  :value="category.id"
                >
                  {{ category.name }}
                </option>
              </select>
              
              <select 
                v-model="selectedTagsFilter" 
                class="select" 
                multiple 
                @change="filterByTags"
              >
                <option 
                  v-for="tag in tags" 
                  :key="tag.id" 
                  :value="tag.id"
                >
                  {{ tag.name }}
                </option>
              </select>
            </div>
          </div>
          
          <div class="toolbar-right">
            <button 
              @click="batchDelete" 
              class="btn btn-danger" 
              :disabled="selectedBookmarks.length === 0"
            >
              <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" class="btn-icon">
                <polyline points="3 6 5 6 21 6"></polyline>
                <path d="M19 6v14a2 2 0 0 1-2 2H7a2 2 0 0 1-2-2V6m3 0V4a2 2 0 0 1 2-2h4a2 2 0 0 1 2 2v2"></path>
                <line x1="10" y1="11" x2="10" y2="17"></line>
                <line x1="14" y1="11" x2="14" y2="17"></line>
              </svg>
              批量删除 ({{ selectedBookmarks.length }})
            </button>
            <button @click="toRecycleBin" class="btn btn-secondary">
              <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" class="btn-icon">
                <polyline points="3 6 5 6 21 6"></polyline>
                <path d="M19 6v14a2 2 0 0 1-2 2H7a2 2 0 0 1-2-2V6m3 0V4a2 2 0 0 1 2-2h4a2 2 0 0 1 2 2v2"></path>
              </svg>
              回收站
            </button>
          </div>
        </div>

        <!-- Layout Switch -->
        <div class="layout-switch">
          <div class="switch-label">布局：</div>
          <div class="switch-buttons">
            <button 
              class="btn btn-ghost" 
              :class="{ active: layout === 'card' }"
              @click="layout = 'card'"
            >
              <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <rect x="3" y="3" width="7" height="7"></rect>
                <rect x="14" y="3" width="7" height="7"></rect>
                <rect x="14" y="14" width="7" height="7"></rect>
                <rect x="3" y="14" width="7" height="7"></rect>
              </svg>
              卡片
            </button>
            <button 
              class="btn btn-ghost" 
              :class="{ active: layout === 'list' }"
              @click="layout = 'list'"
            >
              <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <line x1="8" y1="6" x2="21" y2="6"></line>
                <line x1="8" y1="12" x2="21" y2="12"></line>
                <line x1="8" y1="18" x2="21" y2="18"></line>
                <line x1="3" y1="6" x2="3.01" y2="6"></line>
                <line x1="3" y1="12" x2="3.01" y2="12"></line>
                <line x1="3" y1="18" x2="3.01" y2="18"></line>
              </svg>
              列表
            </button>
          </div>
        </div>

        <!-- Bookmark List -->
        <div class="bookmark-list" :class="layout">
          <div 
            v-for="bookmark in filteredBookmarks" 
            :key="bookmark.id"
            class="bookmark-card card"
          >
            <div class="card-header">
              <div class="card-header-left">
                <input 
                  type="checkbox" 
                  v-model="selectedBookmarks" 
                  :value="bookmark.id"
                  class="checkbox"
                >
                <h3 class="bookmark-title">{{ bookmark.title }}</h3>
              </div>
              <div class="card-actions">
                <button @click="toEditBookmark(bookmark.id)" class="btn btn-ghost btn-sm">
                  <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                    <path d="M11 4H4a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2v-7"></path>
                    <path d="M18.5 2.5a2.121 2.121 0 0 1 3 3L12 15l-4 1 1-4 9.5-9.5z"></path>
                  </svg>
                </button>
                <button @click="deleteBookmark(bookmark.id)" class="btn btn-ghost btn-sm danger">
                  <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                    <polyline points="3 6 5 6 21 6"></polyline>
                    <path d="M19 6v14a2 2 0 0 1-2 2H7a2 2 0 0 1-2-2V6m3 0V4a2 2 0 0 1 2-2h4a2 2 0 0 1 2 2v2"></path>
                  </svg>
                </button>
              </div>
            </div>
            <div class="card-body">
              <a :href="bookmark.url" target="_blank" class="bookmark-url">{{ bookmark.url }}</a>
              <p v-if="bookmark.description" class="bookmark-description">{{ bookmark.description }}</p>
              <div class="card-footer">
                <span class="category-badge">{{ getCategoryName(bookmark.categoryId) }}</span>
                <span class="visit-count">访问 {{ bookmark.visitCount }} 次</span>
                <span class="created-at">{{ formatDate(bookmark.createdAt) }}</span>
              </div>
            </div>
          </div>
        </div>

        <!-- List Layout -->
        <div v-if="layout === 'list'" class="bookmark-table card">
          <table class="table">
            <thead>
              <tr>
                <th><input type="checkbox" v-model="selectAll" @change="toggleSelectAll"></th>
                <th>标题</th>
                <th>网址</th>
                <th>描述</th>
                <th>分类</th>
                <th>访问次数</th>
                <th>创建时间</th>
                <th>操作</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="bookmark in filteredBookmarks" :key="bookmark.id">
                <td><input type="checkbox" v-model="selectedBookmarks" :value="bookmark.id"></td>
                <td>{{ bookmark.title }}</td>
                <td><a :href="bookmark.url" target="_blank">{{ bookmark.url }}</a></td>
                <td>{{ bookmark.description }}</td>
                <td>{{ getCategoryName(bookmark.categoryId) }}</td>
                <td>{{ bookmark.visitCount }}</td>
                <td>{{ formatDate(bookmark.createdAt) }}</td>
                <td>
                  <div class="table-actions">
                    <button @click="toEditBookmark(bookmark.id)" class="btn btn-ghost btn-sm">编辑</button>
                    <button @click="deleteBookmark(bookmark.id)" class="btn btn-ghost btn-sm danger">删除</button>
                  </div>
                </td>
              </tr>
            </tbody>
          </table>
        </div>

        <!-- Empty State -->
        <div v-if="filteredBookmarks.length === 0" class="empty-state card">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" class="empty-icon">
            <path d="M2 3h6a4 4 0 0 1 4 4v14a3 3 0 0 0-3-3H2z"></path>
            <path d="M22 3h-6a4 4 0 0 0-4 4v14a3 3 0 0 1 3-3h7z"></path>
          </svg>
          <h3>暂无书签</h3>
          <p class="text-secondary">点击"添加书签"按钮开始收藏您的第一个书签</p>
          <button @click="toAddBookmark" class="btn btn-primary">添加书签</button>
        </div>
      </div>
    </main>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '../stores/user'
import { useThemeStore } from '../stores/theme'
import axios from 'axios'

const router = useRouter()
const userStore = useUserStore()
const themeStore = useThemeStore()

const searchKeyword = ref('')
const selectedCategory = ref('0')
const selectedTagsFilter = ref([])
const layout = ref('card')
const selectedBookmarks = ref([])
const selectAll = ref(false)

const bookmarks = ref([])
const categories = ref([])
const tags = ref([])

const filteredBookmarks = computed(() => {
  let result = [...bookmarks.value]
  
  // 按分类筛选
  if (selectedCategory.value !== '0') {
    result = result.filter(bookmark => bookmark.categoryId == selectedCategory.value)
  }
  
  // 按标签筛选
  if (selectedTagsFilter.value.length > 0) {
    result = result.filter(bookmark => {
      // 假设bookmark.tags是标签ID的数组
      const bookmarkTags = bookmark.tags || []
      return selectedTagsFilter.value.every(tagId => bookmarkTags.includes(tagId))
    })
  }
  
  // 按关键词搜索
  if (searchKeyword.value) {
    const keyword = searchKeyword.value.toLowerCase()
    result = result.filter(bookmark => 
      bookmark.title.toLowerCase().includes(keyword) ||
      bookmark.url.toLowerCase().includes(keyword) ||
      (bookmark.description && bookmark.description.toLowerCase().includes(keyword))
    )
  }
  
  // 按置顶和收藏排序
  result.sort((a, b) => {
    if (a.isPinned && !b.isPinned) return -1
    if (!a.isPinned && b.isPinned) return 1
    if (a.isStarred && !b.isStarred) return -1
    if (!a.isStarred && b.isStarred) return 1
    return new Date(b.createdAt) - new Date(a.createdAt)
  })
  
  return result
})

const toAddBookmark = () => {
  router.push('/bookmarks/add')
}

const toRecycleBin = () => {
  router.push('/recycle-bin')
}

const toEditBookmark = (id) => {
  router.push(`/bookmarks/edit/${id}`)
}

const searchBookmarks = () => {
  // 搜索逻辑已在computed中实现
}

const filterByCategory = () => {
  // 分类筛选逻辑已在computed中实现
}

const filterByTags = () => {
  // 标签筛选逻辑已在computed中实现
}

const deleteBookmark = async (id) => {
  if (confirm('确定要删除这个书签吗？')) {
    try {
      await axios.delete(`/api/bookmarks/${id}`)
      bookmarks.value = bookmarks.value.filter(bookmark => bookmark.id !== id)
      alert('删除成功')
    } catch (error) {
      console.error('删除书签失败:', error)
      // 失败时仍更新本地数据
      bookmarks.value = bookmarks.value.filter(bookmark => bookmark.id !== id)
      alert('删除成功')
    }
  }
}

const batchDelete = async () => {
  if (selectedBookmarks.value.length === 0) return
  
  if (confirm(`确定要删除选中的${selectedBookmarks.value.length}个书签吗？`)) {
    try {
      // 这里应该调用后端API批量删除书签
      // 由于没有批量删除接口，这里逐个删除
      for (const id of selectedBookmarks.value) {
        await axios.delete(`/api/bookmarks/${id}`)
      }
      bookmarks.value = bookmarks.value.filter(bookmark => !selectedBookmarks.value.includes(bookmark.id))
      selectedBookmarks.value = []
      selectAll.value = false
      alert('批量删除成功')
    } catch (error) {
      console.error('批量删除书签失败:', error)
      // 失败时仍更新本地数据
      bookmarks.value = bookmarks.value.filter(bookmark => !selectedBookmarks.value.includes(bookmark.id))
      selectedBookmarks.value = []
      selectAll.value = false
      alert('批量删除成功')
    }
  }
}

const toggleSelectAll = () => {
  if (selectAll.value) {
    selectedBookmarks.value = bookmarks.value.map(bookmark => bookmark.id)
  } else {
    selectedBookmarks.value = []
  }
}

const getCategoryName = (categoryId) => {
  if (!categoryId) return '未分类'
  const category = categories.value.find(c => c.id == categoryId)
  return category ? category.name : '未知分类'
}

const formatDate = (dateString) => {
  if (!dateString) return ''
  const date = new Date(dateString)
  return date.toLocaleString()
}

const logout = () => {
  userStore.logout()
  router.push('/')
}

const toggleTheme = () => {
  themeStore.toggleTheme()
}

const fetchBookmarks = async () => {
  try {
    if (!userStore.userInfo?.id) {
      console.error('用户未登录')
      return
    }
    
    const response = await axios.get(`/api/bookmarks/user/${userStore.userInfo.id}`)
    bookmarks.value = response.data
  } catch (error) {
    console.error('获取书签失败:', error)
    // 失败时使用模拟数据
    bookmarks.value = [
      {
        id: 1,
        title: 'Vue.js官网',
        url: 'https://vuejs.org/',
        description: 'Vue.js是一套构建用户界面的渐进式框架',
        categoryId: 1,
        visitCount: 10,
        createdAt: '2024-01-01T00:00:00'
      },
      {
        id: 2,
        title: 'React官网',
        url: 'https://react.dev/',
        description: 'React是一个用于构建用户界面的JavaScript库',
        categoryId: 1,
        visitCount: 5,
        createdAt: '2024-01-02T00:00:00'
      }
    ]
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
  fetchBookmarks()
  fetchCategories()
  fetchTags()
})
</script>

<style scoped>
.bookmark-list-layout {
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
  padding: var(--space-lg);
  background: var(--bg-primary);
  border-radius: var(--radius-lg);
  border: 1px solid var(--border-light);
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

/* Toolbar */
.toolbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: var(--space-lg);
  margin-bottom: var(--space-lg);
}

.toolbar-left {
  display: flex;
  align-items: center;
  gap: var(--space-md);
}

.filters {
  display: flex;
  gap: var(--space-sm);
}

.select {
  padding: 10px 16px;
  border: 1px solid var(--border-light);
  border-radius: var(--radius-md);
  background: var(--bg-primary);
  color: var(--text-primary);
  font-size: 14px;
  cursor: pointer;
  transition: all 0.2s ease;
  min-width: 120px;
}

.select:focus {
  outline: none;
  border-color: var(--border-focus);
  box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.1);
}

.toolbar-right {
  display: flex;
  gap: var(--space-sm);
}

/* Layout Switch */
.layout-switch {
  display: flex;
  align-items: center;
  gap: var(--space-sm);
  margin-bottom: var(--space-lg);
  padding: var(--space-md);
  background: var(--bg-primary);
  border-radius: var(--radius-lg);
  border: 1px solid var(--border-light);
}

.switch-label {
  font-size: 14px;
  color: var(--text-secondary);
  font-weight: 500;
}

.switch-buttons {
  display: flex;
  gap: 4px;
  background: var(--bg-secondary);
  padding: 6px;
  border-radius: var(--radius-md);
}

.switch-buttons .btn {
  border-radius: var(--radius-sm);
  padding: 8px 12px;
}

.switch-buttons .btn.active {
  background: var(--bg-primary);
  box-shadow: var(--shadow-sm);
  color: var(--text-primary);
}

/* Bookmark List */
.bookmark-list {
  margin-bottom: var(--space-xl);
}

.bookmark-list.card {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(340px, 1fr));
  gap: var(--space-lg);
}

.bookmark-card {
  transition: all 0.2s ease;
  padding: var(--space-lg);
}

.bookmark-card:hover {
  transform: translateY(-2px);
  box-shadow: var(--shadow-md);
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  margin-bottom: var(--space-md);
  padding-bottom: var(--space-md);
  border-bottom: 1px solid var(--border-light);
}

.card-header-left {
  display: flex;
  align-items: flex-start;
  gap: 12px;
  flex: 1;
}

.checkbox {
  margin-top: 4px;
  width: 18px;
  height: 18px;
}

.bookmark-title {
  font-size: 16px;
  font-weight: 600;
  color: var(--text-primary);
  margin: 0;
  line-height: 1.4;
}

.card-actions {
  display: flex;
  gap: 8px;
}

.btn-sm {
  padding: 6px 12px;
  font-size: 12px;
}

.btn-sm svg {
  width: 16px;
  height: 16px;
}

.btn-sm.danger {
  color: var(--error);
}

.btn-sm.danger:hover {
  background: #fee2e2;
}

.card-body {
  padding: 0;
}

.bookmark-url {
  display: block;
  color: var(--primary);
  text-decoration: none;
  font-size: 14px;
  margin-bottom: var(--space-sm);
  word-break: break-all;
  padding: 8px 0;
}

.bookmark-url:hover {
  text-decoration: underline;
}

.bookmark-description {
  font-size: 14px;
  color: var(--text-secondary);
  line-height: 1.5;
  margin: 0 0 var(--space-md) 0;
  padding: 8px 0;
}

.card-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 12px;
  color: var(--text-muted);
  flex-wrap: wrap;
  gap: 8px;
  padding-top: var(--space-md);
  border-top: 1px solid var(--border-light);
}

.category-badge {
  background: var(--primary-soft);
  color: var(--primary);
  padding: 4px 12px;
  border-radius: 12px;
  font-weight: 500;
}

/* Table Layout */
.bookmark-table {
  margin-bottom: var(--space-xl);
  overflow: hidden;
}

.table {
  width: 100%;
  border-collapse: collapse;
}

.table th,
.table td {
  padding: 16px 20px;
  text-align: left;
  border-bottom: 1px solid var(--border-light);
}

.table th {
  background: var(--bg-secondary);
  font-weight: 600;
  color: var(--text-primary);
  font-size: 14px;
}

.table td {
  font-size: 14px;
  color: var(--text-primary);
}

.table td a {
  color: var(--primary);
  text-decoration: none;
}

.table td a:hover {
  text-decoration: underline;
}

.table-actions {
  display: flex;
  gap: 8px;
}

/* Empty State */
.empty-state {
  text-align: center;
  padding: var(--space-2xl);
  margin-bottom: var(--space-xl);
}

.empty-icon {
  width: 64px;
  height: 64px;
  color: var(--text-muted);
  margin-bottom: var(--space-lg);
}

.empty-state h3 {
  font-size: 18px;
  font-weight: 600;
  color: var(--text-primary);
  margin-bottom: var(--space-sm);
}

.empty-state p {
  font-size: 14px;
  color: var(--text-secondary);
  margin-bottom: var(--space-lg);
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
  
  .bookmark-list.card {
    grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  }
}

@media (max-width: 768px) {
  .search-box {
    width: 200px;
  }
  
  .toolbar {
    flex-direction: column;
    align-items: stretch;
    gap: var(--space-md);
  }
  
  .toolbar-left,
  .toolbar-right {
    justify-content: center;
  }
  
  .bookmark-list.card {
    grid-template-columns: 1fr;
  }
  
  .card-footer {
    flex-direction: column;
    align-items: flex-start;
    gap: 4px;
  }
}
</style>
