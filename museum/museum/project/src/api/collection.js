import axios from 'axios'

const API_BASE_URL = 'http://localhost:8080/api'

// 创建axios实例
const apiClient = axios.create({
  baseURL: API_BASE_URL,
  timeout: 10000,
  headers: {
    'Content-Type': 'application/json'
  }
})

// 请求拦截器 - 添加token
apiClient.interceptors.request.use(
  config => {
    const token = localStorage.getItem('token')
    if (token) {
      config.headers.Authorization = `Bearer ${token}`
    }
    return config
  },
  error => Promise.reject(error)
)

// 响应拦截器 - 处理错误
apiClient.interceptors.response.use(
  response => response.data,
  error => {
    if (error.response?.status === 401) {
      localStorage.removeItem('token')
      localStorage.removeItem('user')
      window.location.href = '/login'
    }
    return Promise.reject(error)
  }
)

// 导出apiClient供其他模块使用
export { apiClient }

export const collectionApi = {
  // 获取文物列表（分页）
  getCollections: (params) => {
    console.log('📡 CollectionAPI: 准备发送 GET /collections 请求, params:', params)
    const request = apiClient.get('/collections', { params })
    request
      .then(response => {
        console.log('📡 CollectionAPI: GET /collections 请求成功，响应:', response)
      })
      .catch(error => {
        console.error('📡 CollectionAPI: GET /collections 请求失败:', error)
      })
    return request
  },
  
  // 根据ID获取文物详情
  getCollectionById: (id) => apiClient.get(`/collections/${id}`),
  
  // 获取所有文物分类
  getCategories: () => {
    console.log('📡 CollectionAPI: 准备发送 GET /collections/categories 请求')
    const request = apiClient.get('/collections/categories')
    request
      .then(response => {
        console.log('📡 CollectionAPI: GET /collections/categories 请求成功，响应:', response)
      })
      .catch(error => {
        console.error('📡 CollectionAPI: GET /collections/categories 请求失败:', error)
      })
    return request
  },

  // 获取所有文物朝代
  getDynasties: () => {
    console.log('📡 CollectionAPI: 准备发送 GET /collections/dynasties 请求')
    const request = apiClient.get('/collections/dynasties')
    request
      .then(response => {
        console.log('📡 CollectionAPI: GET /collections/dynasties 请求成功，响应:', response)
      })
      .catch(error => {
        console.error('📡 CollectionAPI: GET /collections/dynasties 请求失败:', error)
      })
    return request
  },
  
  // 根据分类获取文物列表
  getCollectionsByCategory: (category) => apiClient.get(`/collections/category/${category}`),
  
  // 搜索文物
  searchCollections: (keyword) => apiClient.get('/collections/search', { params: { keyword } }),
  
  // 获取精选文物（首页展示）
  getFeaturedCollections: (limit = 8) => {
    console.log('📡 CollectionAPI: 准备发送 GET /collections/featured 请求, limit:', limit)
    const request = apiClient.get('/collections/featured', { params: { limit } })
    request
      .then(response => {
        console.log('📡 CollectionAPI: GET /collections/featured 请求成功，响应:', response)
      })
      .catch(error => {
        console.error('📡 CollectionAPI: GET /collections/featured 请求失败:', error)
      })
    return request
  },

  // 新增文物
  addCollection: (data) => {
    console.log('📡 CollectionAPI: 准备发送 POST /collections 请求, data:', data)
    return apiClient.post('/collections', data)
  },

  // 更新文物
  updateCollection: (id, data) => {
    console.log('📡 CollectionAPI: 准备发送 PUT /collections/' + id + ' 请求, data:', data)
    return apiClient.put(`/collections/${id}`, data)
  },

  // 删除文物
  deleteCollection: (id) => {
    console.log('📡 CollectionAPI: 准备发送 DELETE /collections/' + id + ' 请求')
    return apiClient.delete(`/collections/${id}`)
  }
} 