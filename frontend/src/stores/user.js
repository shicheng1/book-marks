import { defineStore } from 'pinia'
import apiClient from '../utils/request'

export const useUserStore = defineStore('user', {
  state: () => ({
    user: null,
    token: localStorage.getItem('token') || null
  }),
  getters: {
    isLoggedIn: (state) => !!state.token
  },
  actions: {
    setUser(user) {
      this.user = user
    },
    setToken(token) {
      this.token = token
      localStorage.setItem('token', token)
    },
    logout() {
      this.user = null
      this.token = null
      localStorage.removeItem('token')
    },
    async initFromToken() {
      if (this.token) {
        try {
          const response = await apiClient.get('/users/current')
          if (response.data) {
            this.setUser(response.data)
          }
        } catch (error) {
          console.error('获取用户信息失败:', error)
          // 如果获取用户信息失败，清除token
          this.logout()
        }
      }
    }
  }
})
