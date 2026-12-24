<template>
  <div class="admin-dashboard">
    <div class="dashboard-header">
      <h1>数据看板</h1>
      <p>欢迎回到博物馆管理系统</p>
    </div>

    <!-- 统计卡片 -->
    <el-row :gutter="20" class="stats-row">
      <el-col :xs="24" :sm="12" :md="6" v-for="stat in stats" :key="stat.key">
        <div class="stat-card">
          <div class="stat-icon" :style="{ background: stat.color }">
            <el-icon :size="24"><component :is="stat.icon" /></el-icon>
          </div>
          <div class="stat-content">
            <div class="stat-number">{{ stat.value }}</div>
            <div class="stat-label">{{ stat.label }}</div>
          </div>
        </div>
      </el-col>
    </el-row>

    <!-- 图表和列表区域 -->
    <el-row :gutter="20" class="content-row">
      <!-- 最新预约 -->
      <el-col :xs="24" :md="12">
        <el-card class="dashboard-card">
          <template #header>
            <div class="card-header">
              <span>最新预约</span>
              <el-button type="primary" link size="small" @click="handleViewAllReservations">查看全部</el-button>
            </div>
          </template>
          
          <div class="recent-list">
            <div v-for="reservation in recentReservations" :key="reservation.id" class="list-item">
              <div class="item-avatar">
                <el-avatar :size="40" :src="reservation.avatar" :icon="UserFilled">
                  {{ !reservation.avatar ? reservation.userName?.charAt(0) : '' }}
                </el-avatar>
              </div>
              <div class="item-content">
                <div class="item-title">{{ reservation.userName }}</div>
                <div class="item-desc">预约了《{{ reservation.exhibitionTitle }}》</div>
                <div class="item-time">{{ formatDate(reservation.createdAt) }}</div>
              </div>
              <div class="item-status">
                <el-tag :type="reservation.status === 'confirmed' ? 'success' : 'warning'">
                  {{ reservation.status === 'confirmed' ? '已确认' : '待处理' }}
                </el-tag>
              </div>
            </div>
          </div>
        </el-card>
      </el-col>
      
      <!-- 快捷管理 -->
      <el-col :xs="24" :md="12">
        <el-card class="dashboard-card">
          <template #header>
            <div class="card-header">
              <span>快捷管理</span>
              <el-button type="primary" link size="small">
                <el-icon><Management /></el-icon>
                管理功能
              </el-button>
            </div>
          </template>
          
          <div class="quick-management">
            <div class="management-grid">
              <div 
                v-for="item in managementItems" 
                :key="item.key"
                class="management-item"
                @click="handleManagementClick(item.route)"
              >
                <div class="management-icon" :style="{ background: item.color }">
                  <el-icon :size="20"><component :is="item.icon" /></el-icon>
                </div>
                <div class="management-text">{{ item.label }}</div>
              </div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
    

  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { dashboardApi } from '@/api/dashboard'
import {
  Goods,
  Calendar,
  User,
  Document,
  CircleCheck,
  Plus,
  Edit,
  View,
  Setting,
  UserFilled,
  Collection,
  Picture,
  ChatDotRound,
  List,
  Management,
  InfoFilled
} from '@element-plus/icons-vue'

const router = useRouter()

// 统计数据
const stats = ref([
  {
    key: 'collections',
    label: '馆藏文物',
    value: '加载中...',
    icon: 'Goods',
    color: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)'
  },
  {
    key: 'exhibitions',
    label: '展览活动',
    value: '加载中...',
    icon: 'Calendar', 
    color: 'linear-gradient(135deg, #f093fb 0%, #f5576c 100%)'
  },
  {
    key: 'users',
    label: '注册用户',
    value: '加载中...',
    icon: 'User',
    color: 'linear-gradient(135deg, #4facfe 0%, #00f2fe 100%)'
  },
  {
    key: 'reservations',
    label: '今日预约',
    value: '加载中...',
    icon: 'Document',
    color: 'linear-gradient(135deg, #43e97b 0%, #38f9d7 100%)'
  }
])

// 快捷管理项目
const managementItems = ref([
  {
    key: 'collections',
    label: '文物列表',
    icon: 'Collection',
    color: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)',
    route: '/admin/collections'
  },
  {
    key: 'exhibitions',
    label: '展览列表',
    icon: 'Picture',
    color: 'linear-gradient(135deg, #f093fb 0%, #f5576c 100%)',
    route: '/admin/exhibitions'
  },
  {
    key: 'news',
    label: '新闻列表',
    icon: 'ChatDotRound',
    color: 'linear-gradient(135deg, #4facfe 0%, #00f2fe 100%)',
    route: '/admin/news'
  },
  {
    key: 'reservations',
    label: '预约管理',
    icon: 'List',
    color: 'linear-gradient(135deg, #43e97b 0%, #38f9d7 100%)',
    route: '/admin/reservations'
  },
  {
    key: 'users',
    label: '用户管理',
    icon: 'User',
    color: 'linear-gradient(135deg, #a8edea 0%, #fed6e3 100%)',
    route: '/admin/users'
  },
  {
    key: 'system',
    label: '系统介绍',
    icon: 'InfoFilled',
    color: 'linear-gradient(135deg, #ffecd2 0%, #fcb69f 100%)',
    route: '/admin/system-info'
  }
])

// 最新预约数据
const recentReservations = ref([])

// 格式化数字
const formatNumber = (num) => {
  if (!num && num !== 0) return '0'
  return num.toString().replace(/\B(?=(\d{3})+(?!\d))/g, ',')
}

// 获取统计数据
const loadDashboardStats = async () => {
  try {
    const response = await dashboardApi.getDashboardStats()
    if (response.success) {
      const data = response.data
      
      // 更新统计卡片数据
      stats.value[0].value = formatNumber(data.totalCollections)  // 馆藏文物
      stats.value[1].value = formatNumber(data.totalExhibitions)  // 展览活动
      stats.value[2].value = formatNumber(data.totalUsers)        // 注册用户
      stats.value[3].value = formatNumber(data.todayReservations) // 今日预约
    }
  } catch (error) {
    console.error('获取统计数据失败:', error)
    ElMessage.error('获取统计数据失败')
  }
}

// 获取最新预约列表
const loadRecentReservations = async () => {
  try {
    const response = await dashboardApi.getRecentReservations(5)
    if (response.success) {
      recentReservations.value = response.data
    }
  } catch (error) {
    console.error('获取最新预约列表失败:', error)
    ElMessage.error('获取最新预约列表失败')
  }
}

// 处理快捷管理点击
const handleManagementClick = (route) => {
  if (route) {
    router.push(route)
  }
}

// 处理查看全部预约
const handleViewAllReservations = () => {
  router.push('/admin/reservations')
}

const formatDate = (dateString) => {
  if (!dateString) return ''
  
  const date = new Date(dateString)
  const now = new Date()
  const diff = now - date
  const minutes = Math.floor(diff / 60000)
  const hours = Math.floor(diff / 3600000)
  
  if (minutes < 60) {
    return `${minutes}分钟前`
  } else if (hours < 24) {
    return `${hours}小时前`
  } else {
    return date.toLocaleDateString()
  }
}



onMounted(() => {
  // 加载所有数据
  loadDashboardStats()
  loadRecentReservations()
})
</script>

<style scoped>
.admin-dashboard {
  padding: 0;
}

.dashboard-header {
  margin-bottom: 30px;
}

.dashboard-header h1 {
  margin: 0 0 5px 0;
  color: #2c3e50;
  font-size: 28px;
  font-weight: 600;
}

.dashboard-header p {
  margin: 0;
  color: #7f8c8d;
  font-size: 16px;
}

.stats-row {
  margin-bottom: 30px;
}

.stat-card {
  background: white;
  border-radius: 12px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
  display: flex;
  align-items: center;
  transition: transform 0.3s ease;
}

.stat-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.12);
}

.stat-icon {
  width: 50px;
  height: 50px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  margin-right: 15px;
}

.stat-content {
  flex: 1;
}

.stat-number {
  font-size: 24px;
  font-weight: 700;
  color: #2c3e50;
  margin-bottom: 4px;
}

.stat-label {
  color: #7f8c8d;
  font-size: 14px;
}

.content-row {
  margin-bottom: 30px;
}

.dashboard-card {
  border-radius: 12px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
  margin-bottom: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.recent-list {
  max-height: 400px;
  overflow-y: auto;
}

.list-item {
  display: flex;
  align-items: center;
  padding: 15px 0;
  border-bottom: 1px solid #f5f5f5;
}

.list-item:last-child {
  border-bottom: none;
}

.item-avatar {
  margin-right: 15px;
}

.item-content {
  flex: 1;
}

.item-title {
  font-weight: 500;
  color: #2c3e50;
  margin-bottom: 4px;
}

.item-desc {
  color: #7f8c8d;
  font-size: 14px;
  margin-bottom: 4px;
}

.item-time {
  color: #bdc3c7;
  font-size: 12px;
}

.item-status {
  margin-left: 15px;
}

.quick-management {
  padding: 10px 0;
}

.management-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 15px;
}

.management-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 15px 10px;
  border-radius: 8px;
  border: 1px solid #f5f5f5;
  cursor: pointer;
  transition: all 0.3s ease;
  background: white;
}

.management-item:hover {
  border-color: #667eea;
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(102, 126, 234, 0.15);
}

.management-icon {
  width: 40px;
  height: 40px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  margin-bottom: 8px;
}

.management-text {
  color: #2c3e50;
  font-size: 13px;
  font-weight: 500;
  text-align: center;
}

@media (max-width: 768px) {
  .management-grid {
    grid-template-columns: repeat(2, 1fr);
    gap: 10px;
  }
  
  .management-item {
    padding: 12px 8px;
  }
  
  .management-icon {
    width: 35px;
    height: 35px;
  }
  
  .management-text {
    font-size: 12px;
  }
}


</style> 