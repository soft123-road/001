<template>
  <div class="admin-login-page">
    <div class="admin-login-container">
      <div class="admin-login-card">
        <div class="admin-login-header">
          <div class="admin-icon">🏛️</div>
          <h2>管理员登录</h2>
          <p>博物馆管理系统后台</p>
        </div>
        
        <el-form 
          ref="adminLoginForm"
          :model="formData"
          :rules="loginRules"
          label-position="top"
          @submit.prevent="handleAdminLogin"
        >
          <el-form-item label="管理员账号" prop="username">
            <el-input 
              v-model="formData.username"
              placeholder="请输入管理员账号" 
              prefix-icon="User"
            />
          </el-form-item>
          
          <el-form-item label="密码" prop="password">
            <el-input 
              v-model="formData.password"
              type="password" 
              placeholder="请输入密码" 
              prefix-icon="Lock"
              show-password
            />
          </el-form-item>
          
          <el-button 
            type="primary" 
            class="admin-login-button" 
            :loading="loading"
            @click="handleAdminLogin"
          >
            登录管理后台
          </el-button>
        </el-form>
        
        <div class="admin-login-footer">
          <p>仅限管理员访问</p>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { useAdminStore } from '@/stores/admin'

const router = useRouter()
const adminStore = useAdminStore()
const adminLoginForm = ref(null)
const loading = ref(false)

const formData = reactive({
  username: '',
  password: ''
})

const loginRules = {
  username: [
    { required: true, message: '请输入管理员账号', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' }
  ]
}

const handleAdminLogin = async () => {
  if (!adminLoginForm.value) return
  
  try {
    await adminLoginForm.value.validate()
    loading.value = true

    // 使用admin store进行登录（异步）
    const result = await adminStore.adminLogin(formData.username, formData.password)
    
    if (result.success) {
      ElMessage.success(result.message)
      
      // 跳转到管理员数据看板
      setTimeout(() => {
        router.push('/admin/dashboard')
      }, 1000)
    } else {
      ElMessage.error(result.message)
    }
  } catch (error) {
    console.error('表单验证失败:', error)
    ElMessage.error('登录失败，请重试')
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.admin-login-page {
  min-height: 100vh;
  background: url('/images/admin/login.png') center/cover;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 20px;
  position: relative;
}

.admin-login-container {
  width: 100%;
  max-width: 400px;
}

.admin-login-card {
  background: rgba(255, 255, 255, 0.95);
  backdrop-filter: blur(10px);
  border-radius: 16px;
  box-shadow: 0 20px 60px rgba(0, 0, 0, 0.3);
  padding: 40px;
  border: 1px solid rgba(255, 255, 255, 0.2);
}

.admin-login-header {
  text-align: center;
  margin-bottom: 30px;
}

.admin-icon {
  font-size: 48px;
  margin-bottom: 15px;
}

.admin-login-header h2 {
  color: #2c3e50;
  margin-bottom: 8px;
  font-size: 28px;
  font-weight: 600;
}

.admin-login-header p {
  color: #7f8c8d;
  margin: 0;
}

:deep(.el-form-item__label) {
  color: #2c3e50;
  font-weight: 500;
}

:deep(.el-input__wrapper) {
  border-radius: 8px;
  box-shadow: 0 0 0 1px #e1e8ed;
  transition: all 0.3s ease;
}

:deep(.el-input__wrapper:hover) {
  box-shadow: 0 0 0 1px #667eea;
}

:deep(.el-input__wrapper.is-focus) {
  box-shadow: 0 0 0 1px #667eea;
}

.admin-login-button {
  width: 100%;
  height: 50px;
  margin-top: 20px;
  border-radius: 8px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border: none;
  font-size: 16px;
  font-weight: 500;
}

.admin-login-button:hover {
  background: linear-gradient(135deg, #5a6fd8 0%, #6a4190 100%);
}

.admin-login-footer {
  text-align: center;
  margin-top: 20px;
  padding-top: 20px;
  border-top: 1px solid #eee;
}

.admin-login-footer p {
  color: #95a5a6;
  font-size: 14px;
  margin: 0;
}
</style> 