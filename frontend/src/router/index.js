import { createRouter, createWebHistory } from 'vue-router'
import Home from '../views/Home.vue'
import Login from '../views/Login.vue'
import Register from '../views/Register.vue'
import UserProfile from '../views/UserProfile.vue'
import BookmarkList from '../views/BookmarkList.vue'
import AddBookmark from '../views/AddBookmark.vue'
import EditBookmark from '../views/EditBookmark.vue'
import RecycleBin from '../views/RecycleBin.vue'
import BookmarkView from '../views/BookmarkView.vue'
import { useUserStore } from '../stores/user'

const routes = [
  {
    path: '/',
    name: 'Home',
    component: Home
  },
  {
    path: '/login',
    name: 'Login',
    component: Login
  },
  {
    path: '/register',
    name: 'Register',
    component: Register
  },
  {
    path: '/user/profile',
    name: 'UserProfile',
    component: UserProfile,
    meta: { requiresAuth: true }
  },
  {
    path: '/bookmarks',
    name: 'BookmarkList',
    component: BookmarkList,
    meta: { requiresAuth: true }
  },
  {
    path: '/bookmarks/add',
    name: 'AddBookmark',
    component: AddBookmark,
    meta: { requiresAuth: true }
  },
  {
    path: '/bookmarks/edit/:id',
    name: 'EditBookmark',
    component: EditBookmark,
    meta: { requiresAuth: true }
  },
  {
    path: '/recycle-bin',
    name: 'RecycleBin',
    component: RecycleBin,
    meta: { requiresAuth: true }
  },
  {
    path: '/bookmark-view',
    name: 'BookmarkView',
    component: BookmarkView,
    meta: { requiresAuth: true }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  const userStore = useUserStore()
  
  if (to.meta.requiresAuth && !userStore.isLoggedIn) {
    next('/login')
  } else {
    next()
  }
})

export default router
