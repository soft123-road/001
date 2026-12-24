<template>
  <div class="forgot-password-page">
    <div class="auth-container">
      <div class="auth-card">
        <div class="auth-header">
          <h2>忘记密码</h2>
          <p>请输入您的邮箱地址，我们将发送重置密码的验证码</p>
        </div>
        
        <!-- 第一步：输入邮箱 -->
        <div v-if="step === 1">
          <el-form 
            ref="emailForm"
            :model="emailFormData"
            :rules="emailRules"
            label-position="top"
          >
            <el-form-item label="邮箱地址" prop="email">
              <el-input 
                v-model="emailFormData.email"
                placeholder="请输入您的邮箱地址" 
                prefix-icon="Message"
              />
            </el-form-item>
            
            <el-button 
              type="primary" 
              class="auth-button" 
              :loading="loading"
              @click="sendVerificationCode"
            >
              发送验证码
            </el-button>
          </el-form>
        </div>
        
        <!-- 第二步：输入验证码和新密码 -->
        <div v-if="step === 2">
          <el-form 
            ref="resetForm"
            :model="resetFormData"
            :rules="resetRules"
            label-position="top"
          >
            <el-form-item label="验证码" prop="code">
              <div class="code-input-group">
                <el-input 
                  v-model="resetFormData.code"
                  placeholder="请输入6位验证码" 
                  prefix-icon="Key"
                  maxlength="6"
                />
                <el-button 
                  :disabled="countdown > 0"
                  @click="resendCode"
                  class="resend-btn"
                >
                  {{ countdown > 0 ? `${countdown}s后重发` : '重新发送' }}
                </el-button>
              </div>
            </el-form-item>
            
            <el-form-item label="新密码" prop="newPassword">
              <el-input 
                v-model="resetFormData.newPassword"
                type="password" 
                placeholder="请输入新密码" 
                prefix-icon="Lock"
                show-password
              />
            </el-form-item>
            
            <el-form-item label="确认新密码" prop="confirmPassword">
              <el-input 
                v-model="resetFormData.confirmPassword"
                type="password" 
                placeholder="请再次输入新密码" 
                prefix-icon="Lock"
                show-password
              />
            </el-form-item>
            
            <el-button 
              type="primary" 
              class="auth-button" 
              :loading="loading"
              @click="resetPassword"
            >
              重置密码
            </el-button>
          </el-form>
        </div>
        
        <!-- 第三步：重置成功 -->
        <div v-if="step === 3" class="success-step">
          <div class="success-icon">
            <el-icon size="60" color="#67C23A"><CircleCheckFilled /></el-icon>
          </div>
          <h3>密码重置成功！</h3>
          <p>您的密码已成功重置，请使用新密码登录</p>
          <el-button 
            type="primary" 
            class="auth-button" 
            @click="goToLogin"
          >
            去登录
          </el-button>
        </div>
        
        <div class="auth-footer">
          <p>想起密码了？<router-link to="/login">返回登录</router-link></p>
        </div>
      </div>
      
      <div class="auth-image">
        <img src="https://img.livekong.com/img/source/2022-03-07/4kKP3rtaNa.jpg!livekong" alt="中国国家博物馆" />
        <div class="image-overlay"></div>
        <div class="image-text">
          <h2>找回您的账号</h2>
          <p>安全便捷的密码重置服务</p>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { Message, Key, Lock, CircleCheckFilled } from '@element-plus/icons-vue'
import { authApi } from '@/api/auth'

const router = useRouter()

const step = ref(1) // 1: 输入邮箱, 2: 输入验证码和新密码, 3: 重置成功
const loading = ref(false)
const countdown = ref(0)

const emailFormData = reactive({
  email: ''
})

const resetFormData = reactive({
  code: '',
  newPassword: '',
  confirmPassword: ''
})

const emailRules = {
  email: [
    { required: true, message: '请输入邮箱地址', trigger: 'blur' },
    { type: 'email', message: '请输入正确的邮箱格式', trigger: 'blur' }
  ]
}

const resetRules = {
  code: [
    { required: true, message: '请输入验证码', trigger: 'blur' },
    { len: 6, message: '验证码应为6位数字', trigger: 'blur' }
  ],
  newPassword: [
    { required: true, message: '请输入新密码', trigger: 'blur' },
    { min: 6, max: 20, message: '密码长度应为6-20个字符', trigger: 'blur' }
  ],
  confirmPassword: [
    { required: true, message: '请确认新密码', trigger: 'blur' },
    {
      validator: (rule, value, callback) => {
        if (value !== resetFormData.newPassword) {
          callback(new Error('两次输入的密码不一致'))
        } else {
          callback()
        }
      },
      trigger: 'blur'
    }
  ]
}

// 发送验证码
async function sendVerificationCode() {
  const emailForm = document.querySelector('.auth-card form')
  if (!emailForm) return
  
  try {
    // 验证邮箱格式
    if (!emailFormData.email) {
      ElMessage.error('请输入邮箱地址')
      return
    }
    
    if (!isValidEmail(emailFormData.email)) {
      ElMessage.error('请输入正确的邮箱格式')
      return
    }
    
    loading.value = true
    
    // 模拟发送验证码（实际项目中调用后端API）
    await new Promise(resolve => setTimeout(resolve, 1000))
    
    ElMessage.success('验证码已发送到您的邮箱，请查收')
    step.value = 2
    startCountdown()
    
  } catch (error) {
    console.error('发送验证码失败:', error)
    ElMessage.error('发送验证码失败，请重试')
  } finally {
    loading.value = false
  }
}

// 重新发送验证码
async function resendCode() {
  if (countdown.value > 0) return
  
  try {
    loading.value = true
    
    // 模拟重新发送验证码
    await new Promise(resolve => setTimeout(resolve, 1000))
    
    ElMessage.success('验证码已重新发送')
    startCountdown()
    
  } catch (error) {
    console.error('重新发送验证码失败:', error)
    ElMessage.error('重新发送失败，请重试')
  } finally {
    loading.value = false
  }
}

// 重置密码
async function resetPassword() {
  try {
    // 简单验证
    if (!resetFormData.code) {
      ElMessage.error('请输入验证码')
      return
    }
    
    if (!resetFormData.newPassword) {
      ElMessage.error('请输入新密码')
      return
    }
    
    if (resetFormData.newPassword !== resetFormData.confirmPassword) {
      ElMessage.error('两次输入的密码不一致')
      return
    }
    
    if (resetFormData.newPassword.length < 6) {
      ElMessage.error('密码长度不能少于6位')
      return
    }
    
    loading.value = true
    
    // 模拟重置密码（实际项目中调用后端API）
    // 在实际项目中，这里会调用 authApi.resetPassword({
    //   email: emailFormData.email,
    //   code: resetFormData.code,
    //   newPassword: resetFormData.newPassword
    // })
    
    await new Promise(resolve => setTimeout(resolve, 1500))
    
    // 模拟验证码错误的情况（实际项目中根据后端返回判断）
    if (resetFormData.code !== '123456') {
      ElMessage.error('验证码错误，请重新输入')
      return
    }
    
    step.value = 3
    
  } catch (error) {
    console.error('重置密码失败:', error)
    ElMessage.error('重置密码失败，请重试')
  } finally {
    loading.value = false
  }
}

// 跳转到登录页面
function goToLogin() {
  router.push('/login')
}

// 开始倒计时
function startCountdown() {
  countdown.value = 60
  const timer = setInterval(() => {
    countdown.value--
    if (countdown.value <= 0) {
      clearInterval(timer)
    }
  }, 1000)
}

// 验证邮箱格式
function isValidEmail(email) {
  const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/
  return emailRegex.test(email)
}
</script>

<style scoped>
.forgot-password-page {
  min-height: calc(100vh - 200px);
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
  box-shadow: 0 0 20px rgba(0, 0, 0, 0.1);
  border-radius: 8px;
  overflow: hidden;
}

.auth-card {
  background-color: var(--white);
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

.code-input-group {
  display: flex;
  gap: 0.5rem;
}

.code-input-group .el-input {
  flex: 1;
}

.resend-btn {
  white-space: nowrap;
  min-width: 100px;
}

.success-step {
  text-align: center;
  padding: 2rem 0;
}

.success-icon {
  margin-bottom: 1.5rem;
}

.success-step h3 {
  font-size: 1.5rem;
  color: var(--primary-color);
  margin-bottom: 1rem;
}

.success-step p {
  color: var(--text-light);
  margin-bottom: 2rem;
}

.auth-footer {
  text-align: center;
  color: var(--text-light);
  margin-top: 2rem;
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
  
  .code-input-group {
    flex-direction: column;
  }
}
</style> 