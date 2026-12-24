<template>
  <div class="exhibition-detail" v-if="exhibition">
    <div class="page-banner" :style="{ backgroundImage: `url(${exhibition.image})` }">
      <div class="overlay"></div>
      <div class="container">
        <div class="exhibition-status" :class="{ 'active': exhibition.isActive }">
          {{ exhibition.isActive ? '正在展出' : '已结束' }}
        </div>
        <h1>{{ exhibition.title }}</h1>
        <p>{{ exhibition.subtitle }}</p>
      </div>
    </div>
    
    <div class="container">
      <div class="breadcrumb">
        <el-breadcrumb separator="/">
          <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
          <el-breadcrumb-item :to="{ path: '/exhibitions' }">展览</el-breadcrumb-item>
          <el-breadcrumb-item>{{ exhibition.title }}</el-breadcrumb-item>
        </el-breadcrumb>
      </div>
      
      <div class="exhibition-content">
        <div class="exhibition-main">
          <div class="exhibition-info">
            <div class="info-item">
              <el-icon><Calendar /></el-icon>
              <span>{{ formatDateRange(exhibition.startDate, exhibition.endDate) }}</span>
            </div>
            <div class="info-item">
              <el-icon><Location /></el-icon>
              <span>{{ exhibition.location }}</span>
            </div>
            <div class="info-item">
              <el-icon><Clock /></el-icon>
              <span>开放时间：9:00 - 17:00（16:00停止入场）</span>
            </div>
            <div class="info-item">
              <el-icon><Ticket /></el-icon>
              <span>免费参观（需提前预约）</span>
            </div>
          </div>
          
          <div class="exhibition-description">
            <h2>展览简介</h2>
            <div class="description-content">
              {{ exhibition.description }}
            </div>
            
            <h2>展览亮点</h2>
            <ul class="highlights-list">
              <li v-for="(highlight, index) in exhibition.highlights" :key="index">
                {{ highlight }}
              </li>
            </ul>
          </div>
          
          <div class="exhibition-gallery">
            <h2>展览图片</h2>
            <el-carousel :interval="4000" type="card" height="300px">
              <el-carousel-item>
                <img :src="exhibition.image" :alt="exhibition.title" />
              </el-carousel-item>
              <!-- 实际应用中会有多张图片 -->
              <el-carousel-item>
                <img src="https://ts1.tc.mm.bing.net/th/id/R-C.62f9f0e090716312ffa803130b3598a2?rik=Nkl%2fBRdA%2fRDr8Q&riu=http%3a%2f%2fn.sinaimg.cn%2fsinakd2021430s%2f120%2fw1440h1080%2f20210430%2fd764-kpptear6143371.jpg&ehk=wnB7cM%2fBeErIqrSMaNMTwbpxDkBiLWM1baymRFt5EW0%3d&risl=&pid=ImgRaw&r=0" :alt="exhibition.title" />
              </el-carousel-item>
              <el-carousel-item>
                <img src="https://ts1.tc.mm.bing.net/th/id/R-C.e1af9d814c7cf315fab57749cecd7854?rik=hgDomLOEexf8Qg&riu=http%3a%2f%2fn.sinaimg.cn%2fsinacn10104%2f0%2fw1500h900%2f20190727%2f3ca5-iakuryw6375290.jpg&ehk=PEPGOznbkhY%2b9L7IWzZq4nGaQqZJcrCpyJ5uuDy%2flMk%3d&risl=&pid=ImgRaw&r=0" :alt="exhibition.title" />
              </el-carousel-item>
            </el-carousel>
          </div>
        </div>
        
        <div class="exhibition-sidebar">
          <div class="action-card">
            <h3>参观预约</h3>
            <p>请提前预约参观时间</p>
            
            <div v-if="!exhibition.isActive" class="exhibition-ended">
              <p class="ended-tip">该展览已结束，无法预约</p>
              <el-button type="info" class="full-width-btn" disabled>展览已结束</el-button>
            </div>
            <div v-else-if="userStore.isLoggedIn">
              <el-form :model="reservationForm" label-position="top">
                <el-form-item label="预约日期">
                  <el-date-picker
                    v-model="reservationForm.date"
                    type="date"
                    placeholder="选择日期"
                    :disabled-date="disabledDate"
                    style="width: 100%"
                  />
                </el-form-item>
                <el-form-item label="参观人数">
                  <el-input-number
                    v-model="reservationForm.visitors"
                    :min="1"
                    :max="10"
                    style="width: 100%"
                  />
                </el-form-item>
                <el-button 
                  type="primary" 
                  class="full-width-btn" 
                  @click="handleReservation"
                  :loading="reservationLoading"
                  :disabled="!reservationForm.date"
                >
                  立即预约
                </el-button>
              </el-form>
            </div>
            <div v-else>
              <p class="login-tip">请登录后进行预约</p>
              <el-button type="primary" class="full-width-btn" @click="goToLogin">登录</el-button>
            </div>
          </div>
          
          <div class="share-card">
            <h3>收藏展览</h3>
            <div class="action-buttons">
              <el-button 
                :type="isFavorite ? 'danger' : 'primary'" 
                @click="handleToggleFavorite"
              >
                <el-icon><Star /></el-icon>
                {{ isFavorite ? '取消收藏' : '收藏展览' }}
              </el-button>
              <el-button>
                <el-icon><Share /></el-icon>
                分享
              </el-button>
            </div>
          </div>
          
          <div class="related-card">
            <h3>相关展览</h3>
            <div class="related-list">
              <div 
                v-for="item in relatedExhibitions" 
                :key="item.id" 
                class="related-item"
                @click="navigateToExhibition(item.id)"
              >
                <div class="related-image">
                  <img :src="item.image" :alt="item.title" />
                </div>
                <div class="related-info">
                  <div class="related-title">{{ item.title }}</div>
                  <div class="related-date">{{ formatDateRange(item.startDate, item.endDate) }}</div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
    
    <!-- 预约成功对话框 -->
    <el-dialog
      v-model="reservationSuccessDialog"
      title="预约成功"
      width="400px"
      center
    >
      <div class="reservation-success">
        <el-icon class="success-icon" color="#67C23A" :size="60"><CircleCheckFilled /></el-icon>
        <h3>您已成功预约展览</h3>
        <p>展览：{{ exhibition.title }}</p>
        <p>日期：{{ formatDate(reservationForm.date) }}</p>
        <p>人数：{{ reservationForm.visitors }} 人</p>
      </div>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="goToUserReservations">查看我的预约</el-button>
          <el-button type="primary" @click="reservationSuccessDialog = false">确定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
  
  <div v-else class="loading-container">
    <el-skeleton :rows="10" animated />
  </div>
</template>

<script setup>
import { ref, computed, onMounted, reactive } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { Calendar, Location, Clock, Ticket, Share, Star, CircleCheckFilled } from '@element-plus/icons-vue'
import { useExhibitionsStore } from '@/stores/exhibitions'
import { useUserStore } from '@/stores/user'
import { ElMessage } from 'element-plus'

const router = useRoute()
const navigation = useRouter()
const exhibitionsStore = useExhibitionsStore()
const userStore = useUserStore()

const exhibition = ref(null)
const reservationLoading = ref(false)
const reservationSuccessDialog = ref(false)

const reservationForm = reactive({
  date: '',
  visitors: 1
})

const relatedExhibitions = computed(() => {
  if (!exhibition.value) return []
  
  // Get exhibitions of the same type (permanent/temporary), excluding the current one
  const isPermanent = exhibition.value.endDate === '长期'
  return exhibitionsStore.exhibitions
    .filter(item => 
      (item.endDate === '长期') === isPermanent && 
      item.id !== exhibition.value.id
    )
    .slice(0, 3)
})

const isFavorite = computed(() => {
  if (!exhibition.value || !userStore.isLoggedIn) return false
  return userStore.isExhibitionFavorite(exhibition.value.id)
})

function formatDateRange(startDate, endDate) {
  if (endDate === '长期') {
    return '常设展览'
  }
  
  const formatDate = (dateString) => {
    const date = new Date(dateString)
    return date.toLocaleDateString('zh-CN', {
      year: 'numeric',
      month: 'numeric',
      day: 'numeric'
    })
  }
  
  return `${formatDate(startDate)} - ${formatDate(endDate)}`
}

function formatDate(date) {
  if (!date) return ''
  const d = new Date(date)
  return d.toLocaleDateString('zh-CN', {
    year: 'numeric',
    month: 'numeric',
    day: 'numeric'
  })
}

function navigateToExhibition(id) {
  navigation.push(`/exhibition/${id}`)
}

function disabledDate(time) {
  // 禁用今天之前的日期和一个月后的日期
  const today = new Date()
  today.setHours(0, 0, 0, 0)
  const oneMonthLater = new Date()
  oneMonthLater.setMonth(oneMonthLater.getMonth() + 1)
  
  return time.getTime() < today.getTime() || time.getTime() > oneMonthLater.getTime()
}

async function handleReservation() {
  if (!reservationForm.date) {
    ElMessage.warning('请选择预约日期')
    return
  }
  
  reservationLoading.value = true
  
  try {
    const result = await userStore.reserveExhibition(
      exhibition.value,
      reservationForm.date.toISOString().split('T')[0],
      reservationForm.visitors
    )
    
    reservationLoading.value = false
    
    if (result.success) {
      reservationSuccessDialog.value = true
    } else {
      ElMessage.error(result.message)
    }
  } catch (error) {
    reservationLoading.value = false
    console.error('预约失败:', error)
    ElMessage.error('预约失败，请重试')
  }
}

async function handleToggleFavorite() {
  if (!userStore.isLoggedIn) {
    ElMessage.warning('请先登录')
    navigation.push('/login')
    return
  }
  
  try {
    const result = await userStore.toggleExhibitionFavorite(exhibition.value)
    
    if (result.success) {
      ElMessage.success(result.message)
    } else {
      ElMessage.error(result.message)
    }
  } catch (error) {
    console.error('收藏操作失败:', error)
    ElMessage.error('操作失败，请重试')
  }
}

function goToLogin() {
  navigation.push({
    path: '/login',
    query: { redirect: router.fullPath }
  })
}

function goToUserReservations() {
  navigation.push({
    path: '/user',
    query: { tab: 'reservations' }
  })
  reservationSuccessDialog.value = false
}

onMounted(async () => {
  const id = parseInt(router.params.id)
  try {
    exhibition.value = await exhibitionsStore.fetchExhibitionById(id)
  } catch (error) {
    console.error('获取展览详情失败:', error)
  }
  
  // Scroll to top
  window.scrollTo(0, 0)
})
</script>

<style scoped>
.page-banner {
  height: 400px;
  background-size: cover;
  background-position: center;
  position: relative;
  display: flex;
  align-items: center;
}

.overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: rgba(0, 0, 0, 0.5);
}

.page-banner .container {
  position: relative;
  z-index: 10;
  color: white;
  text-align: center;
}

.exhibition-status {
  display: inline-block;
  padding: 0.4rem 1rem;
  background-color: rgba(0, 0, 0, 0.5);
  color: white;
  font-size: 0.9rem;
  border-radius: 20px;
  margin-bottom: 1rem;
}

.exhibition-status.active {
  background-color: var(--primary-color);
}

.page-banner h1 {
  font-size: 2.5rem;
  margin-bottom: 1rem;
}

.page-banner p {
  font-size: 1.5rem;
  max-width: 700px;
  margin: 0 auto;
}

.breadcrumb {
  margin: 1.5rem 0;
}

.exhibition-content {
  display: grid;
  grid-template-columns: 2fr 1fr;
  gap: 2rem;
  margin-bottom: 3rem;
}

.exhibition-info {
  background-color: var(--white);
  border-radius: 4px;
  padding: 1.5rem;
  margin-bottom: 2rem;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
}

.info-item {
  display: flex;
  align-items: center;
  gap: 0.8rem;
  margin-bottom: 1rem;
}

.info-item:last-child {
  margin-bottom: 0;
}

.exhibition-description h2 {
  font-size: 1.5rem;
  color: var(--primary-color);
  margin: 2rem 0 1rem;
}

.description-content {
  line-height: 1.8;
  color: var(--text-color);
  text-align: justify;
}

.highlights-list {
  padding-left: 1.5rem;
  line-height: 1.8;
}

.highlights-list li {
  margin-bottom: 0.5rem;
}

.exhibition-gallery {
  margin: 2rem 0;
}

.exhibition-gallery :deep(.el-carousel__item) {
  border-radius: 4px;
  overflow: hidden;
}

.exhibition-gallery :deep(.el-carousel__item img) {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.exhibition-sidebar {
  display: flex;
  flex-direction: column;
  gap: 1.5rem;
}

.action-card,
.share-card,
.related-card {
  background-color: var(--white);
  border-radius: 4px;
  padding: 1.5rem;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
}

.action-card h3,
.share-card h3,
.related-card h3 {
  font-size: 1.2rem;
  margin-bottom: 1rem;
  color: var(--primary-color);
}

.action-card p {
  margin-bottom: 1.5rem;
  color: var(--text-light);
}

.action-buttons {
  display: flex;
  gap: 0.5rem;
  margin-top: 1rem;
}

.full-width-btn {
  width: 100%;
  margin-top: 1rem;
}

.login-tip {
  margin-bottom: 1rem;
  font-size: 0.9rem;
  color: var(--text-light);
}

.exhibition-ended {
  text-align: center;
}

.ended-tip {
  margin-bottom: 1rem;
  font-size: 0.9rem;
  color: var(--text-light);
}

.reservation-success {
  display: flex;
  flex-direction: column;
  align-items: center;
  text-align: center;
  padding: 1rem 0;
}

.success-icon {
  margin-bottom: 1rem;
}

.reservation-success h3 {
  margin-bottom: 1rem;
  color: var(--primary-color);
}

.reservation-success p {
  margin: 0.3rem 0;
  color: var(--text-color);
}

.related-list {
  display: flex;
  flex-direction: column;
  gap: 1rem;
}

.related-item {
  display: flex;
  gap: 1rem;
  cursor: pointer;
  transition: transform 0.3s;
}

.related-item:hover {
  transform: translateY(-3px);
}

.related-image {
  width: 80px;
  height: 60px;
  border-radius: 4px;
  overflow: hidden;
}

.related-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.related-info {
  flex: 1;
  display: flex;
  flex-direction: column;
  justify-content: space-between;
}

.related-title {
  font-weight: 500;
  color: var(--text-color);
}

.related-date {
  font-size: 0.8rem;
  color: var(--text-light);
}

.loading-container {
  padding: 3rem 0;
  max-width: 800px;
  margin: 0 auto;
}

@media (max-width: 992px) {
  .exhibition-content {
    grid-template-columns: 1fr;
  }
  
  .page-banner {
    height: 300px;
  }
  
  .page-banner h1 {
    font-size: 2rem;
  }
  
  .page-banner p {
    font-size: 1.2rem;
  }
}
</style>