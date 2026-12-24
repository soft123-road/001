import axios from 'axios'

const API_BASE_URL = 'http://localhost:8080/api'

// 创建 axios 实例
const apiClient = axios.create({
  baseURL: API_BASE_URL,
  timeout: 10000,
})

// 请求拦截器
apiClient.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('admin_token')
    if (token) {
      config.headers['Authorization'] = `Bearer ${token}`
    }
    return config
  },
  (error) => {
    return Promise.reject(error)
  }
)

// 响应拦截器
apiClient.interceptors.response.use(
  (response) => {
    return response.data
  },
  (error) => {
    console.error('API 请求错误:', error)
    return Promise.reject(error)
  }
)

export const dashboardApi = {
  // 获取数据看板统计信息
  getDashboardStats() {
    return apiClient.get('/dashboard/stats')
  },

  // 获取最新预约列表
  getRecentReservations(limit = 5) {
    return apiClient.get('/dashboard/recent-reservations', {
      params: { limit }
    })
  },

  // 获取系统状态信息
  getSystemStatus() {
    return apiClient.get('/dashboard/system-status')
  }
}

export default dashboardApi 