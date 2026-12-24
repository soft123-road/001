<template>
  <div class="admin-layout">
    <el-container>
      <!-- 侧边栏 -->
      <el-aside :width="sidebarCollapsed ? '64px' : '250px'" class="admin-sidebar">
        <div class="admin-logo">
          <div class="logo-icon" :class="{ collapsed: sidebarCollapsed }">🏛️</div>
          <span v-if="!sidebarCollapsed" class="logo-text">博物馆管理系统</span>
        </div>
        
        <el-menu
          :default-active="activeMenu"
          class="admin-menu"
          :collapse="sidebarCollapsed"
          :unique-opened="true"
          router
        >
          <el-menu-item index="/admin/dashboard">
            <el-icon><DataAnalysis /></el-icon>
            <span>数据看板</span>
          </el-menu-item>
          
          <el-sub-menu index="collections">
            <template #title>
              <el-icon><Goods /></el-icon>
              <span>文物管理</span>
            </template>
            <el-menu-item index="/admin/collections">文物列表</el-menu-item>
            <el-menu-item index="add-collection" @click="goToAddCollection">添加文物</el-menu-item>
          </el-sub-menu>
          
          <el-sub-menu index="exhibitions">
            <template #title>
              <el-icon><Calendar /></el-icon>
              <span>展览管理</span>
            </template>
            <el-menu-item index="/admin/exhibitions">展览列表</el-menu-item>
            <el-menu-item index="add-exhibition" @click="goToAddExhibition">添加展览</el-menu-item>
          </el-sub-menu>
          
          <el-sub-menu index="news">
            <template #title>
              <el-icon><Document /></el-icon>
              <span>新闻管理</span>
            </template>
            <el-menu-item index="/admin/news">新闻列表</el-menu-item>
            <el-menu-item index="add-news" @click="goToAddNews">发布新闻</el-menu-item>
          </el-sub-menu>
          
          <el-menu-item index="/admin/reservations">
            <el-icon><Tickets /></el-icon>
            <span>预约管理</span>
          </el-menu-item>
          
          <el-menu-item index="/admin/users">
            <el-icon><User /></el-icon>
            <span>用户管理</span>
          </el-menu-item>
          
          <el-menu-item index="/admin/settings">
            <el-icon><Setting /></el-icon>
            <span>系统介绍</span>
          </el-menu-item>
        </el-menu>
      </el-aside>
      
      <!-- 主要内容区域 -->
      <el-container>
        <!-- 顶部导航栏 -->
        <el-header class="admin-header">
          <div class="header-left">
            <el-button 
              :icon="sidebarCollapsed ? 'Expand' : 'Fold'" 
              @click="toggleSidebar"
              text
            />
            <span class="breadcrumb">{{ currentPageTitle }}</span>
          </div>
          
          <div class="header-right">
            <el-dropdown trigger="click">
              <div class="admin-profile">
                <el-avatar :size="32" :src="adminUser?.avatar" icon="UserFilled" />
                <span class="admin-name">{{ adminUser?.name || '系统管理员' }}</span>
                <el-icon><ArrowDown /></el-icon>
              </div>
              <template #dropdown>
                <el-dropdown-menu>
                  <el-dropdown-item @click="goToProfile">
                    <el-icon><User /></el-icon>
                    个人中心
                  </el-dropdown-item>
                  <el-dropdown-item divided @click="handleLogout">
                    <el-icon><SwitchButton /></el-icon>
                    退出登录
                  </el-dropdown-item>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </div>
        </el-header>
        
        <!-- 主要内容 -->
        <el-main class="admin-main">
          <router-view />
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessageBox, ElMessage } from 'element-plus'
import { useAdminStore } from '@/stores/admin'
import {
  DataAnalysis,
  Goods,
  Calendar,
  Document,
  Tickets,
  User,
  Setting,
  Expand,
  Fold,
  UserFilled,
  ArrowDown,
  SwitchButton
} from '@element-plus/icons-vue'

const route = useRoute()
const router = useRouter()
const adminStore = useAdminStore()
const sidebarCollapsed = ref(false)

const adminUser = computed(() => adminStore.adminUser)

const activeMenu = computed(() => route.path)

const currentPageTitle = computed(() => {
  const titleMap = {
    '/admin/dashboard': '数据看板',
    '/admin/profile': '个人中心',
    '/admin/collections': '文物管理',
    '/admin/exhibitions': '展览管理',
    '/admin/news': '新闻管理',
    '/admin/reservations': '预约管理',
    '/admin/users': '用户管理',
            '/admin/settings': '系统介绍'
  }
  return titleMap[route.path] || '管理后台'
})

const toggleSidebar = () => {
  sidebarCollapsed.value = !sidebarCollapsed.value
}

const goToProfile = () => {
  router.push('/admin/profile')
}

const goToAddCollection = () => {
  router.push('/admin/collections?action=add')
}

const goToAddExhibition = () => {
  router.push('/admin/exhibitions?action=add')
}

const goToAddNews = () => {
  router.push('/admin/news?action=add')
}

const handleLogout = async () => {
  try {
    await ElMessageBox.confirm('确定要退出登录吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    // 调用管理员登出方法
    await adminStore.adminLogout()
    
    ElMessage.success('已退出登录')
    router.push('/admin/login')
  } catch {
    // 用户取消
  }
}
</script>

<style scoped>
.admin-layout {
  height: 100vh;
}

.admin-sidebar {
  background: #2c3e50;
  transition: width 0.3s ease;
}

.admin-logo {
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 0 15px;
  background: #34495e;
  color: white;
  font-weight: 600;
}

.logo-icon {
  font-size: 24px;
  margin-right: 10px;
  transition: all 0.3s ease;
}

.logo-icon.collapsed {
  margin-right: 0;
  text-align: center;
}

.logo-text {
  font-size: 16px;
}

.admin-menu {
  border-right: none;
  background: #2c3e50;
}

:deep(.el-menu-item) {
  color: #bdc3c7;
  background: #2c3e50;
}

:deep(.el-menu-item:hover) {
  background: #34495e !important;
  color: white;
}

:deep(.el-menu-item.is-active) {
  background: #3498db !important;
  color: white;
}

:deep(.el-sub-menu__title) {
  color: #bdc3c7;
  background: #2c3e50;
}

:deep(.el-sub-menu__title:hover) {
  background: #34495e;
  color: white;
}

:deep(.el-sub-menu .el-menu-item) {
  background: #34495e;
  color: #bdc3c7;
}

:deep(.el-sub-menu .el-menu-item:hover) {
  background: #3498db !important;
  color: white;
}

.admin-header {
  background: white;
  border-bottom: 1px solid #e6e6e6;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 20px;
}

.header-left {
  display: flex;
  align-items: center;
}

.breadcrumb {
  margin-left: 15px;
  font-size: 16px;
  font-weight: 500;
  color: #2c3e50;
}

.header-right {
  display: flex;
  align-items: center;
}

.admin-profile {
  display: flex;
  align-items: center;
  cursor: pointer;
  padding: 5px 10px;
  border-radius: 6px;
  transition: background 0.3s ease;
}

.admin-profile:hover {
  background: #f5f5f5;
}

.admin-name {
  margin: 0 8px;
  color: #2c3e50;
  font-weight: 500;
}

.admin-main {
  background: #f5f7fa;
  padding: 20px;
  width: 100%;
  min-height: calc(100vh - 60px);
  overflow-x: hidden;
}
</style> 