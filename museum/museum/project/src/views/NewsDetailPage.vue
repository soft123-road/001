<template>
  <div class="news-detail-page">
    <!-- 加载状态 -->
    <div v-if="loading" class="loading-container">
      <el-skeleton :rows="8" animated />
    </div>

    <!-- 新闻详情 -->
    <div v-else-if="newsDetail" class="news-detail">
      <div class="container">
        <!-- 面包屑导航 -->
        <el-breadcrumb class="breadcrumb" separator="/">
          <el-breadcrumb-item><router-link to="/">首页</router-link></el-breadcrumb-item>
          <el-breadcrumb-item>最新动态</el-breadcrumb-item>
          <el-breadcrumb-item class="current">{{ newsDetail.title }}</el-breadcrumb-item>
        </el-breadcrumb>

        <!-- 新闻内容 -->
        <article class="news-content">
          <!-- 新闻头部 -->
          <header class="news-header">
            <div class="news-category">{{ newsDetail.category }}</div>
            <h1 class="news-title">{{ newsDetail.title }}</h1>
            <div class="news-meta">
              <span class="news-date">
                <el-icon><Clock /></el-icon>
                {{ formatDate(newsDetail.date) }}
              </span>
            </div>
          </header>

          <!-- 新闻图片 -->
          <div class="news-image-container" v-if="newsDetail.image">
            <img :src="newsDetail.image" :alt="newsDetail.title" class="news-image" />
          </div>

          <!-- 新闻摘要 -->
          <div class="news-summary" v-if="newsDetail.summary">
            <p>{{ newsDetail.summary }}</p>
          </div>

          <!-- 新闻正文 -->
          <div class="news-body" v-html="formatContent(newsDetail.content)"></div>
        </article>

        <!-- 操作按钮 -->
        <div class="actions">
          <el-button @click="goBack" type="primary">
            <el-icon><ArrowLeft /></el-icon>
            返回
          </el-button>
          <el-button @click="shareNews">
            <el-icon><Share /></el-icon>
            分享
          </el-button>
        </div>
      </div>
    </div>

    <!-- 错误状态 -->
    <div v-else class="error-container">
      <el-result icon="error" title="新闻不存在" sub-title="抱歉，您访问的新闻不存在或已被移除。">
        <template #extra>
          <el-button type="primary" @click="goBack">返回首页</el-button>
        </template>
      </el-result>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { newsApi } from '@/api/news'
import { ElMessage } from 'element-plus'
import { Clock, ArrowLeft, Share } from '@element-plus/icons-vue'

const route = useRoute()
const router = useRouter()

const newsDetail = ref(null)
const loading = ref(true)

// 获取新闻详情
async function loadNewsDetail() {
  const newsId = route.params.id
  if (!newsId) {
    loading.value = false
    return
  }

  try {
    loading.value = true
    const response = await newsApi.getNewsById(newsId)
    
    if (response && response.success) {
      newsDetail.value = response.data
      // 更新页面标题
      document.title = `${response.data.title} - 中国国家博物馆`
    } else {
      console.error('获取新闻详情失败:', response)
      ElMessage.error('获取新闻详情失败')
    }
  } catch (error) {
    console.error('获取新闻详情失败:', error)
    ElMessage.error('获取新闻详情失败，请稍后重试')
  } finally {
    loading.value = false
  }
}

// 返回上一页
function goBack() {
  router.go(-1)
}

// 分享新闻
function shareNews() {
  if (navigator.share && newsDetail.value) {
    navigator.share({
      title: newsDetail.value.title,
      text: newsDetail.value.summary,
      url: window.location.href
    }).catch(err => console.log('分享失败:', err))
  } else {
    // 复制链接到剪贴板
    navigator.clipboard.writeText(window.location.href).then(() => {
      ElMessage.success('链接已复制到剪贴板')
    }).catch(() => {
      ElMessage.error('复制失败，请手动复制链接')
    })
  }
}

// 格式化日期
function formatDate(dateString) {
  const date = new Date(dateString)
  return date.toLocaleDateString('zh-CN', {
    year: 'numeric',
    month: 'long',
    day: 'numeric'
  })
}

// 格式化新闻内容
function formatContent(content) {
  if (!content) return ''
  
  // 简单的HTML格式化，将换行符转换为<p>标签
  return content
    .split('\n\n')
    .map(paragraph => paragraph.trim())
    .filter(paragraph => paragraph.length > 0)
    .map(paragraph => `<p>${paragraph}</p>`)
    .join('')
}

onMounted(() => {
  loadNewsDetail()
})
</script>

<style scoped>
.news-detail-page {
  min-height: 100vh;
  background-color: var(--background-color);
  padding: 2rem 0;
}

.loading-container {
  max-width: 800px;
  margin: 0 auto;
  padding: 0 1rem;
}

.container {
  max-width: 800px;
  margin: 0 auto;
  padding: 0 1rem;
}

.breadcrumb {
  margin-bottom: 2rem;
}

.breadcrumb .current {
  color: var(--text-light);
}

.news-content {
  background-color: var(--white);
  padding: 2rem;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  margin-bottom: 2rem;
}

.news-header {
  border-bottom: 1px solid var(--border-color);
  padding-bottom: 1.5rem;
  margin-bottom: 2rem;
}

.news-category {
  display: inline-block;
  padding: 0.4rem 1rem;
  background-color: var(--primary-color);
  color: var(--white);
  font-size: 0.9rem;
  border-radius: 20px;
  margin-bottom: 1rem;
}

.news-title {
  font-size: 2rem;
  font-weight: 600;
  color: var(--text-color);
  margin-bottom: 1rem;
  line-height: 1.3;
}

.news-meta {
  display: flex;
  align-items: center;
  gap: 1rem;
  color: var(--text-light);
  font-size: 0.95rem;
}

.news-date {
  display: flex;
  align-items: center;
  gap: 0.5rem;
}

.news-image-container {
  margin-bottom: 2rem;
  text-align: center;
}

.news-image {
  max-width: 100%;
  height: auto;
  border-radius: 8px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.news-summary {
  background-color: var(--background-color);
  padding: 1.5rem;
  border-radius: 6px;
  margin-bottom: 2rem;
  font-size: 1.1rem;
  line-height: 1.6;
  color: var(--text-color);
  font-style: italic;
}

.news-body {
  font-size: 1rem;
  line-height: 1.8;
  color: var(--text-color);
}

.news-body :deep(p) {
  margin-bottom: 1.5rem;
}

.news-body :deep(p:last-child) {
  margin-bottom: 0;
}

.actions {
  display: flex;
  gap: 1rem;
  justify-content: center;
}

.error-container {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 50vh;
}

@media (max-width: 768px) {
  .container {
    padding: 0 0.5rem;
  }

  .news-content {
    padding: 1.5rem;
  }

  .news-title {
    font-size: 1.5rem;
  }

  .actions {
    flex-direction: column;
    align-items: center;
  }
}
</style> 