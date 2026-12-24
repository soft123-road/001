<template>
  <div class="admin-news">
    <div class="page-header">
      <h1>新闻管理</h1>
      <p>管理新闻资讯信息</p>
    </div>

    <!-- 搜索和筛选 -->
    <el-card class="filter-card">
      <el-row :gutter="20" style="margin-bottom: 10px;">
        <el-col :xs="24" :sm="8">
          <el-input
            v-model="searchQuery"
            placeholder="搜索新闻标题或内容"
            prefix-icon="Search"
            clearable
            @input="handleSearch"
          />
        </el-col>
        <el-col :xs="24" :sm="6">
          <el-select 
            v-model="selectedCategory" 
            placeholder="选择分类" 
            clearable 
            @change="handleFilter"
          >
            <el-option
              v-for="category in categories"
              :key="category"
              :label="category"
              :value="category"
            />
          </el-select>
        </el-col>
        <el-col :xs="24" :sm="5">
          <el-date-picker
            v-model="startDate"
            type="date"
            placeholder="开始日期"
            format="YYYY-MM-DD"
            value-format="YYYY-MM-DD"
            style="width: 100%"
            @change="handleFilter"
          />
        </el-col>
        <el-col :xs="24" :sm="5">
          <el-date-picker
            v-model="endDate"
            type="date"
            placeholder="结束日期"
            format="YYYY-MM-DD"
            value-format="YYYY-MM-DD"
            style="width: 100%"
            @change="handleFilter"
          />
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :xs="24" :sm="4">
          <el-button type="primary" @click="refreshData">
            <el-icon><Refresh /></el-icon>
            刷新
          </el-button>
        </el-col>
        <el-col :xs="24" :sm="4">
          <el-button type="success" @click="showAddDialog">
            <el-icon><Plus /></el-icon>
            新增
          </el-button>
        </el-col>
      </el-row>
    </el-card>

    <!-- 数据统计 -->
    <el-row :gutter="20" class="stats-row">
      <el-col :xs="12" :sm="6">
        <div class="stat-item">
          <div class="stat-number">{{ loading ? '...' : (pagination.total || news.length) }}</div>
          <div class="stat-label">总新闻数量</div>
        </div>
      </el-col>
      <el-col :xs="12" :sm="6">
        <div class="stat-item">
          <div class="stat-number">{{ loading ? '...' : categories.length }}</div>
          <div class="stat-label">新闻分类</div>
        </div>
      </el-col>
      <el-col :xs="12" :sm="6">
        <div class="stat-item">
          <div class="stat-number">{{ loading ? '...' : Math.ceil((pagination.total || news.length) / pagination.size) || 1 }}</div>
          <div class="stat-label">总页数</div>
        </div>
      </el-col>
      <el-col :xs="12" :sm="6">
        <div class="stat-item">
          <div class="stat-number">{{ pagination.current }}</div>
          <div class="stat-label">当前页</div>
        </div>
      </el-col>
    </el-row>

    <!-- 新闻列表 -->
    <el-card class="table-card">
      <el-table 
        :data="news" 
        v-loading="loading" 
        stripe 
        style="width: 100%"
        :default-sort="{ prop: 'date', order: 'descending' }"
      >
        <el-table-column prop="id" label="ID" width="80" sortable />
        
        <el-table-column label="新闻图片" width="100">
          <template #default="{ row }">
            <el-avatar :size="50" :src="row.image" shape="square" fit="cover">
              <el-icon><Picture /></el-icon>
            </el-avatar>
          </template>
        </el-table-column>
        
        <el-table-column prop="title" label="新闻标题" min-width="250" show-overflow-tooltip />
        
        <el-table-column prop="category" label="分类" width="120">
          <template #default="{ row }">
            <el-tag size="small" :type="getCategoryType(row.category)">
              {{ row.category }}
            </el-tag>
          </template>
        </el-table-column>
        
        <el-table-column prop="date" label="发布日期" width="120" sortable />
        
        <el-table-column label="摘要" min-width="200" show-overflow-tooltip>
          <template #default="{ row }">
            {{ row.summary }}
          </template>
        </el-table-column>
        
        <el-table-column label="状态" width="80">
          <template #default>
            <el-tag type="success" size="small">已发布</el-tag>
          </template>
        </el-table-column>
        
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" size="small" @click="viewDetail(row)">
              <el-icon><View /></el-icon>
              详情
            </el-button>
            <el-button type="warning" size="small" @click="editItem(row)">
              <el-icon><Edit /></el-icon>
              编辑
            </el-button>
            <el-button type="danger" size="small" @click="deleteItem(row)">
              <el-icon><Delete /></el-icon>
              删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <div class="pagination-container">
        <el-pagination
          background
          layout="total, prev, pager, next"
          :total="pagination.total || news.length"
          :page-size="pagination.size"
          :current-page="pagination.current"
          @current-change="handlePageChange"
          :hide-on-single-page="false"
        />
      </div>
    </el-card>

    <!-- 详情对话框 -->
    <el-dialog v-model="detailVisible" title="新闻详情" width="800px">
      <div v-if="selectedItem" class="detail-content">
        <div class="detail-header">
          <h3>{{ selectedItem.title }}</h3>
          <div class="detail-meta">
            <el-tag size="small" :type="getCategoryType(selectedItem.category)">
              {{ selectedItem.category }}
            </el-tag>
            <span class="date">{{ selectedItem.date }}</span>
          </div>
        </div>
        
        <div class="detail-image">
          <el-image :src="selectedItem.image" fit="cover" />
        </div>
        
        <div class="detail-summary">
          <h4>摘要</h4>
          <p>{{ selectedItem.summary }}</p>
        </div>
        
        <div class="detail-content-text">
          <h4>正文</h4>
          <div class="content-text" v-html="selectedItem.content"></div>
        </div>
      </div>
    </el-dialog>

    <!-- 新增/编辑对话框 -->
    <el-dialog 
      v-model="formVisible" 
      :title="isEdit ? '编辑新闻' : '新增新闻'" 
      width="800px"
      @closed="resetForm"
    >
      <el-form 
        :model="formData" 
        :rules="formRules" 
        ref="formRef" 
        label-width="100px"
      >
        <el-row :gutter="20">
          <el-col :xs="24" :sm="12">
            <el-form-item label="新闻标题" prop="title">
              <el-input v-model="formData.title" placeholder="请输入新闻标题" />
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12">
            <el-form-item label="新闻分类" prop="category">
              <el-select v-model="formData.category" placeholder="请选择分类" style="width: 100%">
                <el-option
                  v-for="category in categories"
                  :key="category"
                  :label="category"
                  :value="category"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row :gutter="20">
          <el-col :xs="24" :sm="12">
            <el-form-item label="发布日期" prop="date">
              <el-date-picker
                v-model="formData.date"
                type="date"
                placeholder="选择发布日期"
                format="YYYY-MM-DD"
                value-format="YYYY-MM-DD"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12">
            <el-form-item label="新闻图片" prop="image">
              <el-input v-model="formData.image" placeholder="请输入图片URL" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-form-item label="新闻摘要" prop="summary">
          <el-input 
            v-model="formData.summary" 
            type="textarea" 
            :rows="3" 
            placeholder="请输入新闻摘要"
          />
        </el-form-item>
        
        <el-form-item label="新闻内容" prop="content">
          <el-input 
            v-model="formData.content" 
            type="textarea" 
            :rows="6" 
            placeholder="请输入新闻内容"
          />
        </el-form-item>
      </el-form>
      
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="formVisible = false">取消</el-button>
          <el-button type="primary" @click="submitForm" :loading="submitLoading">
            {{ isEdit ? '更新' : '添加' }}
          </el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted, reactive, computed, watch } from 'vue'
import { useRoute } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { newsApi } from '@/api/news'
import {
  Search,
  Refresh,
  View,
  Edit,
  Delete,
  Picture,
  Plus
} from '@element-plus/icons-vue'

const route = useRoute()

// 响应式数据
const loading = ref(false)
const news = ref([])
const categories = ref([])
const searchQuery = ref('')
const selectedCategory = ref('')
const startDate = ref('')
const endDate = ref('')
const detailVisible = ref(false)
const selectedItem = ref(null)

// 表单相关
const formVisible = ref(false)
const isEdit = ref(false)
const submitLoading = ref(false)
const formRef = ref()

// 表单数据
const formData = reactive({
  title: '',
  date: '',
  image: '',
  summary: '',
  content: '',
  category: ''
})

// 表单验证规则
const formRules = {
  title: [
    { required: true, message: '请输入新闻标题', trigger: 'blur' }
  ],
  category: [
    { required: true, message: '请选择新闻分类', trigger: 'change' }
  ],
  date: [
    { required: true, message: '请选择发布日期', trigger: 'change' }
  ]
}

// 分页信息
const pagination = reactive({
  current: 1,
  size: 5,
  total: 0
})

// 计算今日发布的新闻数量
const todayCount = computed(() => {
  const today = new Date().toISOString().split('T')[0]
  return news.value.filter(item => item.date === today).length
})

// 获取分类对应的标签类型
const getCategoryType = (category) => {
  const typeMap = {
    '展览动态': 'primary',
    '学术活动': 'success', 
    '文物保护': 'warning',
    '数字展览': 'info',
    '公共活动': 'danger',
    '国际合作': 'default'
  }
  return typeMap[category] || 'default'
}

// 获取新闻分类
const loadCategories = async () => {
  try {
    const response = await newsApi.getNewsCategories()
    if (response.success) {
      categories.value = response.data || []
    }
  } catch (error) {
    console.error('获取分类失败:', error)
  }
}

// 获取新闻列表
const loadNews = async () => {
  loading.value = true
  try {
    const params = {
      page: pagination.current,
      size: pagination.size
    }
    
    if (selectedCategory.value) {
      params.category = selectedCategory.value
    }
    
    if (startDate.value) {
      params.startDate = startDate.value
    }
    
    if (endDate.value) {
      params.endDate = endDate.value
    }

    const response = await newsApi.getNews(params)
    if (response && response.success) {
      // MyBatis-Plus IPage结构处理
      const data = response.data
      news.value = data.records || data || []
      pagination.total = data.total || 0
    } else {
      ElMessage.error('获取新闻列表失败')
    }
  } catch (error) {
    console.error('获取新闻列表失败:', error)
    ElMessage.error('获取新闻列表失败，请重试')
  } finally {
    loading.value = false
  }
}

// 搜索处理
const handleSearch = async () => {
  if (searchQuery.value.trim()) {
    try {
      loading.value = true
      const response = await newsApi.searchNews(searchQuery.value)
      if (response.success) {
        news.value = response.data || []
        pagination.total = news.value.length
      }
    } catch (error) {
      console.error('搜索失败:', error)
      ElMessage.error('搜索失败')
    } finally {
      loading.value = false
    }
  } else {
    loadNews()
  }
}

// 筛选处理
const handleFilter = () => {
  pagination.current = 1
  loadNews()
}



// 分页处理
const handlePageChange = (page) => {
  pagination.current = page
  loadNews()
}

// 移除分页大小处理（固定每页5条）

// 刷新数据
const refreshData = () => {
  searchQuery.value = ''
  selectedCategory.value = ''
  startDate.value = ''
  endDate.value = ''
  pagination.current = 1
  loadNews()
}

// 查看详情
const viewDetail = (item) => {
  selectedItem.value = item
  detailVisible.value = true
}

// 显示新增对话框
const showAddDialog = () => {
  isEdit.value = false
  resetForm()
  formVisible.value = true
}

// 编辑项目
const editItem = (item) => {
  isEdit.value = true
  resetForm()
  
  // 填充表单数据
  Object.assign(formData, {
    title: item.title || '',
    date: item.date || '',
    image: item.image || '',
    summary: item.summary || '',
    content: item.content || '',
    category: item.category || ''
  })
  
  selectedItem.value = item
  formVisible.value = true
}

// 删除项目
const deleteItem = async (item) => {
  try {
    await ElMessageBox.confirm(
      `确定要删除新闻"${item.title}"吗？`,
      '删除确认',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning',
      }
    )
    
    const response = await newsApi.deleteNews(item.id)
    if (response.success) {
      ElMessage.success('删除成功')
      loadNews()
    } else {
      ElMessage.error(response.message || '删除失败')
    }
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除失败:', error)
      ElMessage.error('删除失败，请重试')
    }
  }
}

// 提交表单
const submitForm = async () => {
  if (!formRef.value) return
  
  try {
    await formRef.value.validate()
    submitLoading.value = true
    
    let response
    if (isEdit.value) {
      response = await newsApi.updateNews(selectedItem.value.id, formData)
    } else {
      response = await newsApi.addNews(formData)
    }
    
    if (response.success) {
      ElMessage.success(isEdit.value ? '更新成功' : '添加成功')
      formVisible.value = false
      loadNews()
    } else {
      ElMessage.error(response.message || (isEdit.value ? '更新失败' : '添加失败'))
    }
  } catch (error) {
    console.error('表单提交失败:', error)
    ElMessage.error('操作失败，请重试')
  } finally {
    submitLoading.value = false
  }
}

// 重置表单
const resetForm = () => {
  if (formRef.value) {
    formRef.value.resetFields()
  }
  
  Object.assign(formData, {
    title: '',
    date: '',
    image: '',
    summary: '',
    content: '',
    category: ''
  })
  
  selectedItem.value = null
}

// 初始化
onMounted(() => {
  loadCategories()
  loadNews()
  
  // 检查是否有action=add参数，如果有则打开添加对话框
  if (route.query.action === 'add') {
    showAddDialog()
  }
})

// 监听路由变化，处理发布新闻的操作
watch(() => route.query.action, (newAction) => {
  if (newAction === 'add') {
    showAddDialog()
  }
})
</script>

<style scoped>
.admin-news {
  padding: 0;
}

.page-header {
  margin-bottom: 20px;
}

.page-header h1 {
  margin: 0 0 5px 0;
  color: #2c3e50;
  font-size: 24px;
  font-weight: 600;
}

.page-header p {
  margin: 0;
  color: #7f8c8d;
  font-size: 14px;
}

.filter-card, .table-card {
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
  margin-bottom: 20px;
}

.stats-row {
  margin-bottom: 20px;
}

.stat-item {
  background: white;
  border-radius: 8px;
  padding: 20px;
  text-align: center;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
}

.stat-number {
  font-size: 24px;
  font-weight: 600;
  color: #E6A23C;
  margin-bottom: 5px;
}

.stat-label {
  color: #666;
  font-size: 14px;
}

.pagination-container {
  display: flex;
  justify-content: center;
  margin-top: 20px;
  padding: 15px 0;
}

.detail-content {
  padding: 10px 0;
}

.detail-header {
  margin-bottom: 20px;
}

.detail-header h3 {
  margin: 0 0 10px 0;
  color: #2c3e50;
  font-size: 20px;
  line-height: 1.5;
}

.detail-meta {
  display: flex;
  align-items: center;
  gap: 15px;
}

.date {
  color: #666;
  font-size: 14px;
}

.detail-image {
  margin: 20px 0;
  text-align: center;
}

.detail-image :deep(.el-image) {
  width: 100%;
  max-height: 300px;
  border-radius: 8px;
}

.detail-summary, .detail-content-text {
  margin: 20px 0;
}

.detail-summary h4, .detail-content-text h4 {
  margin: 0 0 12px 0;
  color: #2c3e50;
  font-size: 16px;
  font-weight: 600;
}

.detail-summary p {
  margin: 0;
  line-height: 1.6;
  color: #666;
  background: #f8f9fa;
  padding: 15px;
  border-radius: 6px;
}

.content-text {
  line-height: 1.8;
  color: #333;
  white-space: pre-line;
  word-break: break-word;
}

@media (max-width: 768px) {
  .detail-meta {
    flex-direction: column;
    align-items: flex-start;
    gap: 8px;
  }
}
</style> 