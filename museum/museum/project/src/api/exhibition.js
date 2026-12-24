import { apiClient } from './collection'

export const exhibitionApi = {
  // 获取展览列表（分页）
  getExhibitions: (params) => apiClient.get('/exhibitions', { params }),
  
  // 根据ID获取展览详情
  getExhibitionById: (id) => apiClient.get(`/exhibitions/${id}`),
  
  // 获取活跃的展览
  getActiveExhibitions: () => apiClient.get('/exhibitions/active'),
  
  // 获取常设展览
  getPermanentExhibitions: () => apiClient.get('/exhibitions/permanent'),
  
  // 获取临时展览
  getTemporaryExhibitions: () => apiClient.get('/exhibitions/temporary'),
  
  // 搜索展览
  searchExhibitions: (keyword) => apiClient.get('/exhibitions/search', { params: { keyword } }),
  
  // 获取精选展览（首页展示）
  getFeaturedExhibitions: (limit = 6) => apiClient.get('/exhibitions/featured', { params: { limit } }),
  
  // 新增展览
  addExhibition: (data) => apiClient.post('/exhibitions', data),
  
  // 更新展览
  updateExhibition: (id, data) => apiClient.put(`/exhibitions/${id}`, data),
  
  // 删除展览
  deleteExhibition: (id) => apiClient.delete(`/exhibitions/${id}`)
} 