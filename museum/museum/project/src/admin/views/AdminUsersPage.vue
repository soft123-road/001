<template>
  <div class="admin-users">
    <div class="page-header">
      <h1>用户管理</h1>
      <p>管理注册用户信息和账户状态</p>
    </div>

    <!-- 搜索和筛选 -->
    <el-card class="filter-card">
      <el-row :gutter="20" style="margin-bottom: 10px;">
        <el-col :xs="24" :sm="8">
          <el-input
            v-model="searchQuery"
            placeholder="搜索用户名或邮箱"
            prefix-icon="Search"
            clearable
            @input="handleSearch"
          />
        </el-col>
        <el-col :xs="24" :sm="6">
          <el-select 
            v-model="statusFilter" 
            placeholder="选择状态" 
            clearable 
            @change="handleFilter"
          >
            <el-option label="正常" value="active" />
            <el-option label="禁用" value="disabled" />
          </el-select>
        </el-col>
        <el-col :xs="24" :sm="5">
          <el-date-picker
            v-model="startDate"
            type="date"
            placeholder="注册开始日期"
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
            placeholder="注册结束日期"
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
          <div class="stat-number">{{ stats.totalUsers || 0 }}</div>
          <div class="stat-label">总用户数</div>
        </div>
      </el-col>
      <el-col :xs="12" :sm="6">
        <div class="stat-item">
          <div class="stat-number">{{ stats.activeUsers || 0 }}</div>
          <div class="stat-label">活跃用户</div>
        </div>
      </el-col>
      <el-col :xs="12" :sm="6">
        <div class="stat-item">
          <div class="stat-number">{{ stats.newUsersToday || 0 }}</div>
          <div class="stat-label">今日新增</div>
        </div>
      </el-col>
      <el-col :xs="12" :sm="6">
        <div class="stat-item">
          <div class="stat-number">{{ stats.disabledUsers || 0 }}</div>
          <div class="stat-label">已禁用</div>
        </div>
      </el-col>
    </el-row>

    <!-- 用户列表 -->
    <el-card class="table-card">
      <el-table 
        :data="users" 
        v-loading="loading" 
        stripe 
        style="width: 100%"
        :default-sort="{ prop: 'createdAt', order: 'descending' }"
      >
        <el-table-column prop="id" label="ID" width="80" sortable />
        
        <el-table-column label="用户信息" min-width="200">
          <template #default="{ row }">
            <div class="user-info">
              <el-avatar :size="40" :src="row.avatar" :icon="UserFilled" />
              <div class="user-text">
                <div class="username">{{ row.username }}</div>
                <div class="name">{{ row.name || '-' }}</div>
              </div>
            </div>
          </template>
        </el-table-column>
        
        <el-table-column prop="email" label="邮箱" min-width="200" />
        
        <el-table-column label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getUserStatusType(row.status)" size="small">
              {{ getUserStatusText(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        
        <el-table-column label="收藏数" width="100">
          <template #default="{ row }">
            <span>{{ (row.favoriteCollections || 0) + (row.favoriteExhibitions || 0) }}</span>
          </template>
        </el-table-column>
        
        <el-table-column label="预约数" width="100">
          <template #default="{ row }">
            <span>{{ row.reservationCount || 0 }}</span>
          </template>
        </el-table-column>
        
        <el-table-column prop="createdAt" label="注册时间" width="160" sortable>
          <template #default="{ row }">
            {{ formatDateTime(row.createdAt) }}
          </template>
        </el-table-column>
        
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <div class="action-buttons">
              <el-button type="primary" size="small" @click="viewDetail(row)">
                <el-icon><View /></el-icon>
                详情
              </el-button>
              <el-dropdown @command="(command) => handleUserAction(row, command)">
                <el-button type="warning" size="small">
                  操作<el-icon class="el-icon--right"><ArrowDown /></el-icon>
                </el-button>
                <template #dropdown>
                  <el-dropdown-menu>
                    <el-dropdown-item 
                      command="toggle-status" 
                      :disabled="row.username === 'admin'"
                    >
                      {{ row.status === 'active' ? '禁用账户' : '启用账户' }}
                    </el-dropdown-item>
                    <el-dropdown-item 
                      command="reset-password"
                      :disabled="row.username === 'admin'"
                    >
                      重置密码
                    </el-dropdown-item>
                  </el-dropdown-menu>
                </template>
              </el-dropdown>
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

    <!-- 用户详情对话框 -->
    <el-dialog v-model="detailVisible" title="用户详情" width="600px">
      <div v-if="selectedUser" class="detail-content">
        <el-descriptions border :column="2">
          <el-descriptions-item label="用户ID">{{ selectedUser.id }}</el-descriptions-item>
          <el-descriptions-item label="用户名">{{ selectedUser.username }}</el-descriptions-item>
          <el-descriptions-item label="姓名">{{ selectedUser.name || '-' }}</el-descriptions-item>
          <el-descriptions-item label="邮箱">{{ selectedUser.email }}</el-descriptions-item>
          <el-descriptions-item label="账户状态">
            <el-tag :type="getUserStatusType(selectedUser.status)" size="small">
              {{ getUserStatusText(selectedUser.status) }}
            </el-tag>
          </el-descriptions-item>
          <el-descriptions-item label="收藏文物">{{ selectedUser.favoriteCollections || 0 }}件</el-descriptions-item>
          <el-descriptions-item label="收藏展览">{{ selectedUser.favoriteExhibitions || 0 }}个</el-descriptions-item>
          <el-descriptions-item label="预约次数">{{ selectedUser.reservationCount || 0 }}次</el-descriptions-item>
          <el-descriptions-item label="注册时间">{{ formatDateTime(selectedUser.createdAt) }}</el-descriptions-item>
          <el-descriptions-item label="最后更新">{{ formatDateTime(selectedUser.updatedAt) }}</el-descriptions-item>
        </el-descriptions>
        
        <div class="user-avatar-section" style="margin-top: 20px; text-align: center;">
          <h4>用户头像</h4>
          <el-avatar :size="80" :src="selectedUser.avatar" :icon="UserFilled" />
        </div>
      </div>
    </el-dialog>

    <!-- 重置密码对话框 -->
    <el-dialog v-model="resetPasswordVisible" title="重置密码" width="400px">
      <div v-if="selectedUser" class="reset-password-content">
        <p>确定要重置用户 <strong>{{ selectedUser.username }}</strong> 的密码吗？</p>
        <p>重置后的默认密码为：<code>123456</code></p>
        <el-alert
          title="提醒"
          type="warning"
          :closable="false"
          style="margin: 15px 0;"
        >
          用户需要在下次登录时修改密码
        </el-alert>
      </div>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="resetPasswordVisible = false">取消</el-button>
          <el-button type="danger" @click="confirmResetPassword" :loading="resettingPassword">
            确定重置
          </el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { UserFilled, Refresh, View, ArrowDown } from '@element-plus/icons-vue'
import { userManagementApi } from '@/api/userManagement'

// 响应式数据
const loading = ref(false)
const users = ref([])
const searchQuery = ref('')
const statusFilter = ref('')
const startDate = ref('')
const endDate = ref('')
const detailVisible = ref(false)
const resetPasswordVisible = ref(false)
const resettingPassword = ref(false)
const selectedUser = ref(null)
const stats = ref({})

// 分页信息
const pagination = reactive({
  current: 1,
  size: 10,
  total: 0
})

// 获取用户统计信息
const loadStats = async () => {
  try {
    const response = await userManagementApi.getUserStats()
    if (response.success) {
      stats.value = response.data || {}
    }
  } catch (error) {
    console.error('获取统计信息失败:', error)
  }
}

// 获取用户列表
const loadUsers = async () => {
  loading.value = true
  try {
    const params = {
      page: pagination.current,
      size: pagination.size
    }
    
    if (searchQuery.value) {
      params.search = searchQuery.value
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

    const response = await userManagementApi.getUserList(params)
    if (response && response.success) {
      const data = response.data
      users.value = data.records || data || []
      pagination.total = data.total || 0
      pagination.current = data.current || 1
      pagination.size = data.size || 10
    } else {
      ElMessage.error('获取用户列表失败')
    }
  } catch (error) {
    console.error('获取用户列表失败:', error)
    ElMessage.error('获取用户列表失败，请重试')
  } finally {
    loading.value = false
  }
}

// 搜索处理
const handleSearch = () => {
  pagination.current = 1
  loadUsers()
}

// 筛选处理
const handleFilter = () => {
  pagination.current = 1
  loadUsers()
}

// 分页处理
const handlePageChange = (page) => {
  pagination.current = page
  loadUsers()
}

// 刷新数据
const refreshData = () => {
  searchQuery.value = ''
  statusFilter.value = ''
  startDate.value = ''
  endDate.value = ''
  pagination.current = 1
  loadUsers()
  loadStats()
}

// 查看详情
const viewDetail = async (user) => {
  try {
    const response = await userManagementApi.getUserDetail(user.id)
    if (response.success) {
      selectedUser.value = response.data
      detailVisible.value = true
    } else {
      ElMessage.error('获取用户详情失败')
    }
  } catch (error) {
    console.error('获取用户详情失败:', error)
    ElMessage.error('获取用户详情失败')
  }
}

// 用户操作处理
const handleUserAction = async (user, action) => {
  selectedUser.value = user
  
  switch (action) {
    case 'toggle-status':
      await toggleUserStatus(user)
      break
    case 'reset-password':
      resetPasswordVisible.value = true
      break
  }
}

// 切换用户状态
const toggleUserStatus = async (user) => {
  const actionText = user.status === 'active' ? '禁用' : '启用'
  
  try {
    await ElMessageBox.confirm(
      `确定要${actionText}用户"${user.username}"吗？`,
      '状态变更确认',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning',
      }
    )
    
    const response = await userManagementApi.toggleUserStatus(user.id)
    if (response.success) {
      ElMessage.success(response.message)
      loadUsers() // 重新加载用户列表
      loadStats() // 重新加载统计信息
    } else {
      ElMessage.error(response.message || '状态变更失败')
    }
    
  } catch (error) {
    if (error !== 'cancel') {
      console.error('状态变更失败:', error)
      ElMessage.error('状态变更失败，请重试')
    }
  }
}

// 确认重置密码
const confirmResetPassword = async () => {
  if (!selectedUser.value) return
  
  resettingPassword.value = true
  try {
    const response = await userManagementApi.resetUserPassword(selectedUser.value.id)
    if (response.success) {
      ElMessage.success(response.message || '密码重置成功，默认密码为：123456')
      resetPasswordVisible.value = false
    } else {
      ElMessage.error(response.message || '重置密码失败')
    }
    
  } catch (error) {
    console.error('重置密码失败:', error)
    ElMessage.error('重置密码失败，请重试')
  } finally {
    resettingPassword.value = false
  }
}

// 获取用户状态对应的标签类型
const getUserStatusType = (status) => {
  return status === 'active' ? 'success' : 'danger'
}

// 获取用户状态文本
const getUserStatusText = (status) => {
  return status === 'active' ? '正常' : '已禁用'
}

// 格式化日期时间
const formatDateTime = (dateTime) => {
  if (!dateTime) return '-'
  return new Date(dateTime).toLocaleString('zh-CN')
}

// 初始化
onMounted(() => {
  loadUsers()
  loadStats()
})
</script>

<style scoped>
.admin-users {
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

.user-info {
  display: flex;
  align-items: center;
  gap: 10px;
}

.user-text {
  flex: 1;
}

.username {
  font-weight: 500;
  color: #2c3e50;
  font-size: 14px;
  margin-bottom: 2px;
}

.name {
  color: #666;
  font-size: 12px;
}

.action-buttons {
  display: flex;
  gap: 8px;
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

.user-avatar-section h4 {
  margin-bottom: 15px;
  color: #2c3e50;
}

.reset-password-content {
  text-align: center;
  padding: 10px 0;
}

.reset-password-content p {
  margin-bottom: 10px;
}

.reset-password-content code {
  background: #f5f5f5;
  padding: 2px 6px;
  border-radius: 3px;
  color: #e74c3c;
  font-weight: bold;
}

@media (max-width: 768px) {
  .user-info {
    flex-direction: column;
    align-items: flex-start;
    gap: 5px;
  }
  
  .action-buttons {
    flex-direction: column;
    width: 100%;
  }
}
</style> 