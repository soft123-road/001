<template>
  <div class="admin-reservations">
    <div class="page-header">
      <h1>预约管理</h1>
      <p>管理展览预约记录</p>
    </div>

    <!-- 搜索和筛选 -->
    <el-card class="filter-card">
      <el-row :gutter="20" style="margin-bottom: 10px;">
        <el-col :xs="24" :sm="6">
          <el-select 
            v-model="statusFilter" 
            placeholder="选择状态" 
            clearable 
            @change="handleFilter"
          >
            <el-option label="已确认" value="confirmed" />
            <el-option label="已取消" value="cancelled" />
          </el-select>
        </el-col>
        <el-col :xs="24" :sm="5">
          <el-date-picker
            v-model="startDate"
            type="date"
            placeholder="开始日期"
            format="YYYY-MM-DD"
            value-format="YYYY-MM-DD"
            style="width: 100%"
            @change="handleFilter"
          />
        </el-col>
        <el-col :xs="24" :sm="5">
          <el-date-picker
            v-model="endDate"
            type="date"
            placeholder="结束日期"
            format="YYYY-MM-DD"
            value-format="YYYY-MM-DD"
            style="width: 100%"
            @change="handleFilter"
          />
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :xs="24" :sm="4">
          <el-button type="primary" @click="refreshData">
            <el-icon><Refresh /></el-icon>
            刷新
          </el-button>
        </el-col>
      </el-row>
    </el-card>

    <!-- 数据统计 -->
    <el-row :gutter="20" class="stats-row">
      <el-col :xs="12" :sm="6">
        <div class="stat-item">
          <div class="stat-number">{{ stats.totalReservations || 0 }}</div>
          <div class="stat-label">总预约数</div>
        </div>
      </el-col>
      <el-col :xs="12" :sm="6">
        <div class="stat-item">
          <div class="stat-number">{{ stats.confirmedReservations || 0 }}</div>
          <div class="stat-label">已确认</div>
        </div>
      </el-col>
      <el-col :xs="12" :sm="6">
        <div class="stat-item">
          <div class="stat-number">{{ stats.cancelledReservations || 0 }}</div>
          <div class="stat-label">已取消</div>
        </div>
      </el-col>
      <el-col :xs="12" :sm="6">
        <div class="stat-item">
          <div class="stat-number">{{ stats.todayReservations || 0 }}</div>
          <div class="stat-label">今日预约</div>
        </div>
      </el-col>
    </el-row>

    <!-- 预约列表 -->
    <el-card class="table-card">
      <el-table 
        :data="reservations" 
        v-loading="loading" 
        stripe 
        style="width: 100%"
        :default-sort="{ prop: 'createdAt', order: 'descending' }"
      >
        <el-table-column prop="id" label="ID" width="80" sortable />
        
        <el-table-column label="展览信息" min-width="200">
          <template #default="{ row }">
            <div class="exhibition-info">
              <el-avatar :size="40" :src="row.exhibitionImage" shape="square" fit="cover">
                <el-icon><Picture /></el-icon>
              </el-avatar>
              <div class="exhibition-text">
                <div class="exhibition-title">{{ row.exhibitionTitle }}</div>
                <div class="exhibition-location">{{ row.exhibitionLocation }}</div>
              </div>
            </div>
          </template>
        </el-table-column>
        
        <el-table-column label="用户信息" min-width="150">
          <template #default="{ row }">
            <div class="user-info">
              <div class="username">{{ row.username || '未知用户' }}</div>
              <div class="user-contact">{{ row.email || row.phone || '-' }}</div>
            </div>
          </template>
        </el-table-column>
        
        <el-table-column prop="reservationDate" label="预约日期" width="120" sortable />
        
        <el-table-column prop="visitors" label="参观人数" width="100" />
        
        <el-table-column label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)" size="small">
              {{ getStatusText(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        
        <el-table-column prop="createdAt" label="预约时间" width="160" sortable>
          <template #default="{ row }">
            {{ formatDateTime(row.createdAt) }}
          </template>
        </el-table-column>
        
        <el-table-column label="操作" width="150" fixed="right">
          <template #default="{ row }">
            <div class="action-buttons">
              <el-button type="primary" size="small" @click="viewDetail(row)">
                <el-icon><View /></el-icon>
                详情
              </el-button>
              <el-button type="danger" size="small" @click="deleteItem(row)">
                <el-icon><Delete /></el-icon>
                删除
              </el-button>
            </div>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <div class="pagination-container">
        <el-pagination
          background
          layout="total, prev, pager, next"
          :total="pagination.total"
          :page-size="pagination.size"
          :current-page="pagination.current"
          @current-change="handlePageChange"
          :hide-on-single-page="false"
        />
      </div>
    </el-card>

    <!-- 详情对话框 -->
    <el-dialog v-model="detailVisible" title="预约详情" width="600px">
      <div v-if="selectedItem" class="detail-content">
        <el-descriptions border :column="2">
          <el-descriptions-item label="预约ID">{{ selectedItem.id }}</el-descriptions-item>
          <el-descriptions-item label="预约状态">
            <el-tag :type="getStatusType(selectedItem.status)" size="small">
              {{ getStatusText(selectedItem.status) }}
            </el-tag>
          </el-descriptions-item>
          <el-descriptions-item label="展览名称">{{ selectedItem.exhibitionTitle }}</el-descriptions-item>
          <el-descriptions-item label="展厅位置">{{ selectedItem.exhibitionLocation }}</el-descriptions-item>
          <el-descriptions-item label="预约用户">{{ selectedItem.username || '未知用户' }}</el-descriptions-item>
          <el-descriptions-item label="联系方式">{{ selectedItem.email || selectedItem.phone || '-' }}</el-descriptions-item>
          <el-descriptions-item label="预约日期">{{ selectedItem.reservationDate }}</el-descriptions-item>
          <el-descriptions-item label="参观人数">{{ selectedItem.visitors }}人</el-descriptions-item>
          <el-descriptions-item label="预约时间">{{ formatDateTime(selectedItem.createdAt) }}</el-descriptions-item>
          <el-descriptions-item label="更新时间">{{ formatDateTime(selectedItem.updatedAt) }}</el-descriptions-item>
        </el-descriptions>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted, reactive } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { reservationApi } from '@/api/reservation'
import {
  Refresh,
  View,
  Delete,
  Picture
} from '@element-plus/icons-vue'

// 响应式数据
const loading = ref(false)
const reservations = ref([])
const statusFilter = ref('')
const startDate = ref('')
const endDate = ref('')
const detailVisible = ref(false)
const selectedItem = ref(null)
const stats = ref({})

// 分页信息
const pagination = reactive({
  current: 1,
  size: 10,
  total: 0
})

// 获取预约统计信息
const loadStats = async () => {
  try {
    const response = await reservationApi.getReservationStats()
    if (response.success) {
      stats.value = response.data || {}
    }
  } catch (error) {
    console.error('获取统计信息失败:', error)
  }
}

// 获取预约列表
const loadReservations = async () => {
  loading.value = true
  try {
    const params = {
      page: pagination.current,
      size: pagination.size
    }
    
    if (statusFilter.value) {
      params.status = statusFilter.value
    }
    
    if (startDate.value) {
      params.startDate = startDate.value
    }
    
    if (endDate.value) {
      params.endDate = endDate.value
    }

    const response = await reservationApi.getAllReservations(params)
    if (response && response.success) {
      const data = response.data
      reservations.value = data.records || data || []
      pagination.total = data.total || 0
    } else {
      ElMessage.error('获取预约列表失败')
    }
  } catch (error) {
    console.error('获取预约列表失败:', error)
    ElMessage.error('获取预约列表失败，请重试')
  } finally {
    loading.value = false
  }
}

// 筛选处理
const handleFilter = () => {
  pagination.current = 1
  loadReservations()
}

// 分页处理
const handlePageChange = (page) => {
  pagination.current = page
  loadReservations()
}

// 刷新数据
const refreshData = () => {
  statusFilter.value = ''
  startDate.value = ''
  endDate.value = ''
  pagination.current = 1
  loadReservations()
  loadStats()
}

// 查看详情
const viewDetail = (item) => {
  selectedItem.value = item
  detailVisible.value = true
}



// 删除项目
const deleteItem = async (item) => {
  try {
    await ElMessageBox.confirm(
      `确定要删除用户"${item.username}"的预约记录吗？`,
      '删除确认',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning',
      }
    )
    
    const response = await reservationApi.deleteReservation(item.id)
    if (response.success) {
      ElMessage.success('删除成功')
      loadReservations()
      loadStats()
    } else {
      ElMessage.error(response.message || '删除失败')
    }
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除失败:', error)
      ElMessage.error('删除失败，请重试')
    }
  }
}

// 获取状态对应的标签类型
const getStatusType = (status) => {
  return status === 'confirmed' ? 'success' : 'danger'
}

// 获取状态文本
const getStatusText = (status) => {
  return status === 'confirmed' ? '已确认' : '已取消'
}

// 格式化日期时间
const formatDateTime = (dateTime) => {
  if (!dateTime) return '-'
  return new Date(dateTime).toLocaleString('zh-CN')
}

// 初始化
onMounted(() => {
  loadReservations()
  loadStats()
})
</script>

<style scoped>
.admin-reservations {
  padding: 0;
}

.page-header {
  margin-bottom: 20px;
}

.page-header h1 {
  margin: 0 0 5px 0;
  color: #2c3e50;
  font-size: 24px;
  font-weight: 600;
}

.page-header p {
  margin: 0;
  color: #7f8c8d;
  font-size: 14px;
}

.filter-card, .table-card {
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
  margin-bottom: 20px;
}

.stats-row {
  margin-bottom: 20px;
}

.stat-item {
  background: white;
  border-radius: 8px;
  padding: 20px;
  text-align: center;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
}

.stat-number {
  font-size: 24px;
  font-weight: 600;
  color: #409EFF;
  margin-bottom: 5px;
}

.stat-label {
  color: #666;
  font-size: 14px;
}

.exhibition-info {
  display: flex;
  align-items: center;
  gap: 10px;
}

.exhibition-text {
  flex: 1;
}

.exhibition-title {
  font-weight: 500;
  color: #2c3e50;
  font-size: 14px;
  margin-bottom: 2px;
}

.exhibition-location {
  color: #666;
  font-size: 12px;
}

.user-info {
  text-align: left;
}

.username {
  font-weight: 500;
  color: #2c3e50;
  font-size: 14px;
  margin-bottom: 2px;
}

.user-contact {
  color: #666;
  font-size: 12px;
}

.pagination-container {
  display: flex;
  justify-content: center;
  margin-top: 20px;
  padding: 15px 0;
}

.detail-content {
  padding: 10px 0;
}

.action-buttons {
  display: flex;
  gap: 8px;
}

@media (max-width: 768px) {
  .exhibition-info {
    flex-direction: column;
    align-items: flex-start;
    gap: 5px;
  }
}
</style> 