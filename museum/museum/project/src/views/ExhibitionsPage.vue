<template>
  <div class="exhibitions-page">
    <div class="page-banner" style="background-image: url('https://img.livekong.com/img/source/2022-03-07/4kKP3rtaNa.jpg!livekong')">
      <div class="overlay"></div>
      <div class="container">
        <h1>展览</h1>
        <p>探索中国国家博物馆的精彩展览</p>
      </div>
    </div>

    <section class="exhibitions-section">
      <div class="container">
        <el-tabs v-model="activeTab" class="exhibition-tabs">
          <el-tab-pane label="全部展览" name="all">
            <div class="filter-bar">
              <div class="filter-group">
                <span class="filter-label">展览状态：</span>
                <el-radio-group v-model="statusFilter" @change="filterExhibitions">
                  <el-radio-button label="all">全部</el-radio-button>
                  <el-radio-button label="active">正在展出</el-radio-button>
                  <el-radio-button label="past">已结束</el-radio-button>
                </el-radio-group>
              </div>
              <div class="search-group">
                <el-input
                  v-model="searchQuery"
                  placeholder="搜索展览"
                  prefix-icon="Search"
                  clearable
                  @input="filterExhibitions"
                />
              </div>
            </div>
            
            <div v-if="filteredExhibitions.length > 0" class="exhibitions-grid">
              <ExhibitionCard 
                v-for="exhibition in paginatedExhibitions" 
                :key="exhibition.id" 
                :exhibition="exhibition" 
              />
            </div>
            <div v-else class="no-results">
              <el-empty description="没有找到匹配的展览" />
            </div>
            
            <div class="pagination-container">
              <el-pagination
                v-if="filteredExhibitions.length > pageSize"
                background
                layout="prev, pager, next"
                :total="filteredExhibitions.length"
                :page-size="pageSize"
                :current-page="currentPage"
                @current-change="handlePageChange"
              />
            </div>
          </el-tab-pane>
          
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
            <div class="filter-bar">
              <div class="filter-group">
                <span class="filter-label">展览状态：</span>
                <el-radio-group v-model="tempStatusFilter" @change="filterExhibitions">
                  <el-radio-button label="all">全部</el-radio-button>
                  <el-radio-button label="active">正在展出</el-radio-button>
                  <el-radio-button label="past">已结束</el-radio-button>
                </el-radio-group>
              </div>
            </div>
            
            <div v-if="filteredTempExhibitions.length > 0" class="exhibitions-grid">
              <ExhibitionCard 
                v-for="exhibition in filteredTempExhibitions" 
                :key="exhibition.id" 
                :exhibition="exhibition" 
              />
            </div>
            <div v-else class="no-results">
              <el-empty description="没有找到匹配的展览" />
            </div>
          </el-tab-pane>
        </el-tabs>
      </div>
    </section>
  </div>
</template>

<script setup>
import { ref, computed, watch, onMounted } from 'vue'
import { useExhibitionsStore } from '@/stores/exhibitions'
import ExhibitionCard from '@/components/exhibition/ExhibitionCard.vue'

const exhibitionsStore = useExhibitionsStore()

// State
const activeTab = ref('all')
const statusFilter = ref('all')
const tempStatusFilter = ref('all')
const searchQuery = ref('')
const currentPage = ref(1)
const pageSize = ref(6)
const loading = ref(false)

// 展览数据
const allExhibitions = ref([])
const permanentExhibitions = ref([])
const temporaryExhibitions = ref([])

// 获取所有展览数据
async function loadAllExhibitions() {
  try {
    const data = await exhibitionsStore.fetchExhibitions()
    allExhibitions.value = data.records || data
  } catch (error) {
    console.error('获取所有展览失败:', error)
  }
}

// 获取常设展览数据
async function loadPermanentExhibitions() {
  try {
    const data = await exhibitionsStore.fetchPermanentExhibitions()
    permanentExhibitions.value = data
  } catch (error) {
    console.error('获取常设展览失败:', error)
  }
}

// 获取临时展览数据
async function loadTemporaryExhibitions() {
  try {
    const data = await exhibitionsStore.fetchTemporaryExhibitions()
    temporaryExhibitions.value = data
  } catch (error) {
    console.error('获取临时展览失败:', error)
  }
}

const filteredExhibitions = computed(() => {
  let exhibitions = [...allExhibitions.value]
  
  // Filter by status
  if (statusFilter.value === 'active') {
    exhibitions = exhibitions.filter(exhibition => exhibition.isActive)
  } else if (statusFilter.value === 'past') {
    exhibitions = exhibitions.filter(exhibition => !exhibition.isActive)
  }
  
  // Filter by search query
  if (searchQuery.value) {
    const query = searchQuery.value.toLowerCase()
    exhibitions = exhibitions.filter(exhibition => 
      exhibition.title.toLowerCase().includes(query) || 
      exhibition.subtitle.toLowerCase().includes(query) ||
      exhibition.description.toLowerCase().includes(query)
    )
  }
  
  return exhibitions
})

const filteredTempExhibitions = computed(() => {
  let exhibitions = [...temporaryExhibitions.value]
  
  // Filter by status
  if (tempStatusFilter.value === 'active') {
    exhibitions = exhibitions.filter(exhibition => exhibition.isActive)
  } else if (tempStatusFilter.value === 'past') {
    exhibitions = exhibitions.filter(exhibition => !exhibition.isActive)
  }
  
  return exhibitions
})

const paginatedExhibitions = computed(() => {
  const startIndex = (currentPage.value - 1) * pageSize.value
  const endIndex = startIndex + pageSize.value
  return filteredExhibitions.value.slice(startIndex, endIndex)
})

// Methods
function filterExhibitions() {
  currentPage.value = 1
}

function handlePageChange(page) {
  currentPage.value = page
  window.scrollTo({
    top: document.querySelector('.exhibitions-section').offsetTop - 100,
    behavior: 'smooth'
  })
}

// Watch for tab changes to reset filters
watch(activeTab, () => {
  if (activeTab.value === 'all') {
    statusFilter.value = 'all'
  } else if (activeTab.value === 'temporary') {
    tempStatusFilter.value = 'all'
  }
  searchQuery.value = ''
  currentPage.value = 1
})

// 组件挂载时加载数据
onMounted(async () => {
  loading.value = true
  try {
    await Promise.all([
      loadAllExhibitions(),
      loadPermanentExhibitions(),
      loadTemporaryExhibitions()
    ])
  } finally {
    loading.value = false
  }
})
</script>

<style scoped>
.page-banner {
  height: 300px;
  background-size: cover;
  background-position: center;
  position: relative;
  display: flex;
  align-items: center;
  margin-bottom: 2rem;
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

.page-banner h1 {
  font-size: 2.5rem;
  margin-bottom: 0.5rem;
}

.page-banner p {
  font-size: 1.2rem;
  max-width: 600px;
  margin: 0 auto;
}

.exhibitions-section {
  padding: 2rem 0 4rem;
}

.exhibition-tabs {
  margin-bottom: 2rem;
}

.filter-bar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 2rem;
  flex-wrap: wrap;
  gap: 1rem;
}

.filter-group {
  display: flex;
  align-items: center;
  gap: 0.5rem;
}

.filter-label {
  font-weight: 500;
}

.search-group {
  width: 250px;
}

.exhibitions-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 2rem;
}

.no-results {
  padding: 3rem 0;
  text-align: center;
}

.pagination-container {
  margin-top: 3rem;
  display: flex;
  justify-content: center;
}

@media (max-width: 992px) {
  .exhibitions-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .filter-bar {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .search-group {
    width: 100%;
  }
}

@media (max-width: 576px) {
  .exhibitions-grid {
    grid-template-columns: 1fr;
  }
}
</style>