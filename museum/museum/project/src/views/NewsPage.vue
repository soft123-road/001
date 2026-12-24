<template>
  <div class="news-page">
    <div class="container">
      <!-- 页面标题 -->
      <div class="page-header">
        <h1 class="page-title">最新动态</h1>
        <p class="page-subtitle">了解博物馆最新资讯和活动信息</p>
      </div>

      <!-- 新闻分类筛选 -->
      <div class="filters">
        <el-radio-group v-model="selectedCategory" @change="handleCategoryChange">
          <el-radio-button label="">全部</el-radio-button>
          <el-radio-button 
            v-for="category in categories" 
            :key="category" 
            :label="category"
          >
            {{ category }}
          </el-radio-button>
        </el-radio-group>
      </div>

      <!-- 新闻列表 -->
      <div class="news-list" v-loading="loading">
        <div class="news-grid">
          <div 
            v-for="news in newsList" 
            :key="news.id" 
            class="news-card"
            @click="navigateToNewsDetail(news.id)"
          >
            <div class="news-image">
              <img :src="news.image" :alt="news.title" />
            </div>
            <div class="news-content">
              <div class="news-category">{{ news.category }}</div>
              <h3 class="news-title">{{ news.title }}</h3>
              <p class="news-summary">{{ news.summary }}</p>
              <div class="news-meta">
                <span class="news-date">{{ formatDate(news.date) }}</span>
              </div>
            </div>
          </div>
        </div>

        <!-- 空状态 -->
        <div v-if="!loading && newsList.length === 0" class="empty-state">
          <el-empty description="暂无新闻">
            <el-button type="primary" @click="loadNews">刷新</el-button>
          </el-empty>
        </div>

        <!-- 分页 -->
        <div class="pagination" v-if="total > 0">
          <el-pagination
            :current-page="currentPage"
            :page-size="pageSize"
            :page-sizes="[6, 12, 18, 24]"
            :total="total"
            layout="total, sizes, prev, pager, next, jumper"
            @size-change="handleSizeChange"
            @current-change="handleCurrentChange"
          />
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { newsApi } from '@/api/news'
import { ElMessage } from 'element-plus'

const router = useRouter()

const newsList = ref([])
const categories = ref([])
const selectedCategory = ref('')
const loading = ref(false)

const currentPage = ref(1)
const pageSize = ref(12)
const total = ref(0)

// 加载新闻列表
async function loadNews() {
  loading.value = true
  try {
    const params = {
      page: currentPage.value,
      size: pageSize.value
    }
    
    if (selectedCategory.value) {
      params.category = selectedCategory.value
    }

    const response = await newsApi.getNews(params)
    
    if (response && response.success) {
      newsList.value = response.data.records || response.data
      total.value = response.data.total || 0
    } else {
      console.error('获取新闻列表失败:', response)
      ElMessage.error('获取新闻列表失败')
    }
  } catch (error) {
    console.error('获取新闻列表失败:', error)
    ElMessage.error('获取新闻列表失败，请稍后重试')
  } finally {
    loading.value = false
  }
}

// 加载新闻分类
async function loadCategories() {
  try {
    const response = await newsApi.getNewsCategories()
    if (response && response.success) {
      categories.value = response.data || []
    }
  } catch (error) {
    console.error('获取新闻分类失败:', error)
  }
}

// 分类变化处理
function handleCategoryChange() {
  currentPage.value = 1
  loadNews()
}

// 页面大小变化处理
function handleSizeChange() {
  currentPage.value = 1
  loadNews()
}

// 当前页变化处理
function handleCurrentChange() {
  loadNews()
}

// 跳转到新闻详情
function navigateToNewsDetail(id) {
  router.push(`/news/${id}`)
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

onMounted(() => {
  loadNews()
  loadCategories()
})
</script>

<style scoped>
.news-page {
  min-height: 100vh;
  background-color: var(--background-color);
  padding: 2rem 0;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 1rem;
}

.page-header {
  text-align: center;
  margin-bottom: 3rem;
}

.page-title {
  font-size: 2.5rem;
  font-weight: 600;
  color: var(--text-color);
  margin-bottom: 1rem;
}

.page-subtitle {
  font-size: 1.2rem;
  color: var(--text-light);
  margin: 0;
}

.filters {
  display: flex;
  justify-content: center;
  margin-bottom: 2rem;
}

.news-list {
  min-height: 400px;
}

.news-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(350px, 1fr));
  gap: 2rem;
  margin-bottom: 3rem;
}

.news-card {
  background-color: var(--white);
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s, box-shadow 0.3s;
  cursor: pointer;
}

.news-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 5px 20px rgba(0, 0, 0, 0.15);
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
  font-weight: 600;
  color: var(--text-color);
  margin-bottom: 0.8rem;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
  line-height: 1.4;
}

.news-summary {
  color: var(--text-light);
  margin-bottom: 1rem;
  display: -webkit-box;
  -webkit-line-clamp: 3;
  -webkit-box-orient: vertical;
  overflow: hidden;
  line-height: 1.5;
}

.news-meta {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.news-date {
  font-size: 0.9rem;
  color: var(--text-light);
}

.empty-state {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 300px;
}

.pagination {
  display: flex;
  justify-content: center;
  margin-top: 2rem;
}

@media (max-width: 992px) {
  .news-grid {
    grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
    gap: 1.5rem;
  }
}

@media (max-width: 768px) {
  .page-title {
    font-size: 2rem;
  }
  
  .news-grid {
    grid-template-columns: 1fr;
    gap: 1rem;
  }
  
  .filters {
    overflow-x: auto;
    padding-bottom: 0.5rem;
  }
}
</style> 