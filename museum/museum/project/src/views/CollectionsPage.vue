<template>
  <div class="collections-page">
    <div class="page-banner" style="background-image: url('https://img.livekong.com/img/source/2022-03-07/4kKP3rtaNa.jpg!livekong')">
      <div class="overlay"></div>
      <div class="container">
        <h1>馆藏精品</h1>
        <p>探索中国国家博物馆的珍贵藏品</p>
      </div>
    </div>

    <section class="collection-categories">
      <div class="container">
        <h2 class="section-title">藏品分类</h2>
        <div class="categories-grid">
          <div 
            v-for="category in categories" 
            :key="category.id" 
            class="category-item"
            :class="{ active: selectedCategory === category.name }"
            @click="selectCategory(category.name)"
          >
            {{ category.name }}
          </div>
        </div>
      </div>
    </section>

    <section class="collections-list">
      <div class="container">
        <div class="list-header">
          <h2>{{ selectedCategory || '全部藏品' }}</h2>
          <div class="filter-controls">
            <el-input
              v-model="searchQuery"
              placeholder="搜索藏品"
              prefix-icon="Search"
              clearable
              @input="filterCollections"
              class="search-input"
            />
            <el-select v-model="sortOption" placeholder="排序方式" @change="filterCollections">
              <el-option label="按年代（从早到晚）" value="year-asc" />
              <el-option label="按年代（从晚到早）" value="year-desc" />
              <el-option label="按名称" value="name" />
            </el-select>
          </div>
        </div>

        <div v-if="filteredCollections.length > 0" class="collections-grid">
          <CollectionCard 
            v-for="collection in displayedCollections" 
            :key="collection.id" 
            :collection="collection" 
          />
        </div>
        <div v-else class="no-results">
          <el-empty description="没有找到匹配的藏品" />
        </div>

        <div class="pagination-container">
          <div v-if="filteredCollections.length > 0" class="pagination-info-top">
            <span class="result-count">
              共找到 <strong>{{ filteredCollections.length }}</strong> 件藏品
              <span v-if="selectedCategory">（{{ selectedCategory }}）</span>
            </span>
          </div>
          
          <el-pagination
            v-if="filteredCollections.length > pageSize"
            background
            layout="total, sizes, prev, pager, next, jumper"
            :total="filteredCollections.length"
            :page-size="pageSize"
            :page-sizes="pageSizeOptions"
            :current-page="currentPage"
            :pager-count="7"
            @current-change="handlePageChange"
            @size-change="handlePageSizeChange"
            prev-text="上一页"
            next-text="下一页"
            class="custom-pagination"
          />
        </div>
      </div>
    </section>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { useCollectionsStore } from '@/stores/collections'
import CollectionCard from '@/components/collection/CollectionCard.vue'

const route = useRoute()
const collectionsStore = useCollectionsStore()

// State
const searchQuery = ref('')
const selectedCategory = ref('')
const sortOption = ref('year-asc')
const currentPage = ref(1)
const pageSize = ref(6) // 默认显示6条数据
const pageSizeOptions = [6, 9, 12] // 每页条数选项

// Get categories from the collections
const categories = ref([
  { id: 1, name: '考古发掘品' },
  { id: 2, name: '青铜文物' },
  { id: 3, name: '国宝文物' },
  { id: 4, name: '传世品' },
  { id: 5, name: '货币' },
  { id: 6, name: '民族民俗文物' },
  { id: 7, name: '古籍善本' },
  { id: 8, name: '外国文物' },
  { id: 9, name: '艺术品' }
])

// Computed
const filteredCollections = computed(() => {
  let collections = [...collectionsStore.collections]
  
  // Filter by category
  if (selectedCategory.value) {
    collections = collections.filter(item => item.category === selectedCategory.value)
  }
  
  // Filter by search query
  if (searchQuery.value) {
    const query = searchQuery.value.toLowerCase()
    collections = collections.filter(item => 
      item.name.toLowerCase().includes(query) || 
      item.dynasty.toLowerCase().includes(query) ||
      item.description.toLowerCase().includes(query)
    )
  }
  
  // Sort collections
  if (sortOption.value === 'year-asc') {
    // Simplified sorting, in a real app would need more sophisticated year parsing
    collections.sort((a, b) => a.year.localeCompare(b.year))
  } else if (sortOption.value === 'year-desc') {
    collections.sort((a, b) => b.year.localeCompare(a.year))
  } else if (sortOption.value === 'name') {
    collections.sort((a, b) => a.name.localeCompare(b.name))
  }
  
  return collections
})

const displayedCollections = computed(() => {
  const startIndex = (currentPage.value - 1) * pageSize.value
  const endIndex = startIndex + pageSize.value
  return filteredCollections.value.slice(startIndex, endIndex)
})

// Methods
function selectCategory(category) {
  if (selectedCategory.value === category) {
    selectedCategory.value = ''
  } else {
    selectedCategory.value = category
  }
  currentPage.value = 1
  filterCollections()
}

function filterCollections() {
  currentPage.value = 1
}

function handlePageChange(page) {
  currentPage.value = page
  window.scrollTo({
    top: document.querySelector('.collections-list').offsetTop - 100,
    behavior: 'smooth'
  })
}

function handlePageSizeChange(size) {
  pageSize.value = size
  currentPage.value = 1 // 改变每页条数时重置到第一页
  window.scrollTo({
    top: document.querySelector('.collections-list').offsetTop - 100,
    behavior: 'smooth'
  })
}

// Lifecycle
onMounted(async () => {
  console.log('🎯 CollectionsPage: onMounted 开始执行')
  
  try {
    // 获取所有藏品数据（设置足够大的分页参数以获取全部数据）
    console.log('🎯 CollectionsPage: 准备调用 collectionsStore.fetchCollections()')
    await collectionsStore.fetchCollections({ page: 1, size: 100 })
    console.log('🎯 CollectionsPage: 藏品数据获取完成，当前藏品数量:', collectionsStore.collections.length)
    
    // 获取分类数据
    console.log('🎯 CollectionsPage: 准备调用 collectionsStore.fetchCategories()')
    const categoriesData = await collectionsStore.fetchCategories()
    console.log('🎯 CollectionsPage: 分类数据获取完成:', categoriesData)
    
    // 更新分类列表
    if (categoriesData && Array.isArray(categoriesData) && categoriesData.length > 0) {
      categories.value = categoriesData.map((name, index) => ({
        id: index + 1,
        name: name
      }))
      console.log('🎯 CollectionsPage: 分类列表更新完成:', categories.value)
    }
  } catch (error) {
    console.error('🎯 CollectionsPage: 数据获取失败:', error)
  }
  
  // Check if category is specified in the query params
  if (route.query.category) {
    selectedCategory.value = decodeURIComponent(route.query.category)
    console.log('🎯 CollectionsPage: 设置选中分类:', selectedCategory.value)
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

.collection-categories {
  padding: 2rem 0;
  background-color: var(--background-color);
}

.categories-grid {
  display: flex;
  flex-wrap: wrap;
  gap: 1rem;
  margin-top: 1.5rem;
}

.category-item {
  padding: 0.5rem 1.5rem;
  background-color: var(--white);
  border: 1px solid var(--border-color);
  border-radius: 20px;
  cursor: pointer;
  transition: all 0.3s;
}

.category-item:hover {
  background-color: var(--secondary-color);
  color: var(--white);
}

.category-item.active {
  background-color: var(--primary-color);
  color: var(--white);
}

.collections-list {
  padding: 2rem 0 4rem;
}

.list-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 2rem;
  flex-wrap: wrap;
  gap: 1rem;
}

.filter-controls {
  display: flex;
  gap: 1rem;
  align-items: center;
}

.search-input {
  width: 250px;
}

.collections-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(320px, 1fr));
  gap: 2rem;
}

.no-results {
  padding: 3rem 0;
  text-align: center;
}

.pagination-container {
  margin-top: 3rem;
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 1.5rem;
}

.pagination-info-top {
  text-align: center;
  padding: 1rem;
  background-color: #f8f9fa;
  border-radius: 8px;
  border: 1px solid var(--border-color);
  width: 100%;
  max-width: 600px;
}

.result-count {
  color: var(--text-color);
  font-size: 15px;
}

.result-count strong {
  color: var(--primary-color);
  font-weight: 600;
}

.custom-pagination {
  display: flex;
  flex-wrap: wrap;
  justify-content: center;
  align-items: center;
  gap: 8px;
}

.pagination-container :deep(.el-pagination .el-select .el-input) {
  width: 80px;
}

.pagination-container :deep(.el-pagination .el-pagination__sizes) {
  margin: 0 8px;
}

.pagination-container :deep(.el-pagination .el-pagination__sizes .el-select .el-input .el-input__wrapper) {
  border-radius: 6px;
}

.pagination-container :deep(.el-pagination .el-pagination__total) {
  color: var(--primary-color);
  font-weight: 500;
  font-size: 14px;
}

.pagination-container :deep(.el-pagination .el-pager li) {
  border-radius: 6px;
  margin: 0 2px;
  min-width: 32px;
  height: 32px;
  line-height: 30px;
  text-align: center;
  font-weight: 500;
}

.pagination-container :deep(.el-pagination .el-pager li.is-active) {
  background-color: var(--primary-color);
  color: white;
  border-color: var(--primary-color);
}

.pagination-container :deep(.el-pagination .el-pager li:hover:not(.is-active)) {
  color: var(--primary-color);
  background-color: rgba(107, 26, 35, 0.1);
}

.pagination-container :deep(.el-pagination .btn-prev),
.pagination-container :deep(.el-pagination .btn-next) {
  background-color: var(--white);
  border: 1px solid var(--border-color);
  color: var(--text-color);
  border-radius: 6px;
  font-weight: 500;
  min-width: 70px;
  height: 32px;
  margin: 0 4px;
}

.pagination-container :deep(.el-pagination .btn-prev:hover),
.pagination-container :deep(.el-pagination .btn-next:hover) {
  color: var(--primary-color);
  border-color: var(--primary-color);
  background-color: rgba(107, 26, 35, 0.05);
}

.pagination-container :deep(.el-pagination .btn-prev:disabled),
.pagination-container :deep(.el-pagination .btn-next:disabled) {
  color: var(--text-light);
  background-color: #f5f5f5;
  border-color: #e0e0e0;
  cursor: not-allowed;
}

.pagination-container :deep(.el-pagination .el-pagination__jump) {
  margin-left: 16px;
  color: var(--text-color);
}

.pagination-container :deep(.el-pagination .el-pagination__jump .el-input) {
  width: 50px;
}

.pagination-container :deep(.el-pagination .el-pagination__jump .el-input .el-input__wrapper) {
  border-radius: 6px;
}

@media (max-width: 992px) {
  .collections-grid {
    grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  }
  
  .list-header {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .pagination-container {
    margin-top: 2rem;
  }
  
  .pagination-info-top {
    font-size: 14px;
  }
  
  .custom-pagination {
    flex-direction: column;
    gap: 12px;
  }
}

@media (max-width: 576px) {
  .collections-grid {
    grid-template-columns: 1fr;
    gap: 1.5rem;
  }
  
  .filter-controls {
    width: 100%;
    flex-direction: column;
    align-items: stretch;
  }
  
  .search-input {
    width: 100%;
  }
  
  .pagination-info-top {
    padding: 0.8rem;
    font-size: 13px;
  }
  
  .custom-pagination {
    gap: 8px;
  }
  
  .pagination-container :deep(.el-pagination .btn-prev),
  .pagination-container :deep(.el-pagination .btn-next) {
    min-width: 60px;
    font-size: 13px;
  }
}
</style>