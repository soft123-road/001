import axios from 'axios'

const API_BASE_URL = 'http://localhost:8080/api'

// 创建axios实例
const api = axios.create({
  baseURL: API_BASE_URL,
  timeout: 10000
})

// 请求拦截器
api.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('token')
    if (token) {
      config.headers.Authorization = `Bearer ${token}`
    }
    return config
  },
  (error) => {
    return Promise.reject(error)
  }
)

// 响应拦截器
api.interceptors.response.use(
  (response) => {
    return response.data
  },
  (error) => {
    console.error('API请求错误:', error)
    return Promise.reject(error)
  }
)

export const userManagementApi = {
  /**
   * 获取用户列表
   */
  getUserList(params = {}) {
    return api.get('/admin/users', { params })
  },

  /**
   * 获取用户统计信息
   */
  getUserStats() {
    return api.get('/admin/users/stats')
  },

  /**
   * 获取用户详情
   */
  getUserDetail(userId) {
    return api.get(`/admin/users/${userId}`)
  },

  /**
   * 切换用户状态
   */
  toggleUserStatus(userId) {
    return api.put(`/admin/users/${userId}/toggle-status`)
  },

  /**
   * 重置用户密码
   */
  resetUserPassword(userId) {
    return api.put(`/admin/users/${userId}/reset-password`)
  },

  /**
   * 删除用户
   */
  deleteUser(userId) {
    return api.delete(`/admin/users/${userId}`)
  }
} 