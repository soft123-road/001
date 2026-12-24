import { apiClient } from './collection'

export const newsApi = {
  // 获取新闻列表（分页）
  getNews: (params) => apiClient.get('/news', { params }),
  
  // 根据ID获取新闻详情
  getNewsById: (id) => apiClient.get(`/news/${id}`),
  
  // 获取最新新闻
  getLatestNews: (limit = 3) => apiClient.get('/news/latest', { params: { limit } }),
  
  // 根据分类获取新闻
  getNewsByCategory: (category) => apiClient.get('/news/category', { params: { category } }),
  
  // 获取所有新闻分类
  getNewsCategories: () => apiClient.get('/news/categories'),
  
  // 搜索新闻
  searchNews: (keyword) => apiClient.get('/news/search', { params: { keyword } }),
  
  // 新增新闻
  addNews: (data) => apiClient.post('/news', data),
  
  // 更新新闻
  updateNews: (id, data) => apiClient.put(`/news/${id}`, data),
  
  // 删除新闻
  deleteNews: (id) => apiClient.delete(`/news/${id}`)
} 