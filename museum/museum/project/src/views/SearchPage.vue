<template>
  <div class="search-page">
    <div class="container">
      <h1 class="page-title">搜索结果: "{{ searchQuery }}"</h1>
      
      <div class="search-results">
        <el-tabs v-model="activeTab">
          <el-tab-pane label="全部" name="all">
            <div v-if="allResults.length > 0">
              <div class="results-section" v-if="collectionResults.length > 0">
                <h2>藏品 ({{ collectionResults.length }})</h2>
                <div class="search-results-grid">
                  <CollectionCard 
                    v-for="collection in collectionResults" 
                    :key="collection.id" 
                    :collection="collection" 
                  />
                </div>
              </div>
              
              <div class="results-section" v-if="exhibitionResults.length > 0">
                <h2>展览 ({{ exhibitionResults.length }})</h2>
                <div class="search-results-grid">
                  <ExhibitionCard 
                    v-for="exhibition in exhibitionResults" 
                    :key="exhibition.id" 
                    :exhibition="exhibition" 
                  />
                </div>
              </div>
            </div>
            <el-empty v-else description="没有找到相关结果" />
          </el-tab-pane>
          
          <el-tab-pane label="藏品" name="collections">
            <div v-if="collectionResults.length > 0" class="search-results-grid">
              <CollectionCard 
                v-for="collection in collectionResults" 
                :key="collection.id" 
                :collection="collection" 
              />
            </div>
            <el-empty v-else description="没有找到相关藏品" />
          </el-tab-pane>
          
          <el-tab-pane label="展览" name="exhibitions">
            <div v-if="exhibitionResults.length > 0" class="search-results-grid">
              <ExhibitionCard 
                v-for="exhibition in exhibitionResults" 
                :key="exhibition.id" 
                :exhibition="exhibition" 
              />
            </div>
            <el-empty v-else description="没有找到相关展览" />
          </el-tab-pane>
        </el-tabs>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, watch } from 'vue'
import { useRoute } from 'vue-router'
import { useCollectionsStore } from '@/stores/collections'
import { useExhibitionsStore } from '@/stores/exhibitions'
import CollectionCard from '@/components/collection/CollectionCard.vue'
import ExhibitionCard from '@/components/exhibition/ExhibitionCard.vue'

const route = useRoute()
const collectionsStore = useCollectionsStore()
const exhibitionsStore = useExhibitionsStore()

const activeTab = ref('all')
const searchQuery = ref('')

// 根据查询参数搜索
const collectionResults = computed(() => {
  if (!searchQuery.value) return []
  
  const query = searchQuery.value.toLowerCase()
  return collectionsStore.collections.filter(item => 
    item.name.toLowerCase().includes(query) || 
    item.description.toLowerCase().includes(query) ||
    item.category.toLowerCase().includes(query) ||
    item.dynasty.toLowerCase().includes(query)
  )
})

const exhibitionResults = computed(() => {
  if (!searchQuery.value) return []
  
  const query = searchQuery.value.toLowerCase()
  return exhibitionsStore.exhibitions.filter(item => 
    item.title.toLowerCase().includes(query) || 
    item.description.toLowerCase().includes(query) ||
    item.location.toLowerCase().includes(query)
  )
})

const allResults = computed(() => [
  ...collectionResults.value,
  ...exhibitionResults.value
])

// 监听路由变化以更新搜索查询
watch(
  () => route.query.q,
  (newQuery) => {
    searchQuery.value = newQuery || ''
  }
)

onMounted(() => {
  searchQuery.value = route.query.q || ''
})
</script>

<style scoped>
.search-page {
  padding: 2rem 0;
}

.page-title {
  font-size: 1.8rem;
  margin-bottom: 2rem;
  color: var(--primary-color);
}

.results-section {
  margin-bottom: 3rem;
}

.results-section h2 {
  font-size: 1.5rem;
  margin-bottom: 1.5rem;
  color: var(--text-color);
  border-bottom: 1px solid var(--border-color);
  padding-bottom: 0.5rem;
}

.search-results-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
  gap: 1.5rem;
}

@media (max-width: 768px) {
  .search-results-grid {
    grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
  }
}
</style> 