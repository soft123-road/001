<template>
  <div class="app-container">
    <!-- 管理员页面、登录页面、注册页面不显示用户端的头部和底部 -->
    <template v-if="!shouldHideHeaderFooter">
      <AppHeader />
    </template>
    
    <main class="main-content" :class="{ 'admin-content': isAdminRoute, 'auth-content': shouldHideHeaderFooter && !isAdminRoute }">
      <router-view v-slot="{ Component }">
        <transition name="fade" mode="out-in">
          <component :is="Component" />
        </transition>
      </router-view>
    </main>
    
    <template v-if="!shouldHideHeaderFooter">
      <AppFooter />
    </template>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute } from 'vue-router'
import AppHeader from '@/components/layout/AppHeader.vue'
import AppFooter from '@/components/layout/AppFooter.vue'

const route = useRoute()

// 判断是否为管理员路由或认证页面路由
const isAdminRoute = computed(() => {
  return route.path.startsWith('/admin')
})

// 判断是否需要隐藏导航栏和页脚（管理员页面、登录页面、注册页面）
const shouldHideHeaderFooter = computed(() => {
  return route.path.startsWith('/admin') || 
         route.path === '/login' || 
         route.path === '/register'
})
</script>

<style>
.app-container {
  display: flex;
  flex-direction: column;
  min-height: 100vh;
}

.main-content {
  flex: 1;
}

.admin-content {
  flex: none;
  min-height: 100vh;
}

.auth-content {
  flex: none;
  min-height: 100vh;
  background-image: url('/images/login.png');
  background-size: cover;
  background-position: center;
  background-attachment: fixed;
}

.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.3s ease;
}

.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}
</style>