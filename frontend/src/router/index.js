import { createRouter, createWebHistory } from 'vue-router'
import Home from '../views/Home.vue'
import Login from '../views/Login.vue'
import Register from '../views/Register.vue'
import UserProfile from '../views/UserProfile.vue'
import BookmarkList from '../views/BookmarkList.vue'
import AddBookmark from '../views/AddBookmark.vue'
import EditBookmark from '../views/EditBookmark.vue'
import RecycleBin from '../views/RecycleBin.vue'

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
    component: UserProfile
  },
  {
    path: '/bookmarks',
    name: 'BookmarkList',
    component: BookmarkList
  },
  {
    path: '/bookmarks/add',
    name: 'AddBookmark',
    component: AddBookmark
  },
  {
    path: '/bookmarks/edit/:id',
    name: 'EditBookmark',
    component: EditBookmark
  },
  {
    path: '/recycle-bin',
    name: 'RecycleBin',
    component: RecycleBin
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
