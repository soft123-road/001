<template>
  <section class="latest-news">
    <div class="container">
      <div class="section-header">
        <h2 class="section-title">最新动态</h2>
        <el-button type="primary" @click="navigateToNewsList" plain>
          查看更多
          <el-icon class="el-icon--right"><ArrowRight /></el-icon>
        </el-button>
      </div>
      
      <div class="news-grid">
        <div 
          v-for="item in latestNews" 
          :key="item.id" 
          class="news-card"
          @click="navigateToNews(item.id)"
        >
          <div class="news-image">
            <img :src="item.image" :alt="item.title" />
          </div>
          <div class="news-content">
            <div class="news-category">{{ item.category }}</div>
            <h3 class="news-title">{{ item.title }}</h3>
            <p class="news-summary">{{ item.summary }}</p>
            <div class="news-date">{{ formatDate(item.date) }}</div>
          </div>
        </div>
      </div>
    </div>
  </section>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useNewsStore } from '@/stores/news'
import { ArrowRight } from '@element-plus/icons-vue'

const router = useRouter()
const newsStore = useNewsStore()
const latestNews = ref([])
const loading = ref(false)

// 获取最新新闻
async function loadLatestNews() {
  loading.value = true
  try {
    const data = await newsStore.getLatestNews(3)
    if (data && Array.isArray(data)) {
      latestNews.value = data
    } else {
      console.warn('最新新闻数据格式异常:', data)
      latestNews.value = []
    }
  } catch (error) {
    console.error('获取最新新闻失败:', error)
    latestNews.value = []
  } finally {
    loading.value = false
  }
}

function navigateToNews(id) {
  router.push(`/news/${id}`)
}

function navigateToNewsList() {
  router.push('/news')
}

function formatDate(dateString) {
  const date = new Date(dateString)
  return date.toLocaleDateString('zh-CN', {
    year: 'numeric',
    month: 'long',
    day: 'numeric'
  })
}

onMounted(() => {
  loadLatestNews()
})
</script>

<style scoped>
.latest-news {
  padding: 3rem 0;
  background-color: var(--background-color);
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 2rem;
}

.section-title {
  margin: 0;
}

.news-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 2rem;
  margin-top: 2rem;
}

.news-card {
  background-color: var(--white);
  border-radius: 4px;
  overflow: hidden;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s, box-shadow 0.3s;
  cursor: pointer;
}

.news-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.15);
}

.news-image {
  height: 200px;
  overflow: hidden;
}

.news-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.5s;
}

.news-card:hover .news-image img {
  transform: scale(1.05);
}

.news-content {
  padding: 1.5rem;
}

.news-category {
  display: inline-block;
  padding: 0.3rem 0.8rem;
  background-color: var(--primary-color);
  color: var(--white);
  font-size: 0.8rem;
  border-radius: 20px;
  margin-bottom: 0.8rem;
}

.news-title {
  font-size: 1.2rem;
  margin-bottom: 0.8rem;
  color: var(--text-color);
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.news-summary {
  color: var(--text-light);
  margin-bottom: 1rem;
  display: -webkit-box;
  -webkit-line-clamp: 3;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.news-date {
  font-size: 0.9rem;
  color: var(--text-light);
}

@media (max-width: 992px) {
  .news-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 576px) {
  .section-header {
    flex-direction: column;
    gap: 1rem;
    text-align: center;
  }
  
  .news-grid {
    grid-template-columns: 1fr;
  }
}
</style>