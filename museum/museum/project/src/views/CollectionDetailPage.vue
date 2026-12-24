<template>
  <div class="collection-detail" v-if="collection">
    <div class="page-banner" :style="{ backgroundImage: `url(${collection.image})` }">
      <div class="overlay"></div>
    </div>
    
    <div class="container">
      <div class="breadcrumb">
        <el-breadcrumb separator="/">
          <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
          <el-breadcrumb-item :to="{ path: '/collections' }">馆藏精品</el-breadcrumb-item>
          <el-breadcrumb-item>{{ collection.name }}</el-breadcrumb-item>
        </el-breadcrumb>
      </div>
      
      <div class="collection-content">
        <div class="collection-image">
          <img :src="collection.image" :alt="collection.name" />
          <div class="image-gallery">
            <!-- In a real application, there would be multiple images -->
            <div class="gallery-thumbnail active">
              <img :src="collection.image" :alt="collection.name" />
            </div>
            <div class="gallery-thumbnail disabled">
              <el-icon><Picture /></el-icon>
            </div>
            <div class="gallery-thumbnail disabled">
              <el-icon><Picture /></el-icon>
            </div>
          </div>
        </div>
        
        <div class="collection-info">
          <div class="collection-category">{{ collection.category }}</div>
          <h1 class="collection-name">{{ collection.name }}</h1>
          
          <div class="info-details">
            <div class="info-item">
              <span class="info-label">朝代</span>
              <span class="info-value">{{ collection.dynasty }}</span>
            </div>
            <div class="info-item">
              <span class="info-label">年代</span>
              <span class="info-value">{{ collection.year }}</span>
            </div>
            <div class="info-item">
              <span class="info-label">材质</span>
              <span class="info-value">{{ collection.material }}</span>
            </div>
            <div class="info-item">
              <span class="info-label">尺寸</span>
              <span class="info-value">{{ collection.size }}</span>
            </div>
            <div class="info-item">
              <span class="info-label">展厅位置</span>
              <span class="info-value">{{ collection.location }}</span>
            </div>
          </div>
          
          <div class="collection-description">
            <h3>文物介绍</h3>
            <p>{{ collection.description }}</p>
          </div>
          
          <div class="collection-actions">
            <el-button 
              :type="isFavorite ? 'danger' : 'primary'" 
              @click="handleToggleFavorite"
            >
              <el-icon><Star /></el-icon>
              {{ isFavorite ? '已收藏' : '收藏' }}
            </el-button>
            <el-button icon="Share">分享</el-button>
          </div>
        </div>
      </div>
      
      <div class="related-collections">
        <h2 class="section-title">相关藏品</h2>
        <div class="related-grid">
          <CollectionCard 
            v-for="item in relatedCollections" 
            :key="item.id" 
            :collection="item" 
          />
        </div>
      </div>
    </div>
    
    <!-- 收藏成功提示 -->
    <el-dialog
      v-model="favoriteSuccessDialog"
      :title="favoriteDialogTitle"
      width="400px"
      center
    >
      <div class="favorite-success">
        <el-icon class="success-icon" :color="favoriteAction === 'add' ? '#67C23A' : '#E6A23C'" :size="60">
          <component :is="favoriteAction === 'add' ? CircleCheckFilled : InfoFilled" />
        </el-icon>
        <p>{{ favoriteAction === 'add' ? '收藏成功！' : '已取消收藏' }}</p>
      </div>
      <template #footer>
        <span class="dialog-footer">
          <el-button v-if="favoriteAction === 'add'" @click="goToUserFavorites">查看我的收藏</el-button>
          <el-button type="primary" @click="favoriteSuccessDialog = false">确定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
  
  <div v-else class="loading-container">
    <el-skeleton :rows="10" animated />
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { Picture, Star, Share, CircleCheckFilled, InfoFilled } from '@element-plus/icons-vue'
import { useCollectionsStore } from '@/stores/collections'
import { useUserStore } from '@/stores/user'
import CollectionCard from '@/components/collection/CollectionCard.vue'
import { ElMessage } from 'element-plus'

const route = useRoute()
const router = useRouter()
const collectionsStore = useCollectionsStore()
const userStore = useUserStore()

const collection = ref(null)
const favoriteSuccessDialog = ref(false)
const favoriteAction = ref('add')

const relatedCollections = computed(() => {
  if (!collection.value) return []
  
  // Get collections from the same category, excluding the current one
  return collectionsStore.collections
    .filter(item => 
      item.category === collection.value.category && 
      item.id !== collection.value.id
    )
    .slice(0, 3)
})

const isFavorite = computed(() => {
  if (!collection.value || !userStore.isLoggedIn) return false
  return userStore.isCollectionFavorite(collection.value.id)
})

const favoriteDialogTitle = computed(() => {
  return favoriteAction.value === 'add' ? '收藏成功' : '取消收藏'
})

async function handleToggleFavorite() {
  if (!userStore.isLoggedIn) {
    ElMessage.warning('请先登录')
    router.push({
      path: '/login',
      query: { redirect: route.fullPath }
    })
    return
  }
  
  try {
    const result = await userStore.toggleCollectionFavorite(collection.value)
    
    if (result.success) {
      favoriteAction.value = result.isFavorite ? 'add' : 'remove'
      favoriteSuccessDialog.value = true
    } else {
      ElMessage.error(result.message)
    }
  } catch (error) {
    console.error('收藏操作失败:', error)
    ElMessage.error('操作失败，请重试')
  }
}

function goToUserFavorites() {
  router.push({
    path: '/user',
    query: { tab: 'favorites' }
  })
  favoriteSuccessDialog.value = false
}

onMounted(async () => {
  const id = parseInt(route.params.id)
  try {
    collection.value = await collectionsStore.fetchCollectionById(id)
  } catch (error) {
    console.error('获取文物详情失败:', error)
  }
  
  // Scroll to top
  window.scrollTo(0, 0)
})
</script>

<style scoped>
.page-banner {
  height: 300px;
  background-size: cover;
  background-position: center;
  position: relative;
}

.overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: rgba(0, 0, 0, 0.3);
}

.breadcrumb {
  margin: 1.5rem 0;
}

.collection-content {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 2rem;
  margin-bottom: 3rem;
}

.collection-image {
  border-radius: 4px;
  overflow: hidden;
}

.collection-image img {
  width: 100%;
  height: auto;
  display: block;
}

.image-gallery {
  display: flex;
  gap: 0.5rem;
  margin-top: 0.5rem;
}

.gallery-thumbnail {
  width: 80px;
  height: 80px;
  border-radius: 4px;
  overflow: hidden;
  cursor: pointer;
  border: 2px solid transparent;
}

.gallery-thumbnail.active {
  border-color: var(--primary-color);
}

.gallery-thumbnail.disabled {
  display: flex;
  align-items: center;
  justify-content: center;
  background-color: #f5f5f5;
  color: #999;
}

.gallery-thumbnail img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.collection-category {
  display: inline-block;
  padding: 0.3rem 0.8rem;
  background-color: var(--primary-color);
  color: var(--white);
  font-size: 0.9rem;
  border-radius: 20px;
  margin-bottom: 1rem;
}

.collection-name {
  font-size: 2rem;
  margin-bottom: 1.5rem;
  color: var(--primary-color);
}

.info-details {
  margin-bottom: 2rem;
  border-top: 1px solid var(--border-color);
  border-bottom: 1px solid var(--border-color);
  padding: 1rem 0;
}

.info-item {
  display: flex;
  margin-bottom: 0.8rem;
}

.info-label {
  width: 80px;
  font-weight: 500;
  color: var(--text-color);
}

.info-value {
  flex: 1;
  color: var(--text-light);
}

.collection-description h3 {
  font-size: 1.2rem;
  margin-bottom: 1rem;
  color: var(--primary-color);
}

.collection-description p {
  line-height: 1.8;
  color: var(--text-light);
}

.collection-actions {
  margin-top: 2rem;
  display: flex;
  gap: 1rem;
}

.favorite-success {
  display: flex;
  flex-direction: column;
  align-items: center;
  text-align: center;
  padding: 1.5rem 0;
}

.success-icon {
  margin-bottom: 1.5rem;
}

.favorite-success p {
  font-size: 1.2rem;
  margin: 0;
}

.related-collections {
  margin-bottom: 4rem;
}

.related-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 2rem;
  margin-top: 2rem;
}

.loading-container {
  padding: 3rem 0;
  max-width: 800px;
  margin: 0 auto;
}

@media (max-width: 992px) {
  .collection-content {
    grid-template-columns: 1fr;
  }
  
  .related-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 576px) {
  .related-grid {
    grid-template-columns: 1fr;
  }
}
</style>