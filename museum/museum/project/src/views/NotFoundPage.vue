<template>
  <div class="not-found-page">
    <div class="not-found-content">
      <h1 class="error-code">404</h1>
      <h2 class="error-title">页面未找到</h2>
      <p class="error-message">很抱歉，您访问的页面不存在或已被移除。</p>
      <div class="not-found-actions">
        <el-button type="primary" @click="goHome">返回首页</el-button>
        <el-button @click="goBack">返回上一页</el-button>
      </div>
    </div>
    <div class="not-found-image">
      <img src="https://pic1.zhimg.com/80/v2-033bf1ecbfd8baa8144bb5c1d5373db9_720w.webp" alt="404 Not Found" />
    </div>
  </div>
</template>

<script setup>
import { useRouter } from 'vue-router'

const router = useRouter()

function goHome() {
  router.push('/')
}

function goBack() {
  router.go(-1)
}
</script>

<style scoped>
.not-found-page {
  min-height: calc(100vh - 200px);
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 2rem;
  gap: 3rem;
}

.not-found-content {
  max-width: 500px;
  text-align: center;
}

.error-code {
  font-size: 6rem;
  font-weight: 700;
  color: var(--primary-color);
  margin: 0;
  line-height: 1;
}

.error-title {
  font-size: 2rem;
  margin: 1rem 0;
  color: var(--text-color);
}

.error-message {
  font-size: 1.1rem;
  color: var(--text-light);
  margin-bottom: 2rem;
}

.not-found-actions {
  display: flex;
  gap: 1rem;
  justify-content: center;
}

.not-found-image {
  max-width: 400px;
}

.not-found-image img {
  width: 100%;
  height: auto;
}

@media (max-width: 768px) {
  .not-found-page {
    flex-direction: column;
    text-align: center;
  }
  
  .error-code {
    font-size: 4rem;
  }
  
  .error-title {
    font-size: 1.5rem;
  }
  
  .not-found-image {
    max-width: 300px;
    order: -1;
  }
}
</style>