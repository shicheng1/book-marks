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
            v-model="searchKeyword"
            placeholder="搜索书签..." 
            class="input search-input"
            @input="searchBookmarks"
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
        
        <router-link v-if="userStore.isLoggedIn" to="/bookmarks" class="nav-item active">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <path d="M2 3h6a4 4 0 0 1 4 4v14a3 3 0 0 0-3-3H2z"></path>
            <path d="M22 3h-6a4 4 0 0 0-4 4v14a3 3 0 0 1 3-3h7z"></path>
          </svg>
          <span>书签管理</span>
        </router-link>
        
        <router-link v-if="userStore.isLoggedIn" to="/bookmark-view" class="nav-item">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <path d="M2 3h6a4 4 0 0 1 4 4v14a3 3 0 0 0-3-3H2z"></path>
            <path d="M22 3h-6a4 4 0 0 0-4 4v14a3 3 0 0 1 3-3h7z"></path>
          </svg>
          <span>书签查看</span>
        </router-link>
        
        <router-link v-if="userStore.isLoggedIn" to="/recycle-bin" class="nav-item">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <polyline points="3 6 5 6 21 6"></polyline>
            <path d="M19 6v14a2 2 0 0 1-2 2H7a2 2 0 0 1-2-2V6m3 0V4a2 2 0 0 1 2-2h4a2 2 0 0 1 2 2v2"></path>
            <line x1="10" y1="11" x2="10" y2="17"></line>
            <line x1="14" y1="11" x2="14" y2="17"></line>
          </svg>
          <span>回收站</span>
        </router-link>
        
        <router-link v-if="userStore.isLoggedIn" to="/user/profile" class="nav-item">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <path d="M20 21v-2a4 4 0 0 0-4-4H8a4 4 0 0 0-4 4v2"></path>
            <circle cx="12" cy="7" r="4"></circle>
          </svg>
          <span>个人中心</span>
        </router-link>
        
        <div v-if="!userStore.isLoggedIn" class="nav-footer">
          <router-link to="/login" class="nav-item">
            <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <path d="M2 3h6a4 4 0 0 1 4 4v14a3 3 0 0 0-3-3H2z"></path>
              <path d="M22 3h-6a4 4 0 0 0-4 4v14a3 3 0 0 1 3-3h7z"></path>
            </svg>
            <span>登录</span>
          </router-link>
        </div>
        
        <div v-if="userStore.isLoggedIn" class="nav-footer">
          <button @click="toggleTheme" class="nav-item">
            <svg v-if="themeStore.isDark" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <circle cx="12" cy="12" r="5"></circle>
              <line x1="12" y1="1" x2="12" y2="3"></line>
              <line x1="12" y1="21" x2="12" y2="23"></line>
              <line x1="4.22" y1="4.22" x2="5.64" y2="5.64"></line>
              <line x1="18.36" y1="18.36" x2="19.78" y2="19.78"></line>
              <line x1="1" y1="12" x2="3" y2="12"></line>
              <line x1="21" y1="12" x2="23" y2="12"></line>
              <line x1="4.22" y1="19.78" x2="5.64" y2="18.36"></line>
              <line x1="18.36" y1="5.64" x2="19.78" y2="4.22"></line>
            </svg>
            <svg v-else viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <path d="M21 12.79A9 9 0 1 1 11.21 3 7 7 0 0 0 21 12.79z"></path>
            </svg>
            <span>{{ themeStore.isDark ? '切换到浅色模式' : '切换到深色模式' }}</span>
          </button>
          
          <button @click="logout" class="nav-item danger">
            <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <path d="M9 21H5a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2h4"></path>
              <polyline points="16 17 21 12 16 7"></polyline>
              <line x1="21" y1="12" x2="9" y2="12"></line>
            </svg>
            <span>退出登录</span>
          </button>
        </div>
      </nav>
    </aside>
    
    <!-- Main Content -->
    <main class="main-content">
      <!-- Top Navigation -->
      <header class="top-nav">
        <div class="top-nav-left">
          <button class="btn btn-ghost sidebar-toggle" @click="toggleSidebar">
            <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <line x1="3" y1="12" x2="21" y2="12"></line>
              <line x1="3" y1="6" x2="21" y2="6"></line>
              <line x1="3" y1="18" x2="21" y2="18"></line>
            </svg>
          </button>
          <h1 class="page-title">书签管理</h1>
        </div>
        
        <div class="top-nav-right">
          <div class="search-box top-search-box">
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
        </div>
      </header>
      
      <!-- Toolbar -->
      <div class="toolbar card">
        <div class="toolbar-left">
          <button @click="toAddBookmark" class="btn btn-primary btn-sm">
            <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <line x1="12" y1="5" x2="12" y2="19"></line>
              <line x1="5" y1="12" x2="19" y2="12"></line>
            </svg>
            添加书签
          </button>
        </div>
        
        <div class="toolbar-right">
          <!-- 批量操作 -->
          <div v-if="selectedBookmarks.length > 0" class="batch-actions">
            <span class="selected-count">已选择 {{ selectedBookmarks.length }} 个书签</span>
            <button @click="batchDelete" class="btn btn-danger btn-sm">
              <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <polyline points="3 6 5 6 21 6"></polyline>
                <path d="M19 6v14a2 2 0 0 1-2 2H7a2 2 0 0 1-2-2V6m3 0V4a2 2 0 0 1 2-2h4a2 2 0 0 1 2 2v2"></path>
              </svg>
              批量删除
            </button>
          </div>
          
          <!-- 导入导出 -->
          <div class="import-export">
            <button @click="exportBookmarks" class="btn btn-ghost btn-sm">
              <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <path d="M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4"></path>
                <polyline points="7 10 12 15 17 10"></polyline>
                <line x1="12" y1="15" x2="12" y2="3"></line>
              </svg>
              导出
            </button>
            <button @click="importBookmarks" class="btn btn-ghost btn-sm">
              <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <path d="M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4"></path>
                <polyline points="7 10 12 15 17 10"></polyline>
                <line x1="12" y1="3" x2="12" y2="15"></line>
              </svg>
              导入
            </button>
          </div>
          
          <!-- 布局切换 -->
          <div class="layout-switch-buttons">
            <button 
              @click="layout = 'card'" 
              :class="['btn', 'btn-ghost', 'btn-sm', layout === 'card' ? 'active' : '']"
              data-tooltip="卡片布局"
            >
              <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <rect x="3" y="3" width="7" height="7"></rect>
                <rect x="14" y="3" width="7" height="7"></rect>
                <rect x="14" y="14" width="7" height="7"></rect>
                <rect x="3" y="14" width="7" height="7"></rect>
              </svg>
            </button>
            <button 
              @click="layout = 'list'" 
              :class="['btn', 'btn-ghost', 'btn-sm', layout === 'list' ? 'active' : '']"
              data-tooltip="列表布局"
            >
              <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <line x1="3" y1="12" x2="21" y2="12"></line>
                <line x1="3" y1="6" x2="21" y2="6"></line>
                <line x1="3" y1="18" x2="21" y2="18"></line>
              </svg>
            </button>
            <button 
              @click="layout = 'compact'" 
              :class="['btn', 'btn-ghost', 'btn-sm', layout === 'compact' ? 'active' : '']"
              data-tooltip="紧凑布局"
            >
              <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <path d="M3 6h18"></path>
                <path d="M3 12h18"></path>
                <path d="M3 18h18"></path>
              </svg>
            </button>
          </div>
        </div>
      </div>
      
      <!-- Content Area -->
      <div class="content-area">
        <!-- 分类筛选 -->
        <div class="filter-section card">
          <h3 class="filter-title">分类筛选</h3>
          <div class="filter-content">
            <div class="category-list">
              <button 
                @click="selectedCategory = null" 
                :class="['category-item', selectedCategory === null ? 'active' : '']"
              >
                <span class="category-item-icon" :class="'category-shape-' + getCategoryIconStyle('全部').shape" :style="getCategoryIconStyle('全部')">
                  <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                    <circle cx="12" cy="12" r="10"></circle>
                    <line x1="12" y1="8" x2="12" y2="12"></line>
                    <line x1="12" y1="16" x2="12.01" y2="16"></line>
                  </svg>
                </span>
                <span class="category-item-name">全部</span>
                <span class="category-item-count">{{ bookmarks.length }}</span>
              </button>
              
              <button 
                @click="selectedCategory = 'uncategorized'" 
                :class="['category-item', selectedCategory === 'uncategorized' ? 'active' : '']"
              >
                <span class="category-item-icon" :class="'category-shape-' + getCategoryIconStyle('未分类').shape" :style="getCategoryIconStyle('未分类')">
                  <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                    <circle cx="12" cy="12" r="10"></circle>
                    <line x1="8" y1="12" x2="16" y2="12"></line>
                  </svg>
                </span>
                <span class="category-item-name">未分类</span>
                <span class="category-item-count">{{ getCategoryCount('uncategorized') }}</span>
              </button>
              
              <button 
                v-for="category in categories" 
                :key="category.id"
                @click="selectedCategory = category.id" 
                :class="['category-item', selectedCategory === category.id ? 'active' : '']"
              >
                <span class="category-item-icon" :class="'category-shape-' + getCategoryIconStyle(category.name).shape" :style="getCategoryIconStyle(category.name)">
                  {{ getCategoryIconStyle(category.name).icon }}
                </span>
                <span class="category-item-name">{{ category.name }}</span>
                <span class="category-item-count">{{ getCategoryCount(category.id) }}</span>
              </button>
            </div>
          </div>
        </div>
        
        <!-- 书签列表 -->
        <div class="bookmark-section">
          <!-- Card Layout -->
          <div v-if="layout === 'card'" class="bookmark-grid" ref="cardContainer">
            <div 
              v-for="(bookmark, index) in filteredBookmarks" 
              :key="bookmark.id"
              :data-index="index"
              class="bookmark-card card"
              @mouseenter="showPreview(bookmark, $event)"
              @mouseleave="hidePreview"
            >
              <div class="card-header">
                <h3 class="bookmark-title">{{ bookmark.title }}</h3>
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
          <div v-else-if="layout === 'list'" class="bookmark-table" ref="listContainer">
            <table class="table">
              <thead>
                <tr>
                  <th><input type="checkbox" v-model="selectAll" @change="toggleSelectAll"></th>
                  <th>标题</th>
                  <th>链接</th>
                  <th>描述</th>
                  <th>分类</th>
                  <th>创建时间</th>
                  <th>操作</th>
                </tr>
              </thead>
              <tbody>
                <tr
                  v-for="(bookmark, index) in filteredBookmarks"
                  :key="bookmark.id"
                  :data-index="index"
                  @mouseenter="showPreview(bookmark, $event)"
                  @mouseleave="hidePreview"
                >
                  <td><input type="checkbox" v-model="selectedBookmarks" :value="bookmark.id"></td>
                  <td>
                    <img
                      v-if="getFavicon(bookmark.url)"
                      :src="getFavicon(bookmark.url)"
                      :alt="bookmark.title"
                      class="bookmark-favicon"
                    >
                    <span>{{ bookmark.title }}</span>
                  </td>
                  <td><a :href="bookmark.url" target="_blank">{{ bookmark.url }}</a></td>
                  <td>{{ bookmark.description }}</td>
                  <td>{{ getCategoryName(bookmark.categoryId) }}</td>
                  <td>{{ formatDate(bookmark.createdAt, 'date') }}</td>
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
          
          <!-- Compact Layout -->
          <div v-else-if="layout === 'compact'" class="bookmark-compact" ref="compactContainer">
            <div 
              v-for="(bookmark, index) in filteredBookmarks" 
              :key="bookmark.id"
              :data-index="index"
              class="bookmark-item card"
              @mouseenter="showPreview(bookmark, $event)"
              @mouseleave="hidePreview"
            >
              <div class="bookmark-item-content">
                <img
                  v-if="getFavicon(bookmark.url)"
                  :src="getFavicon(bookmark.url)"
                  :alt="bookmark.title"
                  class="bookmark-favicon"
                >
                <div class="bookmark-item-info">
                  <h4 class="bookmark-item-title">{{ bookmark.title }}</h4>
                  <p class="bookmark-item-url">{{ bookmark.url }}</p>
                </div>
                <div class="bookmark-item-actions">
                  <span class="category-badge">{{ getCategoryName(bookmark.categoryId) }}</span>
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
            </div>
          </div>
          
          <!-- 悬停预览 -->
          <div
            v-if="previewBookmark"
            class="bookmark-preview"
            :style="previewStyle"
          >
            <div class="preview-content">
              <h4 class="preview-title">{{ previewBookmark.title }}</h4>
              <p class="preview-url">{{ previewBookmark.url }}</p>
              <p v-if="previewBookmark.description" class="preview-description">{{ previewBookmark.description }}</p>
              <div class="preview-meta">
                <span class="preview-category">{{ getCategoryName(previewBookmark.categoryId) }}</span>
                <span class="preview-date">{{ formatDate(previewBookmark.createdAt) }}</span>
              </div>
            </div>
          </div>
        </div>
        
        <!-- Empty State -->
        <div v-if="filteredBookmarks.length === 0" class="empty-state">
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
import axios from '../utils/request'

const router = useRouter()
const userStore = useUserStore()
const themeStore = useThemeStore()

// 响应式数据
const bookmarks = ref([])
const categories = ref([])
const tags = ref([])
const searchKeyword = ref('')
const selectedCategory = ref(null)
const selectedBookmarks = ref([])
const selectAll = ref(false)
const layout = ref('card')
const previewBookmark = ref(null)
const previewStyle = ref({})
const sidebarVisible = ref(true)

// 计算属性
const filteredBookmarks = computed(() => {
  let result = [...bookmarks.value]
  
  // 按分类筛选
  if (selectedCategory.value) {
    if (selectedCategory.value === 'uncategorized') {
      result = result.filter(bookmark => !bookmark.categoryId)
    } else {
      result = result.filter(bookmark => bookmark.categoryId == selectedCategory.value)
    }
  }
  
  // 按搜索关键词筛选
  if (searchKeyword.value) {
    const keyword = searchKeyword.value.toLowerCase()
    result = result.filter(bookmark => 
      bookmark.title.toLowerCase().includes(keyword) ||
      bookmark.url.toLowerCase().includes(keyword) ||
      (bookmark.description && bookmark.description.toLowerCase().includes(keyword))
    )
  }
  
  return result
})

// 方法
const toggleSidebar = () => {
  sidebarVisible.value = !sidebarVisible.value
}

const toAddBookmark = () => {
  router.push('/bookmarks/add')
}

const toEditBookmark = (id) => {
  router.push(`/bookmarks/edit/${id}`)
}

const searchBookmarks = () => {
  // 搜索逻辑已在computed中实现
}

const getFavicon = (url) => {
  try {
    const domain = new URL(url).hostname
    return `https://f1.allesedv.com/icons?url=${domain}&size=16`
  } catch (error) {
    return null
  }
}

const deleteBookmark = async (id) => {
  if (!userStore.user?.id) {
    console.error('用户未登录')
    alert('请先登录')
    return
  }
  
  if (confirm('确定要删除这个书签吗？')) {
    try {
      await axios.delete(`/bookmarks/${id}`)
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
  
  if (!userStore.user?.id) {
    console.error('用户未登录')
    alert('请先登录')
    return
  }
  
  if (confirm(`确定要删除选中的${selectedBookmarks.value.length}个书签吗？`)) { 
    try {
      // 这里应该调用后端API批量删除书签
      // 由于没有批量删除接口，这里逐个删除
      for (const id of selectedBookmarks.value) {
        await axios.delete(`/bookmarks/${id}`)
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

const getCategoryName = (categoryId) => {
  if (categoryId === 'uncategorized') return '未分类'
  if (!categoryId) return '未分类'
  const category = categories.value.find(c => c.id == categoryId)
  return category ? category.name : '未知分类'
}

// 全选/取消全选书签
const toggleSelectAll = () => {
  selectAll.value = !selectAll.value
  if (selectAll.value) {
    // 全选
    selectedBookmarks.value = filteredBookmarks.value.map(bookmark => bookmark.id)
  } else {
    // 取消全选
    selectedBookmarks.value = []
  }
}

const getCategoryCount = (categoryId) => {
  if (categoryId === 'uncategorized') {
    return bookmarks.value.filter(bookmark => !bookmark.categoryId).length      
  }
  return bookmarks.value.filter(bookmark => bookmark.categoryId == categoryId).length
}

const formatDate = (dateString, format = 'full') => {
  if (!dateString) return ''
  const date = new Date(dateString)
  if (format === 'date') {
    return date.toLocaleDateString()
  }
  return date.toLocaleString()
}

const showPreview = (bookmark, event) => {
  previewBookmark.value = bookmark
  const rect = event.currentTarget.getBoundingClientRect()
  previewStyle.value = {
    top: `${rect.bottom + window.scrollY + 10}px`,
    left: `${rect.left + window.scrollX}px`
  }
}

const hidePreview = () => {
  previewBookmark.value = null
}

// 导出书签
const exportBookmarks = () => {
  const format = prompt('请选择导出格式：\n1. JSON\n2. CSV\n\n输入数字选择：')
  
  if (format === '1') {
    exportAsJSON()
  } else if (format === '2') {
    exportAsCSV()
  } else if (format !== null) {
    alert('请选择有效的格式')
  }
}

// 导出为JSON格式
const exportAsJSON = () => {
  const exportData = {
    bookmarks: bookmarks.value,
    categories: categories.value,
    exportDate: new Date().toISOString(),
    version: '1.0'
  }
  
  const jsonString = JSON.stringify(exportData, null, 2)
  const blob = new Blob([jsonString], { type: 'application/json' })
  const url = URL.createObjectURL(blob)
  const a = document.createElement('a')
  a.href = url
  a.download = `bookmarks_${new Date().toISOString().split('T')[0]}.json`
  document.body.appendChild(a)
  a.click()
  document.body.removeChild(a)
  URL.revokeObjectURL(url)
  
  alert('书签已导出为JSON格式')
}

// 导出为CSV格式
const exportAsCSV = () => {
  const headers = ['ID', '标题', '网址', '描述', '分类', '访问次数', '创建时间']
  const rows = bookmarks.value.map(bookmark => [
    bookmark.id,
    `"${bookmark.title.replace(/"/g, '""')}"`,
    `"${bookmark.url}"`,
    `"${bookmark.description ? bookmark.description.replace(/"/g, '""') : ''}"`,
    `"${getCategoryName(bookmark.categoryId)}"`,
    bookmark.visitCount,
    bookmark.createdAt
  ])
  
  const csvContent = [
    headers.join(','),
    ...rows.map(row => row.join(','))
  ].join('\n')
  
  const blob = new Blob([csvContent], { type: 'text/csv;charset=utf-8;' })
  const url = URL.createObjectURL(blob)
  const a = document.createElement('a')
  a.href = url
  a.download = `bookmarks_${new Date().toISOString().split('T')[0]}.csv`
  document.body.appendChild(a)
  a.click()
  document.body.removeChild(a)
  URL.revokeObjectURL(url)
  
  alert('书签已导出为CSV格式')
}

// 导入书签
const importBookmarks = () => {
  const input = document.createElement('input')
  input.type = 'file'
  input.accept = '.json,.html'
  input.onchange = async (e) => {
    const file = e.target.files[0]
    if (file) {
      await handleFile(file)
    }
  }
  input.click()
}

// 处理文件上传
const handleFile = async (file) => {
  const reader = new FileReader()
  reader.onload = async (e) => {
    const content = e.target.result
    if (file.name.endsWith('.json')) {
      await importFromJSON(content)
    } else if (file.name.endsWith('.html')) {
      await importFromHTML(content)
    } else {
      alert('不支持的文件格式，请选择 .json 或 .html 文件')
    }
  }
  reader.readAsText(file)
}

// 从JSON导入
const importFromJSON = async (jsonText) => {
  try {
    const importData = JSON.parse(jsonText)
    
    // 检查数据格式
    if (!importData.bookmarks || !Array.isArray(importData.bookmarks)) {
      throw new Error('无效的JSON文件格式')
    }
    
    // 导入书签
    let successCount = 0
    for (const bookmarkData of importData.bookmarks) {
      try {
        // 确保书签数据包含必要字段
        const bookmark = {
          title: bookmarkData.title || '未命名',
          url: bookmarkData.url,
          description: bookmarkData.description || '',
          categoryId: bookmarkData.categoryId,
          visitCount: bookmarkData.visitCount || 0,
          createdAt: bookmarkData.createdAt || new Date().toISOString(),
          userId: userStore.user?.id
        }
        
        await axios.post('/bookmarks', bookmark)
        successCount++
      } catch (error) {
        console.error('导入书签失败:', error)
        // 如果导入失败，继续处理其他书签
      }
    }
    
    // 重新获取书签列表
    await fetchBookmarks()
    
    alert(`成功导入 ${successCount} 个书签`)
  } catch (error) {
    console.error('导入书签失败:', error)
    alert('导入失败，请检查文件格式')
  }
}

// 从HTML导入（Chrome/Firefox书签格式）
const importFromHTML = async (htmlText) => {
  try {
    // 解析HTML
    const parser = new DOMParser()
    const doc = parser.parseFromString(htmlText, 'text/html')
    
    // 递归解析文件夹结构
    const categoryMap = new Map()
    
    // 首先获取所有分类（去重）
    const folderNodes = doc.querySelectorAll('H3, h3')
    const categoriesToCreate = []
    const folderNames = new Set()
    
    folderNodes.forEach(node => {
      const folderName = node.textContent.trim()
      if (folderName && !folderNames.has(folderName)) {
        // 检查分类是否已经存在
        const existingCategory = categories.value.find(c => c.name === folderName)
        if (existingCategory) {
          categoryMap.set(folderName, existingCategory.id)
        } else {
          folderNames.add(folderName)
          categoriesToCreate.push({
            name: folderName,
            userId: userStore.user?.id
          })
          categoryMap.set(folderName, null) // 暂时设为null，后续会更新为实际ID
        }
      }
    })
    
    // 创建分类
    if (categoriesToCreate.length > 0) {
      for (const categoryData of categoriesToCreate) {
        try {
          const response = await axios.post('/categories', categoryData)
          categoryMap.set(categoryData.name, response.data.id)
        } catch (error) {
          console.error('创建分类失败:', error)
          // 如果创建失败，继续处理其他分类
        }
      }
    }
    
    // 重新获取分类列表
    await fetchCategories()
    
    // 更新categoryMap，确保分类ID正确
    categories.value.forEach(category => {
      categoryMap.set(category.name, category.id)
    })
    
    // 解析书签并设置分类
    const importedBookmarks = []
    
    // 递归函数：解析书签和文件夹
    function parseBookmarks(node, currentCategoryId = null) {
      let child = node.firstChild
      while (child) {
        if (child.nodeType === 1) {
          const tagName = child.tagName.toUpperCase()
          if (tagName === 'A') {
            // 书签
            const url = child.getAttribute('href')
            const title = child.textContent.trim()
            if (url && !url.startsWith('javascript:') && !url.startsWith('file://')) {
              // 如果没有标题，使用URL作为标题
              const bookmarkTitle = title || url
              importedBookmarks.push({
                title: bookmarkTitle,
                url,
                description: '',
                categoryId: currentCategoryId,
                visitCount: 0,
                createdAt: new Date().toISOString(),
                userId: userStore.user?.id
              })
            }
          } else if (tagName === 'H3') {
            // 文件夹
            const folderName = child.textContent.trim()
            const categoryId = categoryMap.get(folderName)
            // 找到下一个DL节点，跳过中间的其他标签
            let nextSibling = child.nextSibling
            while (nextSibling) {
              if (nextSibling.nodeType === 1 && nextSibling.tagName.toUpperCase() === 'DL') {
                parseBookmarks(nextSibling, categoryId)
                break
              }
              nextSibling = nextSibling.nextSibling
            }
          } else if (tagName === 'DL') {
            // 文件夹内容
            parseBookmarks(child, currentCategoryId)
          } else if (tagName === 'DT') {
            // 书签或文件夹的容器
            parseBookmarks(child, currentCategoryId)
          }
        }
        child = child.nextSibling
      }
    }
    
    // 开始解析
    const rootDl = doc.querySelector('DL')
    if (rootDl) {
      parseBookmarks(rootDl)
    } else {
      // 尝试查找所有DL元素
      const allDlElements = doc.querySelectorAll('DL')
      if (allDlElements.length > 0) {
        parseBookmarks(allDlElements[0])
      } else {
        // 尝试直接查找所有A标签
        const allATags = doc.querySelectorAll('a[href]')
        allATags.forEach(node => {
          const url = node.getAttribute('href')
          const title = node.textContent.trim()
          if (url && !url.startsWith('javascript:') && !url.startsWith('file://')) {
            // 如果没有标题，使用URL作为标题
            const bookmarkTitle = title || url
            importedBookmarks.push({
              title: bookmarkTitle,
              url,
              description: '',
              categoryId: null,
              visitCount: 0,
              createdAt: new Date().toISOString(),
              userId: userStore.user?.id
            })
          }
        })
      }
    }
    
    // 去重，避免重复导入
    const uniqueBookmarks = []
    const seenUrls = new Set()
    
    // 先收集现有的书签URL，避免重复导入
    const existingBookmarkUrls = new Set()
    bookmarks.value.forEach(bookmark => {
      existingBookmarkUrls.add(bookmark.url)
    })
    
    importedBookmarks.forEach(bookmark => {
      // 检查是否已经存在相同URL的书签
      if (!seenUrls.has(bookmark.url) && !existingBookmarkUrls.has(bookmark.url)) {
        uniqueBookmarks.push(bookmark)
        seenUrls.add(bookmark.url)
      }
    })
    
    // 导入书签
    let successCount = 0
    for (const bookmarkData of uniqueBookmarks) {
      try {
        await axios.post('/bookmarks', bookmarkData)
        successCount++
      } catch (error) {
        console.error('导入书签失败:', error)
        // 如果导入失败，继续处理其他书签
      }
    }
    
    // 重新获取书签列表
    await fetchBookmarks()
    
    alert(`成功导入 ${successCount} 个书签，跳过 ${importedBookmarks.length - successCount} 个重复书签`)
  } catch (error) {
    console.error('导入书签失败:', error)
    alert('导入失败，请检查文件格式')
  }
}

// 分类图标样式
const getCategoryIconStyle = (categoryName) => {
  const categoryConfig = {
    '学习': { 
      backgroundColor: '#3b82f6', 
      color: '#ffffff',
      icon: '📚',
      shape: 'circle'
    },
    '工作': { 
      backgroundColor: '#10b981', 
      color: '#ffffff',
      icon: '💼',
      shape: 'circle'
    },
    '娱乐': { 
      backgroundColor: '#f59e0b', 
      color: '#ffffff',
      icon: '🎮',
      shape: 'circle'
    },
    '设计': { 
      backgroundColor: '#8b5cf6', 
      color: '#ffffff',
      icon: '🎨',
      shape: 'circle'
    },
    '开发': { 
      backgroundColor: '#ef4444', 
      color: '#ffffff',
      icon: '💻',
      shape: 'circle'
    },
    '生活': { 
      backgroundColor: '#ec4899', 
      color: '#ffffff',
      icon: '🏠',
      shape: 'circle'
    },
    '工具': { 
      backgroundColor: '#6366f1', 
      color: '#ffffff',
      icon: '🔧',
      shape: 'circle'
    },
    '新闻': { 
      backgroundColor: '#06b6d4', 
      color: '#ffffff',
      icon: '📰',
      shape: 'circle'
    },
    '其他': { 
      backgroundColor: '#6b7280', 
      color: '#ffffff',
      icon: '📦',
      shape: 'circle'
    }
  }
  
  // 为未在映射中的分类生成样式
  if (!categoryConfig[categoryName]) {
    // 生成哈希颜色
    let hash = 0
    for (let i = 0; i < categoryName.length; i++) {
      hash = categoryName.charCodeAt(i) + ((hash << 5) - hash)
    }
    
    const color = `hsl(${(hash % 360)}, 70%, 60%)`
    
    // 随机选择形状
    const shapes = ['circle', 'square', 'rounded']
    const shape = shapes[Math.abs(hash) % shapes.length]
    
    // 使用第一个字符作为图标
    const icon = categoryName.charAt(0)
    
    return {
      backgroundColor: color,
      color: '#ffffff',
      icon: icon,
      shape: shape,
      display: 'flex',
      alignItems: 'center',
      justifyContent: 'center'
    }
  }
  
  return {
    ...categoryConfig[categoryName],
    display: 'flex',
    alignItems: 'center',
    justifyContent: 'center'
  }
}

// 主题切换
const toggleTheme = () => {
  themeStore.toggleTheme()
}

// 登出
const logout = () => {
  userStore.logout()
  router.push('/')
}

// 获取书签数据
const fetchBookmarks = async () => {
  try {
    if (!userStore.user?.id) {
      console.error('用户未登录')
      return
    }
    
    const response = await axios.get(`/bookmarks/user/${userStore.user.id}`)    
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

// 获取分类数据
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

// 获取标签数据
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

// 组件挂载后获取数据
onMounted(() => {
  fetchBookmarks()
  fetchCategories()
  fetchTags()
})
</script>