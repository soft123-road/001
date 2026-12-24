<template>
  <div class="admin-profile">
    <div class="profile-content">
      <el-row :gutter="20">
        <!-- 个人信息卡片 -->
        <el-col :xs="24" :md="16">
          <el-card class="profile-card">
            <template #header>
              <div class="card-header">
                <div class="header-left">
                  <h2>个人中心</h2>
                  <span class="header-subtitle">管理您的个人信息和账户设置</span>
                </div>
                <el-button v-if="!isEditing" type="primary" @click="startEdit">
                  <el-icon><Edit /></el-icon>
                  编辑信息
                </el-button>
              </div>
            </template>
            
            <el-form
              ref="profileForm"
              :model="profileData"
              :rules="profileRules"
              label-width="80px"
              :disabled="!isEditing"
            >
              <el-form-item label="用户名" prop="username">
                <el-input v-model="profileData.username" disabled />
              </el-form-item>
              
              <el-form-item label="姓名" prop="name">
                <el-input v-model="profileData.name" placeholder="请输入姓名" />
              </el-form-item>
              
              <el-form-item label="邮箱" prop="email">
                <el-input v-model="profileData.email" placeholder="请输入邮箱" />
              </el-form-item>
              
              <el-form-item label="头像" prop="avatar">
                <div class="avatar-upload">
                  <el-input v-model="profileData.avatar" placeholder="请输入头像URL" />
                  <div class="avatar-preview">
                    <el-avatar :size="60" :src="profileData.avatar" icon="UserFilled" />
                  </div>
                </div>
              </el-form-item>
              
              <el-form-item v-if="isEditing">
                <el-button type="primary" :loading="saving" @click="saveProfile">
                  保存修改
                </el-button>
                <el-button @click="cancelEdit">取消</el-button>
              </el-form-item>
            </el-form>
          </el-card>
          
          <!-- 快捷操作 -->
          <el-card class="quick-card">
            <template #header>
              <span>快捷操作</span>
            </template>
            
            <div class="quick-actions">
              <el-button @click="$router.push('/admin/dashboard')" block>
                <el-icon><DataAnalysis /></el-icon>
                返回数据看板
              </el-button>
              
              <el-button @click="$router.push('/admin/settings')" block>
                <el-icon><Setting /></el-icon>
                系统介绍
              </el-button>
            </div>
          </el-card>
        </el-col>
        
        <!-- 账户信息和操作 -->
        <el-col :xs="24" :md="8">
          <!-- 头像信息卡片 -->
          <el-card class="avatar-card">
            <div class="avatar-section">
              <el-avatar :size="80" :src="adminUser?.avatar" icon="UserFilled" class="large-avatar" />
              <div class="user-info">
                <h3>{{ adminUser?.name || '系统管理员' }}</h3>
                <el-tag type="success" size="small">系统管理员</el-tag>
              </div>
            </div>
          </el-card>
          
          <el-card class="info-card">
            <template #header>
              <span>账户信息</span>
            </template>
            
            <div class="account-info">
              <div class="info-item">
                <span class="info-label">用户名</span>
                <span class="info-value">{{ adminUser?.username }}</span>
              </div>
              
              <div class="info-item">
                <span class="info-label">注册时间</span>
                <span class="info-value">{{ formatDate(adminUser?.createdAt) }}</span>
              </div>
              
              <div class="info-item">
                <span class="info-label">最后更新</span>
                <span class="info-value">{{ formatDate(adminUser?.updatedAt) }}</span>
              </div>
            </div>
            
            <div class="account-actions">
              <el-button type="warning" @click="showPasswordDialog" block>
                <el-icon><Lock /></el-icon>
                修改密码
              </el-button>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>

    <!-- 修改密码对话框 -->
    <el-dialog v-model="passwordDialogVisible" title="修改密码" width="400px">
      <el-form
        ref="passwordForm"
        :model="passwordData"
        :rules="passwordRules"
        label-width="80px"
      >
        <el-form-item label="旧密码" prop="oldPassword">
          <el-input
            v-model="passwordData.oldPassword"
            type="password"
            placeholder="请输入当前密码"
            show-password
          />
        </el-form-item>
        
        <el-form-item label="新密码" prop="newPassword">
          <el-input
            v-model="passwordData.newPassword"
            type="password"
            placeholder="请输入新密码"
            show-password
          />
        </el-form-item>
        
        <el-form-item label="确认密码" prop="confirmPassword">
          <el-input
            v-model="passwordData.confirmPassword"
            type="password"
            placeholder="请再次输入新密码"
            show-password
          />
        </el-form-item>
      </el-form>
      
      <template #footer>
        <el-button @click="passwordDialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="changingPassword" @click="changePassword">
          确定修改
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { useAdminStore } from '@/stores/admin'
import { ElMessage } from 'element-plus'
import {
  Edit,
  Lock,
  DataAnalysis,
  Setting,
  UserFilled
} from '@element-plus/icons-vue'

const adminStore = useAdminStore()
const profileForm = ref(null)
const passwordForm = ref(null)
const isEditing = ref(false)
const saving = ref(false)
const passwordDialogVisible = ref(false)
const changingPassword = ref(false)

const adminUser = computed(() => adminStore.adminUser)

// 个人信息表单数据
const profileData = reactive({
  username: '',
  name: '',
  email: '',
  avatar: ''
})

// 原始数据备份（用于取消编辑时恢复）
const originalData = reactive({})

// 密码修改数据
const passwordData = reactive({
  oldPassword: '',
  newPassword: '',
  confirmPassword: ''
})

// 表单验证规则
const profileRules = {
  name: [
    { required: true, message: '请输入姓名', trigger: 'blur' }
  ],
  email: [
    { required: true, message: '请输入邮箱', trigger: 'blur' },
    { type: 'email', message: '请输入正确的邮箱格式', trigger: 'blur' }
  ]
}

const passwordRules = {
  oldPassword: [
    { required: true, message: '请输入当前密码', trigger: 'blur' }
  ],
  newPassword: [
    { required: true, message: '请输入新密码', trigger: 'blur' },
    { min: 6, message: '密码长度至少6位', trigger: 'blur' }
  ],
  confirmPassword: [
    { required: true, message: '请确认新密码', trigger: 'blur' },
    {
      validator: (rule, value, callback) => {
        if (value !== passwordData.newPassword) {
          callback(new Error('两次输入的密码不一致'))
        } else {
          callback()
        }
      },
      trigger: 'blur'
    }
  ]
}

// 初始化数据
const initData = () => {
  if (adminUser.value) {
    Object.assign(profileData, {
      username: adminUser.value.username,
      name: adminUser.value.name,
      email: adminUser.value.email,
      avatar: adminUser.value.avatar || ''
    })
    Object.assign(originalData, profileData)
  }
}

// 开始编辑
const startEdit = () => {
  isEditing.value = true
  Object.assign(originalData, profileData)
}

// 取消编辑
const cancelEdit = () => {
  isEditing.value = false
  Object.assign(profileData, originalData)
}

// 保存个人信息
const saveProfile = async () => {
  if (!profileForm.value) return
  
  try {
    await profileForm.value.validate()
    saving.value = true
    
    const result = await adminStore.updateAdminProfile({
      name: profileData.name,
      email: profileData.email,
      avatar: profileData.avatar
    })
    
    if (result.success) {
      ElMessage.success(result.message)
      isEditing.value = false
      Object.assign(originalData, profileData)
    } else {
      ElMessage.error(result.message)
    }
  } catch (error) {
    console.error('保存失败:', error)
  } finally {
    saving.value = false
  }
}

// 显示修改密码对话框
const showPasswordDialog = () => {
  passwordDialogVisible.value = true
  // 清空表单数据
  Object.assign(passwordData, {
    oldPassword: '',
    newPassword: '',
    confirmPassword: ''
  })
}

// 修改密码
const changePassword = async () => {
  if (!passwordForm.value) return
  
  try {
    await passwordForm.value.validate()
    changingPassword.value = true
    
    const result = await adminStore.changeAdminPassword({
      oldPassword: passwordData.oldPassword,
      newPassword: passwordData.newPassword
    })
    
    if (result.success) {
      ElMessage.success(result.message)
      passwordDialogVisible.value = false
      Object.assign(passwordData, {
        oldPassword: '',
        newPassword: '',
        confirmPassword: ''
      })
    } else {
      ElMessage.error(result.message)
    }
  } catch (error) {
    console.error('修改密码失败:', error)
  } finally {
    changingPassword.value = false
  }
}

// 格式化日期
const formatDate = (dateString) => {
  if (!dateString) return '--'
  return new Date(dateString).toLocaleDateString('zh-CN')
}

onMounted(() => {
  initData()
})
</script>

<style scoped>
.admin-profile {
  padding: 0;
  min-height: 100%;
  width: 100%;
}

.profile-content {
  width: 100%;
}

.profile-card, .info-card, .quick-card, .avatar-card {
  border-radius: 12px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
  margin-bottom: 20px;
  width: 100%;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.header-left h2 {
  margin: 0 0 4px 0;
  color: #2c3e50;
  font-size: 20px;
  font-weight: 600;
}

.header-subtitle {
  color: #7f8c8d;
  font-size: 14px;
}

/* 头像卡片样式 */
.avatar-card {
  text-align: center;
}

.avatar-section {
  padding: 20px 0;
}

.large-avatar {
  margin-bottom: 15px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}

.user-info h3 {
  margin: 8px 0;
  color: #2c3e50;
  font-size: 18px;
  font-weight: 600;
}

.avatar-upload {
  display: flex;
  align-items: center;
  gap: 15px;
}

.avatar-preview {
  flex-shrink: 0;
}

.account-info {
  margin-bottom: 20px;
}

.info-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 12px 0;
  border-bottom: 1px solid #f5f5f5;
}

.info-item:last-child {
  border-bottom: none;
}

.info-label {
  color: #666;
  font-size: 14px;
}

.info-value {
  color: #2c3e50;
  font-weight: 500;
}

.account-actions {
  margin-top: 20px;
}

.quick-actions {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

:deep(.el-form-item__label) {
  color: #2c3e50;
  font-weight: 500;
}

:deep(.el-button) {
  border-radius: 8px;
}

:deep(.el-card__header) {
  background: #fafafa;
  border-bottom: 1px solid #eee;
}

/* 确保元素占满父容器 */
:deep(.el-row) {
  width: 100%;
}

:deep(.el-col) {
  width: 100%;
}

/* 响应式调整 */
@media (max-width: 768px) {
  .profile-content :deep(.el-col) {
    margin-bottom: 20px;
  }
  
  .admin-profile {
    padding: 10px;
  }
}
</style> 