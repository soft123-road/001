import { defineStore } from 'pinia'
import { ref } from 'vue'
import { newsApi } from '@/api/news'

export const useNewsStore = defineStore('news', () => {
  const newsList = ref([])
  const categories = ref([])
  const loading = ref(false)
  const currentNews = ref(null)

  // 获取新闻列表（分页）
  async function fetchNews(params = {}) {
    loading.value = true
    try {
      const response = await newsApi.getNews(params)
      if (response && response.success) {
        newsList.value = response.data.records || response.data
        return response.data
      } else {
        console.warn('新闻数据格式异常:', response)
        return []
      }
    } catch (error) {
      console.error('获取新闻列表失败:', error)
      throw error
    } finally {
      loading.value = false
    }
  }

  // 根据ID获取新闻详情
  async function fetchNewsById(id) {
    try {
      const response = await newsApi.getNewsById(id)
      if (response && response.success) {
        currentNews.value = response.data
        return response.data
      }
    } catch (error) {
      console.error('获取新闻详情失败:', error)
      throw error
    }
  }

  // 获取最新新闻
  async function getLatestNews(limit = 3) {
    try {
      const response = await newsApi.getLatestNews(limit)
      if (response && response.success) {
        return response.data
      } else {
        console.warn('最新新闻数据格式异常:', response)
        return []
      }
    } catch (error) {
      console.error('获取最新新闻失败:', error)
      return []
    }
  }

  // 根据分类获取新闻
  async function fetchNewsByCategory(category) {
    loading.value = true
    try {
      const response = await newsApi.getNewsByCategory(category)
      if (response && response.success) {
        newsList.value = response.data
        return response.data
      }
    } catch (error) {
      console.error('获取分类新闻失败:', error)
      throw error
    } finally {
      loading.value = false
    }
  }

  // 获取所有新闻分类
  async function fetchNewsCategories() {
    try {
      const response = await newsApi.getNewsCategories()
      if (response && response.success) {
        categories.value = response.data
        return response.data
      } else {
        console.warn('新闻分类数据格式异常:', response)
        return []
      }
    } catch (error) {
      console.error('获取新闻分类失败:', error)
      return []
    }
  }

  // 搜索新闻
  async function searchNews(keyword) {
    loading.value = true
    try {
      const response = await newsApi.searchNews(keyword)
      if (response && response.success) {
        newsList.value = response.data
        return response.data
      }
    } catch (error) {
      console.error('搜索新闻失败:', error)
      throw error
    } finally {
      loading.value = false
    }
  }

  // 清空当前新闻详情
  function clearCurrentNews() {
    currentNews.value = null
  }

  return {
    // 状态
    newsList,
    categories,
    loading,
    currentNews,
    
    // 方法
    fetchNews,
    fetchNewsById,
    getLatestNews,
    fetchNewsByCategory,
    fetchNewsCategories,
    searchNews,
    clearCurrentNews
  }
})