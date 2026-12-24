import { defineStore } from 'pinia'
import { ref } from 'vue'
import { authApi } from '@/api/auth'
import { favoriteApi } from '@/api/favorite'
import { reservationApi } from '@/api/reservation'

export const useUserStore = defineStore('user', () => {
  const user = ref(null)
  const isLoggedIn = ref(false)
  const token = ref(null)
  const favoriteCollections = ref([])
  const favoriteExhibitions = ref([])
  const exhibitionReservations = ref([])

  async function login(username, password, rememberMe = false) {
    try {
      const response = await authApi.login({ username, password, rememberMe })
      
      if (response.success) {
        user.value = response.data.user
        token.value = response.data.token
        isLoggedIn.value = true
        
        // 保存到本地存储，如果选择记住我，设置较长的有效期
        if (rememberMe) {
          // 记住我：保存30天
          const expireTime = new Date().getTime() + 30 * 24 * 60 * 60 * 1000
          localStorage.setItem('tokenExpire', expireTime.toString())
          localStorage.setItem('rememberMe', 'true')
        } else {
          // 不记住：设置较短的有效期（1天）
          const expireTime = new Date().getTime() + 24 * 60 * 60 * 1000
          localStorage.setItem('tokenExpire', expireTime.toString())
          localStorage.removeItem('rememberMe')
        }
        
        localStorage.setItem('token', response.data.token)
        localStorage.setItem('user', JSON.stringify(response.data.user))
        
        // 加载用户的收藏和预约数据
        loadUserData()
        
        return { success: true, data: response.data }
      } else {
        return { success: false, message: response.message || '登录失败' }
      }
    } catch (error) {
      console.error('登录失败:', error)
      return { success: false, message: error.response?.data?.message || '登录失败' }
    }
  }

  async function register(userData) {
    try {
      const response = await authApi.register(userData)
      
      if (response.success) {
        user.value = response.data.user
        token.value = response.data.token
        isLoggedIn.value = true
        
        localStorage.setItem('token', response.data.token)
        localStorage.setItem('user', JSON.stringify(response.data.user))
        
        return { success: true, data: response.data }
      } else {
        return { success: false, message: response.message || '注册失败' }
      }
    } catch (error) {
      console.error('注册失败:', error)
      return { success: false, message: error.response?.data?.message || '注册失败' }
    }
  }

    async function logout() {
    try {
      await authApi.logout()
    } catch (error) {
      console.error('登出请求失败:', error)
    } finally {
      user.value = null
      token.value = null
      isLoggedIn.value = false
      favoriteCollections.value = []
      favoriteExhibitions.value = []
      exhibitionReservations.value = []
      localStorage.removeItem('token')
      localStorage.removeItem('user')
      localStorage.removeItem('userFavorites')
      localStorage.removeItem('userReservations')
      localStorage.removeItem('tokenExpire')
      localStorage.removeItem('rememberMe')
      // 注意：不删除 rememberedUsername，保留用于下次登录自动填充
    }
  }

  // 检查认证状态
  function checkAuth() {
    const storedToken = localStorage.getItem('token')
    const storedUser = localStorage.getItem('user')
    const tokenExpire = localStorage.getItem('tokenExpire')
    const isRemembered = localStorage.getItem('rememberMe')
    
    if (storedToken && storedUser && tokenExpire) {
      const currentTime = new Date().getTime()
      const expireTime = parseInt(tokenExpire)
      
      // 检查token是否过期
      if (currentTime < expireTime) {
        token.value = storedToken
        user.value = JSON.parse(storedUser)
        isLoggedIn.value = true
        loadUserData()
      } else {
        // token已过期，清除登录状态
        logout()
      }
    }
  }

  // 加载用户的收藏和预约数据
  async function loadUserData() {
    if (!isLoggedIn.value) return
    
    try {
      // 从后端加载收藏和预约数据
      await Promise.all([
        loadFavoriteCollections(),
        loadFavoriteExhibitions(),
        loadReservations()
      ])
    } catch (error) {
      console.error('加载用户数据失败:', error)
      // 如果后端加载失败，尝试从本地存储加载
      try {
        const storedFavorites = JSON.parse(localStorage.getItem('userFavorites')) || { collections: [], exhibitions: [] }
        favoriteCollections.value = storedFavorites.collections || []
        favoriteExhibitions.value = storedFavorites.exhibitions || []
        
        exhibitionReservations.value = JSON.parse(localStorage.getItem('userReservations')) || []
      } catch (localError) {
        console.error('从本地存储加载数据失败:', localError)
      }
    }
  }
  
  // 加载收藏的文物
  async function loadFavoriteCollections() {
    try {
      const response = await favoriteApi.getCollectionFavorites()
      if (response.success) {
        favoriteCollections.value = response.data || []
      }
    } catch (error) {
      console.error('加载收藏文物失败:', error)
    }
  }
  
  // 加载收藏的展览
  async function loadFavoriteExhibitions() {
    try {
      const response = await favoriteApi.getExhibitionFavorites()
      if (response.success) {
        favoriteExhibitions.value = response.data || []
      }
    } catch (error) {
      console.error('加载收藏展览失败:', error)
    }
  }
  
  // 加载预约记录
  async function loadReservations() {
    try {
      const response = await reservationApi.getUserReservations()
      if (response.success) {
        exhibitionReservations.value = response.data || []
      }
    } catch (error) {
      console.error('加载预约记录失败:', error)
    }
  }
  
  // 保存用户数据到本地存储
  function saveUserData() {
    if (!isLoggedIn.value) return
    
    try {
      // 保存收藏数据
      localStorage.setItem('userFavorites', JSON.stringify({
        collections: favoriteCollections.value,
        exhibitions: favoriteExhibitions.value
      }))
      
      // 保存预约数据
      localStorage.setItem('userReservations', JSON.stringify(exhibitionReservations.value))
    } catch (error) {
      console.error('保存用户数据失败:', error)
    }
  }

  // 收藏藏品
  async function toggleCollectionFavorite(collection) {
    if (!isLoggedIn.value) {
      return { success: false, message: '请先登录' }
    }
    
    try {
      const response = await favoriteApi.toggleCollectionFavorite(collection.id)
      
      if (response.success) {
        // 重新加载收藏列表
        await loadFavoriteCollections()
        
        const index = favoriteCollections.value.findIndex(item => item.id === collection.id)
        const isFavorite = index !== -1
        
        return { 
          success: true, 
          message: isFavorite ? '收藏成功' : '已取消收藏', 
          isFavorite 
        }
      } else {
        return { success: false, message: response.message || '操作失败' }
      }
    } catch (error) {
      console.error('收藏操作失败:', error)
      return { success: false, message: error.response?.data?.message || '操作失败，请重试' }
    }
  }
  
  // 收藏展览
  async function toggleExhibitionFavorite(exhibition) {
    if (!isLoggedIn.value) {
      return { success: false, message: '请先登录' }
    }
    
    try {
      const response = await favoriteApi.toggleExhibitionFavorite(exhibition.id)
      
      if (response.success) {
        // 重新加载收藏列表
        await loadFavoriteExhibitions()
        
        const index = favoriteExhibitions.value.findIndex(item => item.id === exhibition.id)
        const isFavorite = index !== -1
        
        return { 
          success: true, 
          message: isFavorite ? '收藏成功' : '已取消收藏', 
          isFavorite 
        }
      } else {
        return { success: false, message: response.message || '操作失败' }
      }
    } catch (error) {
      console.error('收藏操作失败:', error)
      return { success: false, message: error.response?.data?.message || '操作失败，请重试' }
    }
  }
  
  // 预约展览
  async function reserveExhibition(exhibition, reservationDate, visitors = 1) {
    if (!isLoggedIn.value) {
      return { success: false, message: '请先登录' }
    }
    
    try {
      const response = await reservationApi.createReservation({
        exhibitionId: exhibition.id,
        reservationDate: reservationDate,
        visitors: visitors
      })
      
      if (response.success) {
        // 重新加载预约列表
        await loadReservations()
        
        return { 
          success: true, 
          message: '预约成功', 
          reservation: response.data 
        }
      } else {
        return { success: false, message: response.message || '预约失败' }
      }
    } catch (error) {
      console.error('预约失败:', error)
      return { success: false, message: error.response?.data?.message || '预约失败，请重试' }
    }
  }
  
  // 取消展览预约
  async function cancelExhibitionReservation(reservationId) {
    if (!isLoggedIn.value) {
      return { success: false, message: '请先登录' }
    }
    
    try {
      const response = await reservationApi.cancelReservation(reservationId)
      
      if (response.success) {
        // 重新加载预约列表
        await loadReservations()
        
        return { success: true, message: '预约已成功取消' }
      } else {
        return { success: false, message: response.message || '取消预约失败' }
      }
    } catch (error) {
      console.error('取消预约失败:', error)
      return { success: false, message: error.response?.data?.message || '取消预约失败，请重试' }
    }
  }
  
  // 检查藏品是否已收藏
  function isCollectionFavorite(collectionId) {
    return favoriteCollections.value.some(item => item.id === collectionId)
  }
  
  // 检查展览是否已收藏
  function isExhibitionFavorite(exhibitionId) {
    return favoriteExhibitions.value.some(item => item.id === exhibitionId)
  }

  // 更新用户头像
  async function updateAvatar(avatarUrl) {
    if (!isLoggedIn.value || !user.value) {
      return { success: false, message: '请先登录' }
    }

    try {
      const response = await authApi.updateProfile({ avatar: avatarUrl })
      
      if (response.success) {
        // 更新本地用户信息
        user.value = {
          ...user.value,
          ...response.data
        }

        // 保存到本地存储
        localStorage.setItem('user', JSON.stringify(user.value))

        return { success: true, message: '头像已更新' }
      } else {
        return { success: false, message: response.message || '头像更新失败' }
      }
    } catch (error) {
      console.error('更新头像失败:', error)
      return { success: false, message: error.response?.data?.message || '头像更新失败，请重试' }
    }
  }

  // 更新用户信息
  async function updateUserInfo(userData) {
    if (!isLoggedIn.value || !user.value) {
      return { success: false, message: '请先登录' }
    }

    try {
      const response = await authApi.updateProfile(userData)
      
      if (response.success) {
        // 更新本地用户信息
        user.value = {
          ...user.value,
          ...response.data
        }

        // 保存到本地存储
        localStorage.setItem('user', JSON.stringify(user.value))

        return { success: true }
      } else {
        return { success: false, message: response.message || '更新失败' }
      }
    } catch (error) {
      console.error('更新用户信息失败:', error)
      return { success: false, message: error.response?.data?.message || '更新失败，请重试' }
    }
  }

  // 初始化时检查认证状态
  checkAuth()

  // 修改密码
  async function changePassword(passwordData) {
    if (!isLoggedIn.value || !user.value) {
      return { success: false, message: '请先登录' }
    }

    try {
      const response = await authApi.changePassword(passwordData)
      
      if (response.success) {
        return { success: true, message: response.message || '密码修改成功' }
      } else {
        return { success: false, message: response.message || '密码修改失败' }
      }
    } catch (error) {
      console.error('修改密码失败:', error)
      return { success: false, message: error.response?.data?.message || '密码修改失败，请重试' }
    }
  }

  // 注销账号
  async function deleteAccount() {
    if (!isLoggedIn.value || !user.value) {
      return { success: false, message: '请先登录' }
    }

    try {
      const response = await authApi.deleteAccount()
      
      if (response.success) {
        // 清除本地数据
        user.value = null
        token.value = null
        isLoggedIn.value = false
        favoriteCollections.value = []
        favoriteExhibitions.value = []
        exhibitionReservations.value = []
        localStorage.removeItem('token')
        localStorage.removeItem('user')
        localStorage.removeItem('userFavorites')
        localStorage.removeItem('userReservations')
        localStorage.removeItem('tokenExpire')
        localStorage.removeItem('rememberMe')
        localStorage.removeItem('rememberedUsername') // 注销账号时清除记住的用户名
        
        return { success: true, message: response.message || '账号已注销' }
      } else {
        return { success: false, message: response.message || '注销失败' }
      }
    } catch (error) {
      console.error('注销账号失败:', error)
      return { success: false, message: error.response?.data?.message || '注销失败，请重试' }
    }
  }

  return {
    user,
    isLoggedIn,
    token,
    favoriteCollections,
    favoriteExhibitions,
    exhibitionReservations,
    login,
    register,
    logout,
    checkAuth,
    loadUserData,
    loadFavoriteCollections,
    loadFavoriteExhibitions,
    loadReservations,
    toggleCollectionFavorite,
    toggleExhibitionFavorite,
    reserveExhibition,
    cancelExhibitionReservation,
    isCollectionFavorite,
    isExhibitionFavorite,
    updateAvatar,
    updateUserInfo,
    changePassword,
    deleteAccount
  }
})