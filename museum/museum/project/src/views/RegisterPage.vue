<template>
  <div class="register-page">
    <div class="auth-container">
      <div class="auth-card">
        <div class="auth-header">
          <h2>注册</h2>
          <p>创建您的中国国家博物馆账号</p>
        </div>
        
        <el-form 
          ref="registerForm"
          :model="formData"
          :rules="registerRules"
          label-position="top"
          @submit.prevent="handleRegister"
        >
          <el-form-item label="姓名" prop="name">
            <el-input 
              v-model="formData.name"
              placeholder="请输入您的姓名" 
              prefix-icon="User"
            />
          </el-form-item>
          
          <el-form-item label="用户名" prop="username">
            <el-input 
              v-model="formData.username"
              placeholder="请设置用户名" 
              prefix-icon="UserFilled"
            />
          </el-form-item>
          
          <el-form-item label="邮箱" prop="email">
            <el-input 
              v-model="formData.email"
              type="email" 
              placeholder="请输入邮箱" 
              prefix-icon="Message"
            />
          </el-form-item>
          
          <el-form-item label="密码" prop="password">
            <el-input 
              v-model="formData.password"
              type="password" 
              placeholder="请设置密码" 
              prefix-icon="Lock"
              show-password
            />
          </el-form-item>
          
          <el-form-item label="确认密码" prop="confirmPassword">
            <el-input 
              v-model="formData.confirmPassword"
              type="password" 
              placeholder="请确认密码" 
              prefix-icon="Lock"
              show-password
            />
          </el-form-item>
          
          <el-form-item prop="agreement">
            <el-checkbox v-model="formData.agreement">
              我已阅读并同意<el-link type="primary" :underline="false">《用户协议》</el-link>和<el-link type="primary" :underline="false">《隐私政策》</el-link>
            </el-checkbox>
          </el-form-item>
          
          <el-button 
            type="primary" 
            class="auth-button" 
            :loading="loading"
            @click="handleRegister"
          >
            注册
          </el-button>
        </el-form>
        
        <div class="auth-footer">
          <p>已有账号？<router-link to="/login">立即登录</router-link></p>
        </div>
      </div>
      
      <div class="auth-image">
        <img src="/images/register.png" alt="中国国家博物馆" />
        <div class="image-overlay"></div>
        <div class="image-text">
          <h2>加入我们</h2>
          <p>注册后获取更多专属服务与体验</p>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { User, UserFilled, Message, Lock } from '@element-plus/icons-vue'
import { useUserStore } from '@/stores/user'

const router = useRouter()
const userStore = useUserStore()
const registerForm = ref(null)

const formData = reactive({
  name: '',
  username: '',
  email: '',
  password: '',
  confirmPassword: '',
  agreement: false
})

const validatePass = (rule, value, callback) => {
  if (value === '') {
    callback(new Error('请输入密码'))
  } else {
    if (formData.confirmPassword !== '') {
      if (!registerForm.value) return
      registerForm.value.validateField('confirmPassword')
    }
    callback()
  }
}

const validatePass2 = (rule, value, callback) => {
  if (value === '') {
    callback(new Error('请再次输入密码'))
  } else if (value !== formData.password) {
    callback(new Error('两次输入密码不一致'))
  } else {
    callback()
  }
}

const validateAgreement = (rule, value, callback) => {
  if (!value) {
    callback(new Error('请阅读并同意用户协议和隐私政策'))
  } else {
    callback()
  }
}

const registerRules = {
  name: [
    { required: true, message: '请输入您的姓名', trigger: 'blur' },
    { min: 2, max: 20, message: '姓名长度应为2-20个字符', trigger: 'blur' }
  ],
  username: [
    { required: true, message: '请设置用户名', trigger: 'blur' },
    { min: 3, max: 20, message: '用户名长度应为3-20个字符', trigger: 'blur' }
  ],
  email: [
    { required: true, message: '请输入邮箱', trigger: 'blur' },
    { type: 'email', message: '请输入正确的邮箱格式', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请设置密码', trigger: 'blur' },
    { min: 6, max: 20, message: '密码长度应为6-20个字符', trigger: 'blur' },
    { validator: validatePass, trigger: 'blur' }
  ],
  confirmPassword: [
    { required: true, message: '请确认密码', trigger: 'blur' },
    { validator: validatePass2, trigger: 'blur' }
  ],
  agreement: [
    { validator: validateAgreement, trigger: 'change' }
  ]
}

const loading = ref(false)

async function handleRegister() {
  if (!registerForm.value) return
  
  try {
    await registerForm.value.validate()
    loading.value = true
    
    const userData = {
      username: formData.username,
      password: formData.password,
      name: formData.name,
      email: formData.email
    }
    
    const result = await userStore.register(userData)
    
    if (result.success) {
      ElMessage.success('注册成功')
      router.push('/')
    } else {
      ElMessage.error(result.message)
    }
  } catch (error) {
    console.error('注册失败:', error)
    ElMessage.error('注册失败，请重试')
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.register-page {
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

.auth-footer {
  text-align: center;
  color: var(--text-light);
  margin-top: 1.5rem;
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