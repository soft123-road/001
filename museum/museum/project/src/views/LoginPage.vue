<template>
  <div class="login-page">
    <div class="auth-container">
      <div class="auth-card">
        <div class="auth-header">
          <h2>登录</h2>
          <p>登录您的中国国家博物馆账号</p>
        </div>
        
        <el-form 
          ref="loginForm"
          :model="formData"
          :rules="loginRules"
          label-position="top"
          @submit.prevent="handleLogin"
        >
          <el-form-item label="用户名" prop="username">
            <el-input 
              v-model="formData.username"
              placeholder="请输入用户名" 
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
          
          <div class="remember-forgot">
            <el-checkbox v-model="rememberMe" @change="handleRememberMeChange">记住我</el-checkbox>
            <el-link type="primary" :underline="false" @click="showForgotPasswordDialog">忘记密码？</el-link>
          </div>
          
          <el-button 
            type="primary" 
            class="auth-button" 
            :loading="loading"
            @click="handleLogin"
          >
            登录
          </el-button>
        </el-form>
        

        
        <div class="auth-footer">
          <p>还没有账号？<router-link to="/register">立即注册</router-link></p>
        </div>
      </div>
      
      <!-- 忘记密码对话框 -->
      <el-dialog
        v-model="forgotPasswordVisible"
        title="忘记密码"
        width="400px"
        :close-on-click-modal="false"
      >
        <el-form 
          ref="forgotPasswordForm"
          :model="forgotPasswordData"
          :rules="forgotPasswordRules"
          label-position="top"
        >
          <el-form-item label="用户名" prop="username">
            <el-input 
              v-model="forgotPasswordData.username"
              placeholder="请输入您的用户名" 
              prefix-icon="User"
            />
          </el-form-item>
        </el-form>
        
        <template #footer>
          <span class="dialog-footer">
            <el-button @click="forgotPasswordVisible = false">取消</el-button>
            <el-button 
              type="primary" 
              :loading="forgotPasswordLoading"
              @click="handleResetPassword"
            >
              重置密码
            </el-button>
          </span>
        </template>
      </el-dialog>
      
      <div class="auth-image">
        <img src="/images/login.png" alt="中国国家博物馆" />
        <div class="image-overlay"></div>
        <div class="image-text">
          <h2>探索中华文明</h2>
          <p>登录后获取更多专属服务与体验</p>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import { User, Lock } from '@element-plus/icons-vue'
import { useUserStore } from '@/stores/user'
import { authApi } from '@/api/auth'

const router = useRouter()
const route = useRoute()
const userStore = useUserStore()
const loginForm = ref(null)

const formData = reactive({
  username: '',
  password: ''
})

const loginRules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' },
    { min: 3, max: 20, message: '用户名长度应为3-20个字符', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 6, max: 20, message: '密码长度应为6-20个字符', trigger: 'blur' }
  ]
}

const loading = ref(false)
const rememberMe = ref(false)

// 忘记密码对话框
const forgotPasswordVisible = ref(false)
const forgotPasswordLoading = ref(false)
const forgotPasswordForm = ref(null)

const forgotPasswordData = reactive({
  username: ''
})

const forgotPasswordRules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' },
    { min: 3, max: 20, message: '用户名长度应为3-20个字符', trigger: 'blur' }
  ]
}

async function handleLogin() {
  if (!loginForm.value) return
  
  try {
    await loginForm.value.validate()
    loading.value = true
    
    const result = await userStore.login(formData.username, formData.password, rememberMe.value)
    
    if (result.success) {
      ElMessage.success('登录成功')
      
      // 如果选择了记住我，保存用户名到本地存储
      if (rememberMe.value) {
        localStorage.setItem('rememberedUsername', formData.username)
        console.log('💾 已保存用户名到本地存储:', formData.username)
      } else {
        localStorage.removeItem('rememberedUsername')
        console.log('🗑️ 已清除保存的用户名')
      }
      
      // 跳转到原来要访问的页面或首页
      const redirect = route.query.redirect || '/'
      router.push(redirect)
    } else {
      ElMessage.error(result.message)
    }
  } catch (error) {
    console.error('登录失败:', error)
    ElMessage.error('登录失败，请重试')
  } finally {
    loading.value = false
  }
}

// 显示忘记密码对话框
function showForgotPasswordDialog() {
  forgotPasswordVisible.value = true
  forgotPasswordData.username = ''
}

// 处理重置密码
async function handleResetPassword() {
  if (!forgotPasswordForm.value) return

  try {
    await forgotPasswordForm.value.validate()
    forgotPasswordLoading.value = true

    const response = await authApi.resetPassword({
      username: forgotPasswordData.username
    })

    if (response.success) {
      ElMessage.success('密码已重置为：123456，请使用新密码登录')
      forgotPasswordVisible.value = false
      // 自动填充用户名到登录表单
      formData.username = forgotPasswordData.username
    } else {
      ElMessage.error(response.message || '用户不存在或重置失败')
    }
  } catch (error) {
    if (error.response?.status === 404) {
      ElMessage.error('用户不存在')
    } else {
      console.error('重置密码失败:', error)
      ElMessage.error('重置密码失败，请重试')
    }
  } finally {
    forgotPasswordLoading.value = false
  }
}

// 处理记住我复选框变化
function handleRememberMeChange(value) {
  // 如果用户取消勾选"记住我"，清除保存的用户名
  if (!value) {
    localStorage.removeItem('rememberedUsername')
  }
}

// 页面加载时检查是否有记住的用户名
onMounted(() => {
  const rememberedUsername = localStorage.getItem('rememberedUsername')
  console.log('🔍 页面加载 - 检查记住的用户名:', rememberedUsername)
  
  if (rememberedUsername) {
    formData.username = rememberedUsername
    rememberMe.value = true
    console.log('✅ 已自动填充用户名:', rememberedUsername)
  } else {
    console.log('ℹ️ 没有找到记住的用户名')
  }
})
</script>

<style scoped>
.login-page {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 2rem 0;
}

.auth-container {
  display: grid;
  grid-template-columns: 1fr 1fr;
  width: 900px;
  max-width: 90%;
  box-shadow: 0 0 30px rgba(0, 0, 0, 0.3);
  border-radius: 12px;
  overflow: hidden;
  backdrop-filter: blur(10px);
}

.auth-card {
  background-color: rgba(255, 255, 255, 0.95);
  backdrop-filter: blur(10px);
  padding: 3rem 2rem;
}

.auth-header {
  text-align: center;
  margin-bottom: 2rem;
}

.auth-header h2 {
  font-size: 1.8rem;
  color: var(--primary-color);
  margin-bottom: 0.5rem;
}

.auth-header p {
  color: var(--text-light);
}

.auth-button {
  width: 100%;
  padding: 0.75rem 0;
  font-size: 1rem;
  margin-top: 1rem;
}

.remember-forgot {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 0.5rem;
}



.auth-footer {
  text-align: center;
  color: var(--text-light);
}

.auth-footer a {
  color: var(--primary-color);
  font-weight: 500;
}

.auth-image {
  position: relative;
}

.auth-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.image-overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: linear-gradient(to bottom, rgba(107, 26, 35, 0.7), rgba(0, 0, 0, 0.8));
}

.image-text {
  position: absolute;
  bottom: 3rem;
  left: 0;
  right: 0;
  text-align: center;
  color: white;
  padding: 0 1rem;
}

.image-text h2 {
  font-size: 2rem;
  margin-bottom: 0.8rem;
}

.image-text p {
  font-size: 1.1rem;
  max-width: 80%;
  margin: 0 auto;
}

@media (max-width: 768px) {
  .auth-container {
    grid-template-columns: 1fr;
    width: 450px;
  }
  
  .auth-image {
    display: none;
  }
}
</style>