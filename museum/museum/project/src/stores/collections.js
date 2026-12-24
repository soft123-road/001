import { defineStore } from 'pinia'
import { ref } from 'vue'
import { collectionApi } from '@/api/collection'

export const useCollectionsStore = defineStore('collections', () => {
  const collections = ref([])
  const categories = ref([])
  const loading = ref(false)
  const currentCollection = ref(null)

  // 获取文物列表（分页）
  async function fetchCollections(params = {}) {
    console.log('🚀 CollectionsStore: fetchCollections() 开始执行, params:', params)
    loading.value = true
    try {
      console.log('🚀 CollectionsStore: 准备调用 collectionApi.getCollections()')
      const response = await collectionApi.getCollections(params)
      console.log('🚀 CollectionsStore: collectionApi.getCollections() 返回响应:', response)
      
      if (response && response.success) {
        console.log('🚀 CollectionsStore: 响应数据有效，处理数据:', response.data)
        collections.value = response.data.records || response.data
        console.log('🚀 CollectionsStore: 藏品列表已更新，数量:', collections.value.length)
        return response.data
      } else {
        console.warn('🚀 CollectionsStore: 藏品数据格式异常:', response)
        return []
      }
    } catch (error) {
      console.error('🚀 CollectionsStore: 获取文物列表失败:', error)
      throw error
    } finally {
      loading.value = false
    }
  }

  // 根据ID获取文物详情
  async function fetchCollectionById(id) {
    try {
      const response = await collectionApi.getCollectionById(id)
      if (response && response.success) {
        currentCollection.value = response.data
        return response.data
      }
    } catch (error) {
      console.error('获取文物详情失败:', error)
      throw error
    }
  }

  // 获取所有文物分类
  async function fetchCategories() {
    console.log('🚀 CollectionsStore: fetchCategories() 开始执行')
    try {
      console.log('🚀 CollectionsStore: 准备调用 collectionApi.getCategories()')
      const response = await collectionApi.getCategories()
      console.log('🚀 CollectionsStore: collectionApi.getCategories() 返回响应:', response)
      
      if (response && response.success && response.data) {
        console.log('🚀 CollectionsStore: 响应数据有效，data:', response.data)
        categories.value = response.data
        return response.data
      } else {
        console.warn('🚀 CollectionsStore: 分类数据格式异常:', response)
        return []
      }
    } catch (error) {
      console.error('🚀 CollectionsStore: 获取分类失败:', error)
      return []
    }
  }

  // 根据分类获取文物列表
  async function fetchCollectionsByCategory(category) {
    loading.value = true
    try {
      const response = await collectionApi.getCollectionsByCategory(category)
      if (response && response.success) {
        collections.value = response.data
        return response.data
      }
    } catch (error) {
      console.error('获取分类文物失败:', error)
      throw error
    } finally {
      loading.value = false
    }
  }

  // 搜索文物
  async function searchCollections(keyword) {
    loading.value = true
    try {
      const response = await collectionApi.searchCollections(keyword)
      if (response && response.success) {
        collections.value = response.data
        return response.data
      }
    } catch (error) {
      console.error('搜索文物失败:', error)
      throw error
    } finally {
      loading.value = false
    }
  }

  // 获取精选文物（首页展示）
  async function fetchFeaturedCollections(limit = 8) {
    console.log('🚀 CollectionsStore: fetchFeaturedCollections() 开始执行, limit:', limit)
    try {
      console.log('🚀 CollectionsStore: 准备调用 collectionApi.getFeaturedCollections()')
      const response = await collectionApi.getFeaturedCollections(limit)
      console.log('🚀 CollectionsStore: collectionApi.getFeaturedCollections() 返回响应:', response)
      
      if (response && response.success) {
        console.log('🚀 CollectionsStore: 精选文物响应数据有效，data:', response.data)
        return response.data
      } else {
        console.warn('🚀 CollectionsStore: 精选文物数据格式异常:', response)
        return []
      }
    } catch (error) {
      console.error('🚀 CollectionsStore: 获取精选文物失败:', error)
      return []
    }
  }

  // 清空当前文物详情
  function clearCurrentCollection() {
    currentCollection.value = null
  }

  return {
    // 状态
    collections,
    categories,
    loading,
    currentCollection,
    
    // 方法
    fetchCollections,
    fetchCollectionById,
    fetchCategories,
    fetchCollectionsByCategory,
    searchCollections,
    fetchFeaturedCollections,
    clearCurrentCollection
  }
})