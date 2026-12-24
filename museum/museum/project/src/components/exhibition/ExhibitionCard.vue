<template>
  <div class="exhibition-card" @click="navigateToExhibition">
    <div class="card-image">
      <img :src="exhibition.image" :alt="exhibition.title" />
      <div class="exhibition-status" :class="{ 'active': exhibition.isActive }">
        {{ exhibition.isActive ? '正在展出' : '已结束' }}
      </div>
    </div>
    <div class="card-content">
      <h3 class="exhibition-title">{{ exhibition.title }}</h3>
      <div class="exhibition-subtitle">{{ exhibition.subtitle }}</div>
      <div class="exhibition-info">
        <div class="info-item">
          <el-icon><Calendar /></el-icon>
          <span>{{ formatDateRange(exhibition.startDate, exhibition.endDate) }}</span>
        </div>
        <div class="info-item">
          <el-icon><Location /></el-icon>
          <span>{{ exhibition.location }}</span>
        </div>
      </div>
      <p class="exhibition-description">{{ truncateDescription(exhibition.description) }}</p>
    </div>
  </div>
</template>

<script setup>
import { Calendar, Location } from '@element-plus/icons-vue'
import { useRouter } from 'vue-router'

const props = defineProps({
  exhibition: {
    type: Object,
    required: true
  }
})

const router = useRouter()

function navigateToExhibition() {
  router.push(`/exhibition/${props.exhibition.id}`)
}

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

function truncateDescription(text) {
  if (text.length > 100) {
    return text.substring(0, 100) + '...'
  }
  return text
}
</script>

<style scoped>
.exhibition-card {
  background-color: var(--white);
  border-radius: 4px;
  overflow: hidden;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s, box-shadow 0.3s;
  cursor: pointer;
  height: 100%;
  display: flex;
  flex-direction: column;
}

.exhibition-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.15);
}

.card-image {
  position: relative;
  height: 200px;
  overflow: hidden;
}

.card-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.5s;
}

.exhibition-card:hover .card-image img {
  transform: scale(1.05);
}

.exhibition-status {
  position: absolute;
  top: 10px;
  right: 10px;
  padding: 0.3rem 0.8rem;
  border-radius: 20px;
  font-size: 0.8rem;
  color: var(--white);
  background-color: rgba(0, 0, 0, 0.6);
}

.exhibition-status.active {
  background-color: var(--primary-color);
}

.card-content {
  padding: 1.5rem;
  flex: 1;
  display: flex;
  flex-direction: column;
}

.exhibition-title {
  font-size: 1.3rem;
  margin-bottom: 0.5rem;
  color: var(--primary-color);
}

.exhibition-subtitle {
  font-size: 1rem;
  color: var(--text-light);
  margin-bottom: 1rem;
}

.exhibition-info {
  margin-bottom: 1rem;
}

.info-item {
  display: flex;
  align-items: center;
  gap: 0.5rem;
  margin-bottom: 0.5rem;
  color: var(--text-light);
}

.exhibition-description {
  color: var(--text-light);
  font-size: 0.9rem;
  line-height: 1.5;
  margin-top: auto;
}
</style>