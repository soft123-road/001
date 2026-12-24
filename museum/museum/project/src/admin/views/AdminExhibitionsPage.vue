<template>
  <div class="admin-exhibitions">
    <div class="page-header">
      <h1>展览管理</h1>
      <p>管理展览活动信息</p>
    </div>

    <!-- 搜索和筛选 -->
    <el-card class="filter-card">
      <el-row :gutter="20">
        <el-col :xs="24" :sm="10">
          <el-input
            v-model="searchQuery"
            placeholder="搜索展览标题或描述"
            prefix-icon="Search"
            clearable
            @input="handleSearch"
          />
        </el-col>
        <el-col :xs="24" :sm="6">
          <el-select 
            v-model="statusFilter" 
            placeholder="展览状态" 
            clearable 
            @change="handleFilter"
          >
            <el-option label="进行中" value="active" />
            <el-option label="已结束" value="inactive" />
            <el-option label="全部" value="" />
          </el-select>
        </el-col>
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
          <div class="stat-number">{{ loading ? '...' : (pagination.total || exhibitions.length) }}</div>
          <div class="stat-label">总展览数量</div>
        </div>
      </el-col>
      <el-col :xs="12" :sm="6">
        <div class="stat-item">
          <div class="stat-number">{{ loading ? '...' : exhibitions.filter(e => isActive(e)).length }}</div>
          <div class="stat-label">本页进行中</div>
        </div>
      </el-col>
      <el-col :xs="12" :sm="6">
        <div class="stat-item">
          <div class="stat-number">{{ loading ? '...' : Math.ceil((pagination.total || exhibitions.length) / pagination.size) || 1 }}</div>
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

    <!-- 展览列表 -->
    <el-card class="table-card">
      <el-table 
        :data="exhibitions" 
        v-loading="loading" 
        stripe 
        style="width: 100%"
        :default-sort="{ prop: 'id', order: 'descending' }"
      >
        <el-table-column prop="id" label="ID" width="80" sortable />
        
        <el-table-column label="展览图片" width="100">
          <template #default="{ row }">
            <el-avatar :size="50" :src="row.image" shape="square" fit="cover">
              <el-icon><Picture /></el-icon>
            </el-avatar>
          </template>
        </el-table-column>
        
        <el-table-column prop="title" label="展览标题" min-width="200" show-overflow-tooltip />
        
        <el-table-column prop="subtitle" label="副标题" min-width="150" show-overflow-tooltip />
        
        <el-table-column prop="period" label="展览时期" width="120" />
        
        <el-table-column prop="location" label="展厅位置" width="120" />
        
        <el-table-column label="展览状态" width="100">
          <template #default="{ row }">
            <el-tag :type="isActive(row) ? 'success' : 'info'" size="small">
              {{ isActive(row) ? '进行中' : '已结束' }}
            </el-tag>
          </template>
        </el-table-column>
        
        <el-table-column prop="startDate" label="开始日期" width="120" />
        
        <el-table-column prop="endDate" label="结束日期" width="120" />
        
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
          :total="pagination.total || exhibitions.length"
          :page-size="pagination.size"
          :current-page="pagination.current"
          @current-change="handlePageChange"
          :hide-on-single-page="false"
        />
      </div>
    </el-card>

    <!-- 详情对话框 -->
    <el-dialog v-model="detailVisible" title="展览详情" width="900px">
      <div v-if="selectedItem" class="detail-content">
        <el-row :gutter="20">
          <el-col :xs="24" :md="10">
            <div class="detail-image">
              <el-image :src="selectedItem.image" fit="cover" />
            </div>
          </el-col>
          <el-col :xs="24" :md="14">
            <div class="detail-info">
              <h3>{{ selectedItem.title }}</h3>
              <p v-if="selectedItem.subtitle" class="subtitle">{{ selectedItem.subtitle }}</p>
              
              <div class="info-grid">
                <div class="info-item">
                  <span class="label">展览时期：</span>
                  <span>{{ selectedItem.period }}</span>
                </div>
                <div class="info-item">
                  <span class="label">展厅位置：</span>
                  <span>{{ selectedItem.location }}</span>
                </div>
                <div class="info-item">
                  <span class="label">开始日期：</span>
                  <span>{{ selectedItem.startDate }}</span>
                </div>
                <div class="info-item">
                  <span class="label">结束日期：</span>
                  <span>{{ selectedItem.endDate || '未设置' }}</span>
                </div>
                <div class="info-item">
                  <span class="label">状态：</span>
                  <el-tag :type="isActive(selectedItem) ? 'success' : 'info'" size="small">
                    {{ isActive(selectedItem) ? '进行中' : '已结束' }}
                  </el-tag>
                </div>
              </div>
              
              <div class="description">
                <span class="label">展览描述：</span>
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
      :title="isEdit ? '编辑展览' : '新增展览'" 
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
            <el-form-item label="展览标题" prop="title">
              <el-input v-model="formData.title" placeholder="请输入展览标题" />
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12">
            <el-form-item label="副标题" prop="subtitle">
              <el-input v-model="formData.subtitle" placeholder="请输入副标题" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row :gutter="20">
          <el-col :xs="24" :sm="12">
            <el-form-item label="展览时期" prop="period">
              <el-input v-model="formData.period" placeholder="请输入展览时期" />
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12">
            <el-form-item label="展厅位置" prop="location">
              <el-input v-model="formData.location" placeholder="请输入展厅位置" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row :gutter="20">
          <el-col :xs="24" :sm="12">
            <el-form-item label="开始日期" prop="startDate">
              <el-date-picker
                v-model="formData.startDate"
                type="date"
                placeholder="选择开始日期"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12">
            <el-form-item label="结束日期" prop="endDate">
              <el-date-picker
                v-model="formData.endDate"
                type="date"
                placeholder="选择结束日期"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-form-item label="展览图片" prop="image">
          <el-input v-model="formData.image" placeholder="请输入图片URL" />
        </el-form-item>
        
        <el-form-item label="展览描述" prop="description">
          <el-input 
            v-model="formData.description" 
            type="textarea" 
            :rows="4" 
            placeholder="请输入展览描述"
          />
        </el-form-item>
        
        <el-form-item label="展览状态">
          <el-switch 
            v-model="formData.isActive" 
            :active-value="true" 
            :inactive-value="false"
            active-text="进行中" 
            inactive-text="已结束"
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
import { exhibitionApi } from '@/api/exhibition'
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
const exhibitions = ref([])
const searchQuery = ref('')
const statusFilter = ref('')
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
  subtitle: '',
  period: '',
  location: '',
  startDate: null,
  endDate: null,
  image: '',
  description: '',
  isActive: true
})

// 表单验证规则
const formRules = {
  title: [
    { required: true, message: '请输入展览标题', trigger: 'blur' }
  ],
  period: [
    { required: true, message: '请输入展览时期', trigger: 'blur' }
  ],
  location: [
    { required: true, message: '请输入展厅位置', trigger: 'blur' }
  ],
  startDate: [
    { required: true, message: '请选择开始日期', trigger: 'change' }
  ]
}

// 分页信息
const pagination = reactive({
  current: 1,
  size: 5,
  total: 0
})

// 移除activeCount计算属性，直接在模板中计算

// 判断展览是否进行中
const isActive = (exhibition) => {
  return exhibition.isActive === 1 || exhibition.isActive === true
}

// 判断字符串是否是有效的日期格式
const isValidDate = (dateString) => {
  if (!dateString || typeof dateString !== 'string') return false
  // 检查是否是 YYYY-MM-DD 格式
  const dateRegex = /^\d{4}-\d{2}-\d{2}$/
  if (!dateRegex.test(dateString)) return false
  // 检查是否能成功转换为Date对象
  const date = new Date(dateString)
  return date instanceof Date && !isNaN(date) && date.toISOString().slice(0, 10) === dateString
}

// 获取展览列表
const loadExhibitions = async () => {
  loading.value = true
  try {
    const params = {
      page: pagination.current,
      size: pagination.size
    }
    
    if (statusFilter.value === 'active') {
      params.isActive = true
    } else if (statusFilter.value === 'inactive') {
      params.isActive = false
    }

    const response = await exhibitionApi.getExhibitions(params)
    if (response && response.success) {
      // MyBatis-Plus IPage结构处理
      const data = response.data
      exhibitions.value = data.records || data || []
      pagination.total = data.total || 0
    } else {
      ElMessage.error('获取展览列表失败')
    }
  } catch (error) {
    console.error('获取展览列表失败:', error)
    ElMessage.error('获取展览列表失败，请重试')
  } finally {
    loading.value = false
  }
}

// 搜索处理
const handleSearch = async () => {
  if (searchQuery.value.trim()) {
    try {
      loading.value = true
      const response = await exhibitionApi.searchExhibitions(searchQuery.value)
      if (response.success) {
        exhibitions.value = response.data || []
        pagination.total = exhibitions.value.length
      }
    } catch (error) {
      console.error('搜索失败:', error)
      ElMessage.error('搜索失败')
    } finally {
      loading.value = false
    }
  } else {
    loadExhibitions()
  }
}

// 筛选处理
const handleFilter = () => {
  pagination.current = 1
  loadExhibitions()
}

// 分页处理
const handlePageChange = (page) => {
  pagination.current = page
  loadExhibitions()
}

// 移除分页大小处理（固定每页5条）

// 刷新数据
const refreshData = () => {
  searchQuery.value = ''
  statusFilter.value = ''
  pagination.current = 1
  loadExhibitions()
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
    subtitle: item.subtitle || '',
    period: item.period || '',
    location: item.location || '',
    startDate: item.startDate ? new Date(item.startDate) : null,
    endDate: item.endDate && isValidDate(item.endDate) ? new Date(item.endDate) : null,
    image: item.image || '',
    description: item.description || '',
    isActive: item.isActive
  })
  
  selectedItem.value = item
  formVisible.value = true
}

// 删除项目
const deleteItem = async (item) => {
  try {
    await ElMessageBox.confirm(
      `确定要删除展览"${item.title}"吗？`,
      '删除确认',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning',
      }
    )
    
    const response = await exhibitionApi.deleteExhibition(item.id)
    if (response.success) {
      ElMessage.success('删除成功')
      loadExhibitions()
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
    
    // 准备提交数据，将日期对象转换为字符串
    const submitData = {
      ...formData,
      startDate: formData.startDate ? formData.startDate.toISOString().split('T')[0] : null,
      endDate: formData.endDate ? formData.endDate.toISOString().split('T')[0] : ''
    }
    
    let response
    if (isEdit.value) {
      response = await exhibitionApi.updateExhibition(selectedItem.value.id, submitData)
    } else {
      response = await exhibitionApi.addExhibition(submitData)
    }
    
    if (response.success) {
      ElMessage.success(isEdit.value ? '更新成功' : '添加成功')
      formVisible.value = false
      loadExhibitions()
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
    subtitle: '',
    period: '',
    location: '',
    startDate: null,
    endDate: null,
    image: '',
    description: '',
    isActive: true
  })
  
  selectedItem.value = null
}

// 初始化
onMounted(() => {
  loadExhibitions()
  
  // 检查是否有action=add参数，如果有则打开添加对话框
  if (route.query.action === 'add') {
    showAddDialog()
  }
})

// 监听路由变化，处理添加展览的操作
watch(() => route.query.action, (newAction) => {
  if (newAction === 'add') {
    showAddDialog()
  }
})
</script>

<style scoped>
.admin-exhibitions {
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
  color: #67C23A;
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
  margin: 0 0 10px 0;
  color: #2c3e50;
  font-size: 20px;
}

.subtitle {
  color: #666;
  margin-bottom: 20px;
  font-size: 16px;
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
  min-width: 80px;
}

.description {
  border-top: 1px solid #eee;
  padding-top: 15px;
  margin-top: 15px;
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
}
</style> 