<template>
  <section class="exhibition-highlights">
    <div class="container">
      <h2 class="section-title">展览精选</h2>
      
      <el-tabs v-model="activeTab" class="exhibition-tabs">
        <el-tab-pane label="常设展览" name="permanent">
          <div class="exhibitions-grid">
            <ExhibitionCard 
              v-for="exhibition in permanentExhibitions" 
              :key="exhibition.id" 
              :exhibition="exhibition" 
            />
          </div>
        </el-tab-pane>
        <el-tab-pane label="临时展览" name="temporary">
          <div class="exhibitions-grid">
            <ExhibitionCard 
              v-for="exhibition in temporaryExhibitions" 
              :key="exhibition.id" 
              :exhibition="exhibition" 
            />
          </div>
        </el-tab-pane>
      </el-tabs>
      
      <div class="view-more">
        <router-link to="/exhibitions" class="btn">查看全部展览</router-link>
      </div>
    </div>
  </section>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import ExhibitionCard from '@/components/exhibition/ExhibitionCard.vue'
import { useExhibitionsStore } from '@/stores/exhibitions'

const exhibitionsStore = useExhibitionsStore()
const activeTab = ref('permanent')
const permanentExhibitions = ref([])
const temporaryExhibitions = ref([])
const loading = ref(false)

// 获取常设展览数据
async function loadPermanentExhibitions() {
  try {
    const data = await exhibitionsStore.fetchPermanentExhibitions()
    if (data && Array.isArray(data)) {
      permanentExhibitions.value = data.slice(0, 3)
    } else {
      console.warn('常设展览数据格式异常:', data)
      permanentExhibitions.value = []
    }
  } catch (error) {
    console.error('获取常设展览失败:', error)
    permanentExhibitions.value = []
  }
}

// 获取临时展览数据
async function loadTemporaryExhibitions() {
  try {
    const data = await exhibitionsStore.fetchTemporaryExhibitions()
    if (data && Array.isArray(data)) {
      temporaryExhibitions.value = data.slice(0, 3)
    } else {
      console.warn('临时展览数据格式异常:', data)
      temporaryExhibitions.value = []
    }
  } catch (error) {
    console.error('获取临时展览失败:', error)
    temporaryExhibitions.value = []
  }
}

onMounted(async () => {
  loading.value = true
  try {
    await Promise.all([
      loadPermanentExhibitions(),
      loadTemporaryExhibitions()
    ])
  } finally {
    loading.value = false
  }
})
</script>

<style scoped>
.exhibition-highlights {
  padding: 3rem 0;
  background-color: var(--white);
}

.exhibition-tabs {
  margin-top: 2rem;
}

.exhibitions-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 2rem;
  margin-top: 1.5rem;
}

.view-more {
  margin-top: 2.5rem;
  text-align: center;
}

@media (max-width: 992px) {
  .exhibitions-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 576px) {
  .exhibitions-grid {
    grid-template-columns: 1fr;
  }
}
</style>