import { defineStore } from 'pinia'
import { ref } from 'vue'
import { authApi } from '@/api/auth'

export const useAdminStore = defineStore('admin', () => {
  const adminUser = ref(null)
  const isAdminLoggedIn = ref(false)
  const adminToken = ref(null)

  // 管理员登录
  async function adminLogin(username, password) {
    try {
      // 调用后端登录接口
      const response = await authApi.login({ username, password })
      
      if (response.success) {
        // 验证是否为管理员账号
        if (response.data.user.username === 'admin') {
          const adminData = {
            ...response.data.user,
            role: 'admin',
            permissions: [
              'dashboard',
              'collections.view',
              'collections.create',
              'collections.edit', 
              'collections.delete',
              'exhibitions.view',
              'exhibitions.create',
              'exhibitions.edit',
              'exhibitions.delete',
              'news.view',
              'news.create',
              'news.edit',
              'news.delete',
              'reservations.view',
              'reservations.manage',
              'users.view',
              'users.manage',
              'settings.manage'
            ]
          }

          adminUser.value = adminData
          adminToken.value = response.data.token
          isAdminLoggedIn.value = true

          // 保存到本地存储
          localStorage.setItem('adminToken', adminToken.value)
          localStorage.setItem('adminUser', JSON.stringify(adminData))

          return { success: true, message: '登录成功' }
        } else {
          return { success: false, message: '非管理员账号，无权限访问' }
        }
      } else {
        return { success: false, message: response.message || '登录失败' }
      }
    } catch (error) {
      console.error('管理员登录失败:', error)
      return { success: false, message: error.response?.data?.message || '登录失败，请重试' }
    }
  }

  // 管理员登出
  async function adminLogout() {
    try {
      // 调用后端登出接口
      await authApi.logout()
    } catch (error) {
      console.error('登出请求失败:', error)
    } finally {
      adminUser.value = null
      adminToken.value = null
      isAdminLoggedIn.value = false

      // 清除本地存储
      localStorage.removeItem('adminToken')
      localStorage.removeItem('adminUser')
    }
  }

  // 检查管理员认证状态
  function checkAdminAuth() {
    const storedToken = localStorage.getItem('adminToken')
    const storedUser = localStorage.getItem('adminUser')

    if (storedToken && storedUser) {
      try {
        adminToken.value = storedToken
        adminUser.value = JSON.parse(storedUser)
        isAdminLoggedIn.value = true
      } catch (error) {
        console.error('解析管理员用户数据失败:', error)
        adminLogout()
      }
    }
  }

  // 检查权限
  function hasPermission(permission) {
    if (!adminUser.value || !adminUser.value.permissions) {
      return false
    }
    return adminUser.value.permissions.includes(permission)
  }

  // 获取管理员信息
  function getAdminInfo() {
    return {
      username: adminUser.value?.username || '',
      name: adminUser.value?.name || '',
      role: adminUser.value?.role || '',
      permissions: adminUser.value?.permissions || []
    }
  }

  // 初始化时检查认证状态
  checkAdminAuth()

  // 更新管理员个人信息
  async function updateAdminProfile(userData) {
    if (!isAdminLoggedIn.value || !adminUser.value) {
      return { success: false, message: '请先登录' }
    }

    try {
      const response = await authApi.updateProfile(userData)
      
      if (response.success) {
        // 更新本地管理员信息
        adminUser.value = {
          ...adminUser.value,
          ...response.data
        }

        // 保存到本地存储
        localStorage.setItem('adminUser', JSON.stringify(adminUser.value))

        return { success: true, message: '信息更新成功' }
      } else {
        return { success: false, message: response.message || '更新失败' }
      }
    } catch (error) {
      console.error('更新管理员信息失败:', error)
      return { success: false, message: error.response?.data?.message || '更新失败，请重试' }
    }
  }

  // 修改管理员密码
  async function changeAdminPassword(passwordData) {
    if (!isAdminLoggedIn.value || !adminUser.value) {
      return { success: false, message: '请先登录' }
    }

    try {
      const response = await authApi.changePassword(passwordData)
      
      if (response.success) {
        return { success: true, message: '密码修改成功' }
      } else {
        return { success: false, message: response.message || '密码修改失败' }
      }
    } catch (error) {
      console.error('修改密码失败:', error)
      return { success: false, message: error.response?.data?.message || '密码修改失败，请重试' }
    }
  }

  return {
    adminUser,
    isAdminLoggedIn,
    adminToken,
    adminLogin,
    adminLogout,
    checkAdminAuth,
    hasPermission,
    getAdminInfo,
    updateAdminProfile,
    changeAdminPassword
  }
}) 