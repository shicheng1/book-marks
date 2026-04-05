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
        
        <router-link v-if="userStore.isLoggedIn" to="/bookmarks" class="nav-item">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <path d="M2 3h6a4 4 0 0 1 4 4v14a3 3 0 0 0-3-3H2z"></path>
            <path d="M22 3h-6a4 4 0 0 0-4 4v14a3 3 0 0 1 3-3h7z"></path>
          </svg>
          <span>书签管理</span>
        </router-link>
        
        <router-link v-if="userStore.isLoggedIn" to="/bookmark-view" class="nav-item active">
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
        
        <!-- 常用分类 -->
        <div class="sidebar-section">
          <h3 class="sidebar-section-title">常用分类</h3>
          <div class="category-list">
            <div 
              v-for="category in categories" 
              :key="category.id"
              class="category-item"
              @click="selectCategory(category.id)"
            >
              <div 
                class="category-item-icon" 
                :class="['category-shape-' + getCategoryIconStyle(category.name).shape]"
                :style="getCategoryIconStyle(category.name)"
              >
                {{ getCategoryIconStyle(category.name).icon }}
              </div>
              <span class="category-item-name">{{ category.name }}</span>
              <span class="category-item-count">{{ getCategoryCount(category.id) }}</span>
            </div>
          </div>
        </div>
        
        <!-- 标签云 -->
        <div class="sidebar-section">
          <h3 class="sidebar-section-title">标签云</h3>
          <div class="tag-cloud">
            <span 
              v-for="tag in tags" 
              :key="tag.id"
              class="tag-item"
              @click="toggleTagFilter(tag.id)"
              :class="{ active: selectedTagsFilter.includes(tag.id) }"
            >
              {{ tag.name }}
            </span>
          </div>
        </div>
        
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
          <div v-if="isSearching" class="search-loading"></div>
          <select 
            v-model="selectedCategory" 
            class="select select-sm" 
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
          <h1>书签查看</h1>
          <p class="text-secondary">浏览和搜索您的所有书签</p>
        </div>

        <!-- Main Content Card -->
        <div class="main-content-card card">
          <!-- Category Filter Tabs -->
          <div class="tabs-header-with-layout">
            <div class="tabs-header">
              <button 
                class="tab-btn" 
                :class="{ active: activeTab === 'overview' }"
                @click="activeTab = 'overview'"
              >
                总览
              </button>
              <button 
                class="tab-btn" 
                :class="{ active: activeTab === 'categories' }"
                @click="activeTab = 'categories'"
              >
                标签分类
              </button>
            </div>
            <div class="layout-switch-buttons">
              <!-- 排序选项 -->
              <div class="sort-options">
                <select v-model="sortBy" class="select select-sm" @change="sortBookmarks">
                  <option value="createdAt">按创建时间</option>
                  <option value="title">按标题</option>
                  <option value="visitCount">按访问次数</option>
                </select>
                <button 
                  class="btn btn-ghost btn-sm" 
                  @click="toggleSortOrder"
                  :title="sortOrder === 'desc' ? '切换为升序' : '切换为降序'"
                >
                  <svg v-if="sortOrder === 'desc'" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                    <polyline points="6 9 12 15 18 9"></polyline>
                  </svg>
                  <svg v-else viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                    <polyline points="18 15 12 9 6 15"></polyline>
                  </svg>
                </button>
              </div>
              
              <!-- 布局切换 -->
              <div class="layout-buttons">
                <button 
                  class="btn btn-ghost btn-sm" 
                  :class="{ active: layout === 'card' }"
                  @click="layout = 'card'"
                  title="网格布局"
                >
                  <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                    <rect x="3" y="3" width="7" height="7"></rect>
                    <rect x="14" y="3" width="7" height="7"></rect>
                    <rect x="14" y="14" width="7" height="7"></rect>
                    <rect x="3" y="14" width="7" height="7"></rect>
                  </svg>
                </button>
                <button 
                  class="btn btn-ghost btn-sm" 
                  :class="{ active: layout === 'list' }"
                  @click="layout = 'list'"
                  title="列表布局"
                >
                  <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                    <line x1="8" y1="6" x2="21" y2="6"></line>
                    <line x1="8" y1="12" x2="21" y2="12"></line>
                    <line x1="8" y1="18" x2="21" y2="18"></line>
                    <line x1="3" y1="6" x2="3.01" y2="6"></line>
                    <line x1="3" y1="12" x2="3.01" y2="12"></line>
                    <line x1="3" y1="18" x2="3.01" y2="18"></line>
                  </svg>
                </button>
                <button 
                  class="btn btn-ghost btn-sm" 
                  :class="{ active: layout === 'compact' }"
                  @click="layout = 'compact'"
                  title="紧凑布局"
                >
                  <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                    <rect x="2" y="3" width="20" height="4"></rect>
                    <rect x="2" y="10" width="20" height="4"></rect>
                    <rect x="2" y="17" width="20" height="4"></rect>
                  </svg>
                </button>
              </div>
            </div>
          </div>
          
          <div v-if="activeTab === 'categories'" class="tabs-content">
            <!-- 分类列表 -->
            <div v-if="!viewingCategory">
              <div class="category-grid">
              <!-- 未分类卡片 -->
              <div 
                class="category-card"
                @click="viewCategory('uncategorized')"
              >
                <div 
                  class="category-icon category-shape-circle"
                  style="background-color: #6b7280; color: #ffffff;"
                >
                  📁
                </div>
                <h3 class="category-name">未分类</h3>
                <span class="category-count">{{ getCategoryCount('uncategorized') }} 个书签</span>
              </div>
              
              <!-- 普通分类卡片 -->
              <div 
                v-for="category in categories" 
                :key="category.id"
                class="category-card"
                @click="viewCategory(category.id)"
              >
                <div class="category-card-content">
                  <div 
                    class="category-icon" 
                    :class="['category-shape-' + getCategoryIconStyle(category.name).shape]"
                    :style="getCategoryIconStyle(category.name)"
                  >
                    {{ getCategoryIconStyle(category.name).icon }}
                  </div>
                  <h3 class="category-name">{{ category.name }}</h3>
                  <span class="category-count">{{ getCategoryCount(category.id) }} 个书签</span>
                  <div class="category-progress">
                    <div 
                      class="category-progress-bar" 
                      :style="{ 
                        width: Math.min((getCategoryCount(category.id) / Math.max(...bookmarks.map(b => getCategoryCount(b.categoryId)), 1)) * 100, 100) + '%',
                        backgroundColor: getCategoryIconStyle(category.name).backgroundColor
                      }"
                    ></div>
                  </div>
                </div>
              </div>
              </div>
            </div>
            
            <!-- 分类书签列表 -->
            <div v-else class="category-bookmarks">
              <button @click="backToCategories" class="btn btn-ghost btn-sm back-btn">
                <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                  <polyline points="15 18 9 12 15 6"></polyline>
                </svg>
                返回分类
              </button>
            </div>
          </div>

          <!-- Bookmark Content -->
          <div v-if="activeTab === 'overview' || (activeTab === 'categories' && viewingCategory)" class="bookmark-content">
            <!-- 统计信息 -->
            <div v-if="activeTab === 'overview' && !isLoading.bookmarks && !isLoading.categories && !isLoading.tags" class="stats-section">
              <div class="stats-grid">
                <div class="stat-card">
                  <div class="stat-icon">
                    <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                      <path d="M2 3h6a4 4 0 0 1 4 4v14a3 3 0 0 0-3-3H2z"></path>
                      <path d="M22 3h-6a4 4 0 0 0-4 4v14a3 3 0 0 1 3-3h7z"></path>
                    </svg>
                  </div>
                  <div class="stat-content">
                    <h3 class="stat-value">{{ bookmarks.length }}</h3>
                    <p class="stat-label">总书签数</p>
                  </div>
                </div>
                <div class="stat-card">
                  <div class="stat-icon">
                    <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                      <path d="M22 19a2 2 0 0 1-2 2H4a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2h5l2 3h9a2 2 0 0 1 2 2z"></path>
                    </svg>
                  </div>
                  <div class="stat-content">
                    <h3 class="stat-value">{{ categories.length }}</h3>
                    <p class="stat-label">分类数</p>
                  </div>
                </div>
                <div class="stat-card">
                  <div class="stat-icon">
                    <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                      <path d="M20.59 13.41l-7.17 7.17a2 2 0 0 1-2.83 0L2 12V2h10l8.59 8.59a2 2 0 0 1 0 2.82z"></path>
                      <line x1="7" y1="7" x2="7.01" y2="7"></line>
                    </svg>
                  </div>
                  <div class="stat-content">
                    <h3 class="stat-value">{{ tags.length }}</h3>
                    <p class="stat-label">标签数</p>
                  </div>
                </div>
                <div class="stat-card">
                  <div class="stat-icon">
                    <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                      <polyline points="22 12 18 12 15 21 9 3 6 12 2 12"></polyline>
                    </svg>
                  </div>
                  <div class="stat-content">
                    <h3 class="stat-value">{{ getUncategorizedCount() }}</h3>
                    <p class="stat-label">未分类</p>
                  </div>
                </div>
              </div>
            </div>
            
            <!-- Loading State -->
            <div v-if="isLoading.bookmarks" class="loading-state">
              <div class="loading-spinner"></div>
              <p>加载书签中...</p>
            </div>
            
            <!-- Bookmark List -->
            <div v-else-if="filteredBookmarks.length > 0">
              <!-- Card Layout -->
              <div v-if="layout === 'card'" class="bookmark-list card">
                <div 
                  v-for="(bookmark, index) in filteredBookmarks" 
                  :key="bookmark.id"
                  class="bookmark-card"
                  :data-index="index"
                  @mouseenter="showPreview(bookmark, $event)"
                  @mouseleave="hidePreview"
                >
                  <div class="card-header">
                    <div class="card-header-left">
                      <div class="bookmark-title-container">
                        <img 
                          v-if="getFavicon(bookmark.url)" 
                          :src="getFavicon(bookmark.url)" 
                          :alt="bookmark.title"
                          class="bookmark-favicon"
                          loading="lazy"
                        >
                        <h3 class="bookmark-title" v-html="highlightText(bookmark.title)"></h3>
                      </div>
                    </div>
                  </div>
                  <div class="card-body">
                    <!-- 封面图 -->
                    <div v-if="getCoverImage(bookmark.url)" class="bookmark-cover">
                      <img :src="getCoverImage(bookmark.url)" :alt="bookmark.title" class="cover-image" loading="lazy">
                    </div>
                    <a :href="bookmark.url" target="_blank" class="bookmark-url" v-html="highlightText(bookmark.url)"></a>
                    <p v-if="bookmark.description" class="bookmark-description" v-html="highlightText(bookmark.description)"></p>
                    <div class="card-footer">
                      <span class="category-badge">{{ getCategoryName(bookmark.categoryId) }}</span>
                      <span class="visit-count">访问 {{ bookmark.visitCount }} 次</span>
                      <span class="created-at">{{ formatDate(bookmark.createdAt) }}</span>
                    </div>
                  </div>
                </div>
              </div>

              <!-- List Layout -->
              <div v-else-if="layout === 'list'" class="bookmark-table">
                <table class="table">
                  <thead>
                    <tr>
                      <th>标题</th>
                      <th>网址</th>
                      <th>描述</th>
                      <th>分类</th>
                      <th>创建时间</th>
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
                      <td>
                        <img 
                          v-if="getFavicon(bookmark.url)" 
                          :src="getFavicon(bookmark.url)" 
                          :alt="bookmark.title"
                          class="bookmark-favicon"
                          loading="lazy"
                        >
                        <span>{{ bookmark.title }}</span>
                      </td>
                      <td><a :href="bookmark.url" target="_blank">{{ bookmark.url }}</a></td>
                      <td>{{ bookmark.description }}</td>
                      <td>{{ getCategoryName(bookmark.categoryId) }}</td>
                      <td>{{ formatDate(bookmark.createdAt, 'date') }}</td>
                    </tr>
                  </tbody>
                </table>
              </div>
              
              <!-- Compact Layout -->
              <div v-else-if="layout === 'compact'" class="bookmark-compact">
                <div 
                  v-for="bookmark in filteredBookmarks" 
                  :key="bookmark.id"
                  class="compact-item"
                  @mouseenter="showPreview(bookmark, $event)"
                  @mouseleave="hidePreview"
                >
                  <div class="compact-item-left">
                    <div class="compact-title-container">
                      <img 
                        v-if="getFavicon(bookmark.url)" 
                        :src="getFavicon(bookmark.url)" 
                        :alt="bookmark.title"
                        class="compact-favicon"
                        loading="lazy"
                      >
                      <a :href="bookmark.url" target="_blank" class="compact-title" v-html="highlightText(bookmark.title)"></a>
                    </div>
                  </div>
                  <div class="compact-item-right">
                    <span class="category-badge small">{{ getCategoryName(bookmark.categoryId) }}</span>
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
            <div v-else class="empty-state">
              <div class="empty-icon-container">
                <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" class="empty-icon">
                  <path d="M2 3h6a4 4 0 0 1 4 4v14a3 3 0 0 0-3-3H2z"></path>
                  <path d="M22 3h-6a4 4 0 0 0-4 4v14a3 3 0 0 1 3-3h7z"></path>
                </svg>
              </div>
              <h3>暂无书签</h3>
              <p class="text-secondary">您还没有添加任何书签</p>
              <div class="empty-actions">
                <router-link v-if="userStore.isLoggedIn" to="/bookmarks" class="btn btn-primary">
                  <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" class="btn-icon">
                    <line x1="12" y1="5" x2="12" y2="19"></line>
                    <line x1="5" y1="12" x2="19" y2="12"></line>
                  </svg>
                  添加书签
                </router-link>
                <router-link v-else to="/login" class="btn btn-primary">
                  <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" class="btn-icon">
                    <path d="M15 3h4a2 2 0 0 1 2 2v14a2 2 0 0 1-2 2h-4"></path>
                    <polyline points="10 17 15 12 10 7"></polyline>
                    <line x1="21" y1="12" x2="3" y2="12"></line>
                  </svg>
                  登录添加
                </router-link>
              </div>
            </div>
          </div>
        </div>
      </div>
    </main>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, onUnmounted } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '../stores/user'
import { useThemeStore } from '../stores/theme'
import axios from '../utils/request'

// 路由和状态管理
const router = useRouter()
const userStore = useUserStore()
const themeStore = useThemeStore()

// 状态变量
const searchKeyword = ref('')
const selectedCategory = ref('0')
const selectedTagsFilter = ref([])
const layout = ref('card')
const activeTab = ref('overview')
const viewingCategory = ref(null)

// 排序选项
const sortBy = ref('createdAt')
const sortOrder = ref('desc')

// 悬停预览
const previewBookmark = ref(null)
const previewStyle = ref({})

// 搜索状态
const isSearching = ref(false)

// 加载状态
const isLoading = ref({
  bookmarks: false,
  categories: false,
  tags: false
})

// 数据存储
const bookmarks = ref([])
const categories = ref([])
const tags = ref([])

// 搜索防抖
let searchTimeout = null

// 组件生命周期
onMounted(() => {
  fetchData()
})

onUnmounted(() => {
  if (searchTimeout) {
    clearTimeout(searchTimeout)
  }
})

// 数据获取函数
const fetchData = () => {
  fetchBookmarks()
  fetchCategories()
  fetchTags()
}

const fetchBookmarks = async () => {
  try {
    isLoading.value.bookmarks = true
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
  } finally {
    isLoading.value.bookmarks = false
  }
}

const fetchCategories = async () => {
  try {
    isLoading.value.categories = true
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
  } finally {
    isLoading.value.categories = false
  }
}

const fetchTags = async () => {
  try {
    isLoading.value.tags = true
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
  } finally {
    isLoading.value.tags = false
  }
}

// 计算属性
const filteredBookmarks = computed(() => {
  let result = [...bookmarks.value]
  
  // 按分类筛选
  if (activeTab.value === 'categories' && viewingCategory.value) {
    if (viewingCategory.value === 'uncategorized') {
      result = result.filter(bookmark => !bookmark.categoryId)
    } else {
      result = result.filter(bookmark => bookmark.categoryId == viewingCategory.value)
    }
  } else if (selectedCategory.value !== '0') {
    result = result.filter(bookmark => bookmark.categoryId == selectedCategory.value)
  }
  
  // 按标签筛选
  if (selectedTagsFilter.value.length > 0) {
    result = result.filter(bookmark => {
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
  
  // 排序
  result.sort((a, b) => {
    // 先按分类ID排序（未分类的在最后）
    const categoryA = a.categoryId || 999999
    const categoryB = b.categoryId || 999999
    if (categoryA !== categoryB) {
      return categoryA - categoryB
    }
    
    // 再按置顶和收藏状态排序
    if (a.isPinned && !b.isPinned) return -1
    if (!a.isPinned && b.isPinned) return 1
    if (a.isStarred && !b.isStarred) return -1
    if (!a.isStarred && b.isStarred) return 1
    
    // 按选择的字段排序
    let comparison = 0
    switch (sortBy.value) {
      case 'createdAt':
        comparison = new Date(b.createdAt) - new Date(a.createdAt)
        break
      case 'title':
        comparison = a.title.localeCompare(b.title)
        break
      case 'visitCount':
        comparison = (b.visitCount || 0) - (a.visitCount || 0)
        break
      default:
        comparison = new Date(b.createdAt) - new Date(a.createdAt)
    }
    
    // 应用排序顺序
    return sortOrder.value === 'asc' ? comparison : -comparison
  })
  
  return result
})

// 搜索和筛选功能
const searchBookmarks = () => {
  // 清除之前的定时器
  if (searchTimeout) {
    clearTimeout(searchTimeout)
  }
  
  // 显示搜索状态
  isSearching.value = true
  
  // 设置新的定时器，300ms后执行搜索
  searchTimeout = setTimeout(() => {
    // 搜索逻辑已在computed中实现
    isSearching.value = false
  }, 300)
}

const filterByCategory = () => {
  // 分类筛选逻辑已在computed中实现
}

const selectCategory = (categoryId) => {
  selectedCategory.value = categoryId
}

const toggleTagFilter = (tagId) => {
  const index = selectedTagsFilter.value.indexOf(tagId)
  if (index > -1) {
    selectedTagsFilter.value.splice(index, 1)
  } else {
    selectedTagsFilter.value.push(tagId)
  }
}

// 排序功能
const sortBookmarks = () => {
  // 排序逻辑已在computed中实现
}

const toggleSortOrder = () => {
  sortOrder.value = sortOrder.value === 'desc' ? 'asc' : 'desc'
}

// 分类相关功能
const viewCategory = (categoryId) => {
  viewingCategory.value = categoryId
}

const backToCategories = () => {
  viewingCategory.value = null
}

const getCategoryName = (categoryId) => {
  if (categoryId === 'uncategorized' || !categoryId) return '未分类'
  const category = categories.value.find(c => c.id == categoryId)
  return category ? category.name : '未知分类'
}

const getCategoryCount = (categoryId) => {
  if (categoryId === 'uncategorized') {
    return bookmarks.value.filter(bookmark => !bookmark.categoryId).length
  }
  return bookmarks.value.filter(bookmark => bookmark.categoryId == categoryId).length
}

const getUncategorizedCount = () => {
  return bookmarks.value.filter(bookmark => !bookmark.categoryId).length
}

// 辅助函数
const highlightText = (text) => {
  if (!searchKeyword.value) return text
  
  const keyword = searchKeyword.value.toLowerCase()
  const regex = new RegExp(`(${keyword})`, 'gi')
  return text.replace(regex, '<span class="highlight">$1</span>')
}

const formatDate = (dateString, format = 'full') => {
  if (!dateString) return ''
  const date = new Date(dateString)
  if (format === 'date') {
    return date.toLocaleDateString()
  }
  return date.toLocaleString()
}

const getFavicon = (url) => {
  try {
    const urlObj = new URL(url)
    const domain = urlObj.hostname
    return `https://www.google.com/s2/favicons?domain=${domain}&sz=32`
  } catch (error) {
    // 出错时返回内联SVG作为备用
    try {
      const urlObj = new URL(url)
      const domain = urlObj.hostname
      const firstChar = domain.charAt(0).toUpperCase()
      const svg = `<svg xmlns="http://www.w3.org/2000/svg" width="32" height="32" viewBox="0 0 32 32">
        <rect width="32" height="32" fill="#e2e8f0"/>
        <text x="16" y="20" font-family="Arial" font-size="12" fill="#64748b" text-anchor="middle">${firstChar}</text>
      </svg>`
      return `data:image/svg+xml;charset=utf-8,${encodeURIComponent(svg)}`
    } catch (e) {
      const defaultSvg = `<svg xmlns="http://www.w3.org/2000/svg" width="32" height="32" viewBox="0 0 32 32">
        <rect width="32" height="32" fill="#e2e8f0"/>
        <text x="16" y="20" font-family="Arial" font-size="12" fill="#64748b" text-anchor="middle">?</text>
      </svg>`
      return `data:image/svg+xml;charset=utf-8,${encodeURIComponent(defaultSvg)}`
    }
  }
}

const getCoverImage = (url) => {
  try {
    return `https://api.microlink.io?url=${encodeURIComponent(url)}&screenshot=true&meta=false&embed=screenshot.url`
  } catch (error) {
    const defaultSvg = `<svg xmlns="http://www.w3.org/2000/svg" width="400" height="200" viewBox="0 0 400 200">
      <rect width="400" height="200" fill="#f1f5f9"/>
      <text x="200" y="100" font-family="Arial" font-size="14" fill="#64748b" text-anchor="middle" dominant-baseline="middle">Website</text>
    </svg>`
    return `data:image/svg+xml;charset=utf-8,${encodeURIComponent(defaultSvg)}`
  }
}

// 悬停预览功能
const showPreview = (bookmark, event) => {
  previewBookmark.value = bookmark
  const rect = event.target.getBoundingClientRect()
  
  // 预览框的默认宽度和高度
  const previewWidth = 300
  const previewHeight = 200
  
  // 边界检测
  const viewportWidth = window.innerWidth
  const viewportHeight = window.innerHeight
  
  // 计算水平位置
  let left
  if (rect.right + previewWidth + 10 <= viewportWidth) {
    left = rect.right + 10
  } else if (rect.left - previewWidth - 10 >= 0) {
    left = rect.left - previewWidth - 10
  } else {
    left = viewportWidth - previewWidth - 10
  }
  
  // 计算垂直位置
  let top
  if (rect.bottom + previewHeight + 10 <= viewportHeight) {
    top = rect.bottom + 10
  } else if (rect.top - previewHeight - 10 >= 0) {
    top = rect.top - previewHeight - 10
  } else {
    top = viewportHeight - previewHeight - 10
  }
  
  previewStyle.value = {
    position: 'fixed',
    left: `${left}px`,
    top: `${top}px`,
    zIndex: 1000
  }
}

const hidePreview = () => {
  previewBookmark.value = null
  previewStyle.value = {}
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

// 其他功能
const logout = () => {
  userStore.logout()
  router.push('/')
}

const toggleTheme = () => {
  themeStore.toggleTheme()
}
</script>