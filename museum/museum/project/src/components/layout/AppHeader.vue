<template>
  <header class="app-header">
    <div class="top-header">
      <div class="container">
        <div class="logo-container">
          <router-link to="/" class="logo">
            <img src="@/assets/images/logo.png" alt="中国国家博物馆" />
          </router-link>
        </div>
        <div class="nav-actions">
          <div class="language-switch">
            <el-switch
              v-model="isChineseActive"
              active-text="中文"
              inactive-text="EN"
              :disabled="true"
            />
          </div>
          <div class="search-box">
            <el-input
              v-model="searchKeyword"
              placeholder="搜索"
              prefix-icon="Search"
              @keyup.enter="handleSearch"
            />
          </div>
          <div class="user-actions">
            <template v-if="userStore.isLoggedIn">
              <el-dropdown @command="handleCommand">
                <span class="user-info">
                  <el-avatar :size="30" :src="userStore.user?.avatar" />
                  <span class="username">{{ userStore.user?.name }}</span>
                </span>
                <template #dropdown>
                  <el-dropdown-menu>
                    <el-dropdown-item command="profile">个人中心</el-dropdown-item>
                    <el-dropdown-item command="logout">退出登录</el-dropdown-item>
                  </el-dropdown-menu>
                </template>
              </el-dropdown>
            </template>
            <template v-else>
              <router-link to="/login" class="login-btn">登录</router-link>
              <span class="divider">|</span>
              <router-link to="/register" class="register-btn">注册</router-link>
            </template>
          </div>
        </div>
      </div>
    </div>
    <div class="main-nav">
      <div class="container">
        <el-menu
          :default-active="activeIndex"
          mode="horizontal"
          router
          background-color="var(--primary-color)"
          text-color="var(--white)"
          active-text-color="var(--secondary-color)"
        >
          <el-menu-item index="/" route="/">首页</el-menu-item>
          <el-menu-item index="/exhibitions" route="/exhibitions">展览</el-menu-item>
          <el-menu-item index="/collections" route="/collections">馆藏精品</el-menu-item>
          <el-menu-item index="/conservation" route="/conservation">保护修复</el-menu-item>
          <el-menu-item index="/about" route="/about">关于我们</el-menu-item>
        </el-menu>
      </div>
    </div>
  </header>
</template>

<script setup>
import { ref, computed, onMounted, watch } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import { useUserStore } from '@/stores/user'

const router = useRouter()
const route = useRoute()
const userStore = useUserStore()

const isChineseActive = ref(true)
const searchKeyword = ref('')
const activeIndex = computed(() => route.path)

function handleSearch() {
  if (searchKeyword.value.trim()) {
    router.push({
      path: '/search',
      query: { q: searchKeyword.value }
    })
    searchKeyword.value = ''
  }
}

function handleCommand(command) {
  if (command === 'logout') {
    userStore.logout()
    ElMessage({
      message: '已成功退出登录',
      type: 'success'
    })
    // 跳转到登录页面，这样用户可以看到"记住我"功能
    router.push('/login')
  } else if (command === 'profile') {
    router.push('/user')
  }
}

// 监听路由变化以更新激活的导航项
watch(
  () => route.path,
  (newPath) => {
    activeIndex.value = newPath
  }
)

onMounted(() => {
  activeIndex.value = route.path
})
</script>

<style scoped>
.app-header {
  position: sticky;
  top: 0;
  z-index: 100;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.top-header {
  background-color: var(--white);
  padding: 1rem 0;
}

.top-header .container {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.logo-container {
  flex: 1;
}

.logo img {
  height: 60px;
  max-width: 100%;
}

.nav-actions {
  display: flex;
  align-items: center;
  gap: 1.5rem;
}

.search-box {
  width: 200px;
}

.user-actions {
  display: flex;
  align-items: center;
}

.login-btn,
.register-btn {
  color: var(--primary-color);
  font-weight: 500;
}

.login-btn:hover,
.register-btn:hover {
  color: var(--hover-color);
}

.divider {
  margin: 0 0.5rem;
  color: var(--text-light);
}

.user-info {
  display: flex;
  align-items: center;
  gap: 0.5rem;
  cursor: pointer;
}

.username {
  color: var(--primary-color);
  font-weight: 500;
}

.main-nav {
  background-color: var(--primary-color);
}

.main-nav .container {
  display: flex;
}

:deep(.el-menu--horizontal) {
  border-bottom: none;
  width: 100%;
}

:deep(.el-menu-item) {
  font-size: 1.1rem;
  height: 50px;
  line-height: 50px;
}

@media (max-width: 768px) {
  .top-header .container {
    flex-direction: column;
    gap: 1rem;
  }
  
  .nav-actions {
    width: 100%;
    justify-content: space-between;
  }
  
  .search-box {
    width: 150px;
  }
}
</style>