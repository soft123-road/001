<template>
  <div class="admin-collections">
    <div class="page-header">
      <h1>文物管理</h1>
      <p>管理馆藏文物信息</p>
    </div>

    <!-- 搜索和筛选 -->
    <el-card class="filter-card">
      <el-row :gutter="20" style="margin-bottom: 10px;">
        <el-col :xs="24" :sm="8">
          <el-input
            v-model="searchQuery"
            placeholder="搜索文物名称或描述"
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
        <el-col :xs="24" :sm="6">
          <el-select 
            v-model="selectedDynasty" 
            placeholder="选择朝代" 
            clearable 
            @change="handleFilter"
          >
            <el-option 
              v-for="dynasty in dynasties" 
              :key="dynasty" 
              :label="dynasty" 
              :value="dynasty" 
            />
          </el-select>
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
          <div class="stat-number">{{ loading ? '...' : (pagination.total || collections.length) }}</div>
          <div class="stat-label">总文物数量</div>
        </div>
      </el-col>
      <el-col :xs="12" :sm="6">
        <div class="stat-item">
          <div class="stat-number">{{ categories.length }}</div>
          <div class="stat-label">文物分类</div>
        </div>
      </el-col>
      <el-col :xs="12" :sm="6">
        <div class="stat-item">
          <div class="stat-number">{{ loading ? '...' : collections.length }}</div>
          <div class="stat-label">当前页显示</div>
        </div>
      </el-col>
      <el-col :xs="12" :sm="6">
        <div class="stat-item">
          <div class="stat-number">{{ loading ? '...' : Math.ceil((pagination.total || collections.length) / pagination.size) || 1 }}</div>
          <div class="stat-label">总页数</div>
        </div>
      </el-col>
    </el-row>

    <!-- 文物列表 -->
    <el-card class="table-card">
      <el-table 
        :data="collections" 
        v-loading="loading" 
        stripe 
        style="width: 100%"
        :default-sort="{ prop: 'id', order: 'descending' }"
      >
        <el-table-column prop="id" label="ID" width="80" sortable />
        
        <el-table-column label="文物图片" width="100">
          <template #default="{ row }">
            <el-avatar :size="50" :src="row.image" shape="square" fit="cover">
              <el-icon><Picture /></el-icon>
            </el-avatar>
          </template>
        </el-table-column>
        
        <el-table-column prop="name" label="文物名称" min-width="150" show-overflow-tooltip />
        
        <el-table-column prop="category" label="分类" width="120">
          <template #default="{ row }">
            <el-tag size="small">{{ row.category }}</el-tag>
          </template>
        </el-table-column>
        
        <el-table-column prop="dynasty" label="朝代" width="100" />
        
        <el-table-column prop="year" label="年代" width="120" show-overflow-tooltip />
        
        <el-table-column prop="material" label="材质" width="100" />
        
        <el-table-column prop="location" label="展厅位置" width="120" />
        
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
          :total="pagination.total || collections.length"
          :page-size="pagination.size"
          :current-page="pagination.current"
          @current-change="handlePageChange"
          :hide-on-single-page="false"
        />
      </div>
    </el-card>

    <!-- 详情对话框 -->
    <el-dialog v-model="detailVisible" title="文物详情" width="800px">
      <div v-if="selectedItem" class="detail-content">
        <el-row :gutter="20">
          <el-col :xs="24" :md="10">
            <div class="detail-image">
              <el-image :src="selectedItem.image" fit="cover" />
            </div>
          </el-col>
          <el-col :xs="24" :md="14">
            <div class="detail-info">
              <h3>{{ selectedItem.name }}</h3>
              <div class="info-grid">
                <div class="info-item">
                  <span class="label">分类：</span>
                  <span>{{ selectedItem.category }}</span>
                </div>
                <div class="info-item">
                  <span class="label">朝代：</span>
                  <span>{{ selectedItem.dynasty }}</span>
                </div>
                <div class="info-item">
                  <span class="label">年代：</span>
                  <span>{{ selectedItem.year }}</span>
                </div>
                <div class="info-item">
                  <span class="label">材质：</span>
                  <span>{{ selectedItem.material }}</span>
                </div>
                <div class="info-item">
                  <span class="label">尺寸：</span>
                  <span>{{ selectedItem.size }}</span>
                </div>
                <div class="info-item">
                  <span class="label">位置：</span>
                  <span>{{ selectedItem.location }}</span>
                </div>
              </div>
              <div class="description">
                <span class="label">描述：</span>
                <p>{{ selectedItem.description }}</p>
              </div>
            </div>
          </el-col>
        </el-row>
      </div>
    </el-dialog>

    <!-- 新增/编辑对话框 -->
    <el-dialog 
      v-model="formVisible" 
      :title="isEdit ? '编辑文物' : '新增文物'" 
      width="600px"
      :close-on-click-modal="false"
    >
      <el-form 
        ref="formRef" 
        :model="formData" 
        :rules="formRules" 
        label-width="80px"
      >
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="文物名称" prop="name">
              <el-input v-model="formData.name" placeholder="请输入文物名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="分类" prop="category">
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
          <el-col :span="12">
            <el-form-item label="朝代" prop="dynasty">
              <el-select v-model="formData.dynasty" placeholder="请选择朝代" style="width: 100%">
                <el-option 
                  v-for="dynasty in dynasties" 
                  :key="dynasty" 
                  :label="dynasty" 
                  :value="dynasty" 
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="年代" prop="year">
              <el-input v-model="formData.year" placeholder="请输入年代" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="材质" prop="material">
              <el-input v-model="formData.material" placeholder="请输入材质" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="展厅位置" prop="location">
              <el-input v-model="formData.location" placeholder="请输入展厅位置" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-form-item label="图片URL" prop="image">
          <el-input v-model="formData.image" placeholder="请输入图片URL" />
        </el-form-item>
        
        <el-form-item label="描述" prop="description">
          <el-input 
            v-model="formData.description" 
            type="textarea" 
            rows="3" 
            placeholder="请输入文物描述"
          />
        </el-form-item>
      </el-form>
      
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="closeForm">取消</el-button>
          <el-button type="primary" @click="submitForm" :loading="formLoading">
            {{ isEdit ? '更新' : '新增' }}
          </el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted, reactive, watch } from 'vue'
import { useRoute } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { collectionApi } from '@/api/collection'
import {
  Search,
  Refresh,
  View,
  Edit,
  Picture,
  Plus,
  Delete
} from '@element-plus/icons-vue'

const route = useRoute()

// 响应式数据
const loading = ref(false)
const collections = ref([])
const categories = ref([])
const dynasties = ref([])
const searchQuery = ref('')
const selectedCategory = ref('')
const selectedDynasty = ref('')
const detailVisible = ref(false)
const selectedItem = ref(null)
const filteredCount = ref(0)
const formVisible = ref(false)
const formLoading = ref(false)
const isEdit = ref(false)
const formRef = ref(null)

// 分页信息
const pagination = reactive({
  current: 1,
  size: 5,
  total: 0
})

// 表单数据
const formData = reactive({
  name: '',
  description: '',
  category: '',
  dynasty: '',
  year: '',
  material: '',
  location: '',
  image: ''
})

// 表单验证规则
const formRules = {
  name: [
    { required: true, message: '请输入文物名称', trigger: 'blur' }
  ],
  category: [
    { required: true, message: '请选择分类', trigger: 'change' }
  ],
  dynasty: [
    { required: true, message: '请选择朝代', trigger: 'change' }
  ]
}

// 获取文物分类
const loadCategories = async () => {
  try {
    const response = await collectionApi.getCategories()
    if (response.success) {
      categories.value = response.data || []
    }
  } catch (error) {
    console.error('获取分类失败:', error)
  }
}

// 获取文物朝代
const loadDynasties = async () => {
  try {
    const response = await collectionApi.getDynasties()
    if (response.success) {
      dynasties.value = response.data || []
    }
  } catch (error) {
    console.error('获取朝代失败:', error)
  }
}

// 获取文物列表
const loadCollections = async () => {
  loading.value = true
  try {
    const params = {
      page: pagination.current,
      size: pagination.size
    }
    
    if (searchQuery.value) {
      params.search = searchQuery.value
    }
    if (selectedCategory.value) {
      params.category = selectedCategory.value
    }
    if (selectedDynasty.value) {
      params.dynasty = selectedDynasty.value
    }

    const response = await collectionApi.getCollections(params)
    if (response && response.success) {
      // MyBatis-Plus IPage结构处理
      const data = response.data
      collections.value = data.records || data || []
      pagination.total = data.total || 0
      filteredCount.value = collections.value.length
    } else {
      ElMessage.error('获取文物列表失败')
    }
  } catch (error) {
    console.error('获取文物列表失败:', error)
    ElMessage.error('获取文物列表失败，请重试')
  } finally {
    loading.value = false
  }
}

// 搜索处理
const handleSearch = () => {
  pagination.current = 1
  loadCollections()
}

// 筛选处理
const handleFilter = () => {
  pagination.current = 1
  loadCollections()
}

// 分页处理
const handlePageChange = (page) => {
  pagination.current = page
  loadCollections()
}

// 移除分页大小处理（固定每页5条）

// 刷新数据
const refreshData = () => {
  searchQuery.value = ''
  selectedCategory.value = ''
  selectedDynasty.value = ''
  pagination.current = 1
  loadCollections()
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

// 编辑文物
const editItem = (item) => {
  isEdit.value = true
  Object.assign(formData, {
    name: item.name,
    description: item.description,
    category: item.category,
    dynasty: item.dynasty,
    year: item.year,
    material: item.material,
    location: item.location,
    image: item.image
  })
  selectedItem.value = item
  formVisible.value = true
}

// 删除文物
const deleteItem = (item) => {
  ElMessageBox.confirm(
    `确定要删除文物"${item.name}"吗？`,
    '删除确认',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning',
    }
  ).then(async () => {
    try {
      const response = await collectionApi.deleteCollection(item.id)
      if (response.success) {
        ElMessage.success('删除成功')
        loadCollections()
      } else {
        ElMessage.error(response.message || '删除失败')
      }
    } catch (error) {
      console.error('删除文物失败:', error)
      ElMessage.error('删除失败，请重试')
    }
  }).catch(() => {
    ElMessage.info('已取消删除')
  })
}

// 重置表单
const resetForm = () => {
  Object.assign(formData, {
    name: '',
    description: '',
    category: '',
    dynasty: '',
    year: '',
    material: '',
    location: '',
    image: ''
  })
  if (formRef.value) {
    formRef.value.clearValidate()
  }
}

// 关闭表单
const closeForm = () => {
  formVisible.value = false
  resetForm()
}

// 提交表单
const submitForm = async () => {
  if (!formRef.value) return
  
  try {
    await formRef.value.validate()
    formLoading.value = true
    
    let response
    if (isEdit.value) {
      response = await collectionApi.updateCollection(selectedItem.value.id, formData)
    } else {
      response = await collectionApi.addCollection(formData)
    }
    
    if (response.success) {
      ElMessage.success(isEdit.value ? '更新成功' : '新增成功')
      closeForm()
      loadCollections()
    } else {
      ElMessage.error(response.message || (isEdit.value ? '更新失败' : '新增失败'))
    }
  } catch (error) {
    if (error.message) {
      // 表单验证失败
      return
    }
    console.error('提交表单失败:', error)
    ElMessage.error(isEdit.value ? '更新失败，请重试' : '新增失败，请重试')
  } finally {
    formLoading.value = false
  }
}

// 初始化
onMounted(() => {
  loadCategories()
  loadDynasties()
  loadCollections()
  
  // 检查是否有action=add参数，如果有则打开添加对话框
  if (route.query.action === 'add') {
    showAddDialog()
  }
})

// 监听路由变化，处理添加文物的操作
watch(() => route.query.action, (newAction) => {
  if (newAction === 'add') {
    showAddDialog()
  }
})
</script>

<style scoped>
.admin-collections {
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
  color: #409EFF;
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

.detail-image {
  text-align: center;
}

.detail-image :deep(.el-image) {
  width: 100%;
  height: 300px;
  border-radius: 8px;
}

.detail-info h3 {
  margin: 0 0 20px 0;
  color: #2c3e50;
  font-size: 20px;
}

.info-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 12px;
  margin-bottom: 20px;
}

.info-item {
  display: flex;
  align-items: center;
}

.info-item .label {
  font-weight: 500;
  color: #666;
  margin-right: 8px;
  min-width: 50px;
}

.description {
  border-top: 1px solid #eee;
  padding-top: 15px;
}

.description .label {
  font-weight: 500;
  color: #666;
  display: block;
  margin-bottom: 8px;
}

.description p {
  margin: 0;
  line-height: 1.6;
  color: #333;
}

@media (max-width: 768px) {
  .info-grid {
    grid-template-columns: 1fr;
  }
  
  .stats-row {
    margin-bottom: 15px;
  }
}
</style> 