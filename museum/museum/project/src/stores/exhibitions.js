import { defineStore } from 'pinia'
import { ref } from 'vue'
import { exhibitionApi } from '@/api/exhibition'

export const useExhibitionsStore = defineStore('exhibitions', () => {
  const exhibitions = ref([])
  const loading = ref(false)
  const currentExhibition = ref(null)

  // 获取展览列表（分页）
  async function fetchExhibitions(params = {}) {
    loading.value = true
    try {
      const response = await exhibitionApi.getExhibitions(params)
      if (response && response.success) {
        exhibitions.value = response.data.records || response.data
        return response.data
      }
    } catch (error) {
      console.error('获取展览列表失败:', error)
      throw error
    } finally {
      loading.value = false
    }
  }

  // 根据ID获取展览详情
  async function fetchExhibitionById(id) {
    try {
      const response = await exhibitionApi.getExhibitionById(id)
      if (response && response.success) {
        currentExhibition.value = response.data
        return response.data
      }
    } catch (error) {
      console.error('获取展览详情失败:', error)
      throw error
    }
  }

  // 获取活跃的展览
  async function fetchActiveExhibitions() {
    try {
      const response = await exhibitionApi.getActiveExhibitions()
      if (response && response.success) {
        return response.data
      }
    } catch (error) {
      console.error('获取活跃展览失败:', error)
      throw error
    }
  }

  // 获取常设展览
  async function fetchPermanentExhibitions() {
    try {
      const response = await exhibitionApi.getPermanentExhibitions()
      if (response && response.success && response.data) {
        return response.data
      } else {
        console.warn('常设展览数据格式异常:', response)
        return []
      }
    } catch (error) {
      console.error('获取常设展览失败:', error)
      return []
    }
  }

  // 获取临时展览
  async function fetchTemporaryExhibitions() {
    try {
      const response = await exhibitionApi.getTemporaryExhibitions()
      if (response && response.success && response.data) {
        return response.data
      } else {
        console.warn('临时展览数据格式异常:', response)
        return []
      }
    } catch (error) {
      console.error('获取临时展览失败:', error)
      return []
    }
  }

  // 搜索展览
  async function searchExhibitions(keyword) {
    loading.value = true
    try {
      const response = await exhibitionApi.searchExhibitions(keyword)
      if (response && response.success) {
        exhibitions.value = response.data
        return response.data
      }
    } catch (error) {
      console.error('搜索展览失败:', error)
      throw error
    } finally {
      loading.value = false
    }
  }

  // 获取精选展览（首页展示）
  async function fetchFeaturedExhibitions(limit = 6) {
    try {
      const response = await exhibitionApi.getFeaturedExhibitions(limit)
      if (response && response.success) {
        return response.data
      }
    } catch (error) {
      console.error('获取精选展览失败:', error)
      throw error
    }
  }

  // 清空当前展览详情
  function clearCurrentExhibition() {
    currentExhibition.value = null
  }

  return {
    // 状态
    exhibitions,
    loading,
    currentExhibition,
    
    // 方法
    fetchExhibitions,
    fetchExhibitionById,
    fetchActiveExhibitions,
    fetchPermanentExhibitions,
    fetchTemporaryExhibitions,
    searchExhibitions,
    fetchFeaturedExhibitions,
    clearCurrentExhibition
  }
})