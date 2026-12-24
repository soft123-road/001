<template>
  <div class="profile-page">
    <div class="container">
      <h1 class="page-title">个人中心</h1>
      
      <div class="profile-content">
        <div class="profile-sidebar">
          <div class="profile-card">
            <div class="profile-avatar">
              <el-avatar :size="100" :src="avatarUrl" />
              <el-button class="avatar-edit-btn" size="small" circle @click="showAvatarDialog">
                <el-icon><Edit /></el-icon>
              </el-button>
            </div>
            <h2 class="profile-name">{{ userStore.user?.name }}</h2>
            <!-- 移除了用户名和邮箱的显示 -->
          </div>
          
          <el-menu
            :default-active="activeTab"
            class="profile-menu"
            @select="handleTabChange"
          >
            <el-menu-item index="account">
              <el-icon><User /></el-icon>
              <span>账号信息</span>
            </el-menu-item>
            <el-menu-item index="favorites">
              <el-icon><Star /></el-icon>
              <span>我的收藏</span>
            </el-menu-item>
            <el-menu-item index="reservations">
              <el-icon><Calendar /></el-icon>
              <span>预约记录</span>
            </el-menu-item>
            <el-menu-item index="notifications">
              <el-icon><Bell /></el-icon>
              <span>消息通知</span>
            </el-menu-item>
            <el-menu-item index="settings">
              <el-icon><Setting /></el-icon>
              <span>账号设置</span>
            </el-menu-item>
          </el-menu>
        </div>
        
        <div class="profile-main">
          <!-- 账号信息 -->
          <div v-show="activeTab === 'account'" class="profile-section">
            <h2 class="section-title">账号信息</h2>
            
            <el-form 
              :model="accountForm"
              label-position="top"
              class="account-form"
              :rules="accountFormRules"
              ref="accountFormRef"
            >
              <el-form-item label="姓名" prop="name">
                <el-input 
                  v-model="accountForm.name" 
                  size="large"
                  prefix-icon="User"
                  placeholder="请输入您的姓名"
                  clearable
                />
              </el-form-item>
              
              <el-form-item label="用户名" prop="username">
                <el-input 
                  v-model="accountForm.username" 
                  size="large"
                  prefix-icon="Avatar"
                  placeholder="用户名不可修改"
                  disabled 
                />
              </el-form-item>
              
              <el-form-item label="邮箱" prop="email">
                <el-input 
                  v-model="accountForm.email" 
                  size="large"
                  prefix-icon="Message"
                  placeholder="请输入邮箱地址"
                  clearable
                />
              </el-form-item>
              
              <!-- 移除了手机号字段 -->
              
              <el-form-item class="form-actions">
                <el-button 
                  type="primary" 
                  size="large"
                  @click="handleAccountFormSubmit"
                  :loading="accountFormLoading"
                >
                  <el-icon><Check /></el-icon>
                  保存修改
                </el-button>
                <el-button 
                  size="large"
                  @click="resetAccountForm"
                >
                  <el-icon><Delete /></el-icon>
                  清空
                </el-button>
                <el-button 
                  size="large"
                  @click="restoreOriginalData"
                >
                  <el-icon><RefreshLeft /></el-icon>
                  恢复
                </el-button>
              </el-form-item>
            </el-form>
          </div>
          
          <!-- 我的收藏 -->
          <div v-show="activeTab === 'favorites'" class="profile-section">
            <h2 class="section-title">我的收藏</h2>
            
            <el-tabs v-model="favoritesTab">
              <el-tab-pane label="收藏的藏品" name="collections">
                <div v-if="favoriteCollections.length > 0" class="collection-grid">
                  <el-card 
                    v-for="collection in favoriteCollections" 
                    :key="collection.id" 
                    class="collection-card"
                    shadow="hover"
                  >
                    <div class="collection-card-content">
                      <div class="collection-card-image">
                        <img :src="collection.image" :alt="collection.name" />
                      </div>
                      <div class="collection-card-info">
                        <h3>{{ collection.name }}</h3>
                        <p class="collection-card-category">{{ collection.category }}</p>
                        <p class="collection-card-date">收藏于: {{ formatCollectionDate(collection.addedAt) }}</p>
                        <div class="collection-card-actions">
                          <el-button 
                            type="danger" 
                            size="small" 
                            @click="removeCollectionFromFavorites(collection)"
                          >
                            <el-icon><Delete /></el-icon>
                            取消收藏
                          </el-button>
                          <el-button 
                            type="primary" 
                            size="small" 
                            @click="router.push(`/collection/${collection.id}`)"
                          >
                            <el-icon><View /></el-icon>
                            查看详情
                          </el-button>
                        </div>
                      </div>
                    </div>
                  </el-card>
                </div>
                <el-empty v-else description="暂无收藏的藏品" />
              </el-tab-pane>
              
              <el-tab-pane label="收藏的展览" name="exhibitions">
                <div v-if="favoriteExhibitions.length > 0" class="collection-grid">
                  <el-card 
                    v-for="exhibition in favoriteExhibitions" 
                    :key="exhibition.id" 
                    class="collection-card"
                    shadow="hover"
                  >
                    <div class="collection-card-content">
                      <div class="collection-card-image">
                        <img :src="exhibition.image" :alt="exhibition.title" />
                      </div>
                      <div class="collection-card-info">
                        <h3>{{ exhibition.title }}</h3>
                        <p class="collection-card-category">{{ formatExhibitionDate(exhibition) }}</p>
                        <p class="collection-card-date">收藏于: {{ formatCollectionDate(exhibition.addedAt) }}</p>
                        <div class="collection-card-actions">
                          <el-button 
                            type="danger" 
                            size="small" 
                            @click="removeExhibitionFromFavorites(exhibition)"
                          >
                            <el-icon><Delete /></el-icon>
                            取消收藏
                          </el-button>
                          <el-button 
                            type="primary" 
                            size="small" 
                            @click="router.push(`/exhibition/${exhibition.id}`)"
                          >
                            <el-icon><View /></el-icon>
                            查看详情
                          </el-button>
                        </div>
                      </div>
                    </div>
                  </el-card>
                </div>
                <el-empty v-else description="暂无收藏的展览" />
              </el-tab-pane>
            </el-tabs>
          </div>
          
          <!-- 预约记录 -->
          <div v-show="activeTab === 'reservations'" class="profile-section">
            <h2 class="section-title">预约记录</h2>
            
            <el-tabs v-model="reservationsTab">
              <el-tab-pane label="即将参观" name="upcoming">
                <div v-if="upcomingReservations.length > 0" class="reservations-list">
                  <el-card 
                    v-for="reservation in upcomingReservations" 
                    :key="reservation.id" 
                    class="reservation-card"
                    shadow="hover"
                  >
                    <div class="reservation-content">
                      <div class="reservation-image">
                        <img :src="reservation.exhibitionImage" :alt="reservation.exhibitionTitle" />
                      </div>
                      <div class="reservation-info">
                        <h3 class="reservation-title">{{ reservation.exhibitionTitle }}</h3>
                        <div class="reservation-details">
                          <p><el-icon><Calendar /></el-icon> 预约日期：{{ formatDate(reservation.date || reservation.reservationDate) }}</p>
                          <p><el-icon><User /></el-icon> 参观人数：{{ reservation.visitors }} 人</p>
                          <p>
                            <el-icon><InfoFilled /></el-icon> 状态：
                            <el-tag :type="getReservationStatusType(reservation.status)">
                              {{ getReservationStatusText(reservation.status) }}
                            </el-tag>
                          </p>
                        </div>
                        <div class="reservation-actions">
                          <el-button 
                            v-if="reservation.status !== 'cancelled'"
                            type="danger" 
                            size="small" 
                            @click="cancelReservation(reservation)"
                          >
                            取消预约
                          </el-button>
                          <el-tag v-else type="danger" size="small" class="cancelled-tag">
                            已取消
                          </el-tag>
                          <el-button 
                            type="primary" 
                            size="small" 
                            @click="router.push(`/exhibition/${reservation.exhibitionId}`)"
                          >
                            查看展览
                          </el-button>
                        </div>
                      </div>
                    </div>
                  </el-card>
                </div>
                <el-empty v-else description="暂无即将参观的预约" />
              </el-tab-pane>
              
              <el-tab-pane label="历史记录" name="history">
                <div v-if="pastReservations.length > 0" class="reservations-list">
                  <el-card 
                    v-for="reservation in pastReservations" 
                    :key="reservation.id" 
                    class="reservation-card"
                    shadow="hover"
                  >
                    <div class="reservation-content">
                      <div class="reservation-image">
                        <img :src="reservation.exhibitionImage" :alt="reservation.exhibitionTitle" />
                      </div>
                      <div class="reservation-info">
                        <h3 class="reservation-title">{{ reservation.exhibitionTitle }}</h3>
                        <div class="reservation-details">
                          <p><el-icon><Calendar /></el-icon> 参观日期：{{ formatDate(reservation.date || reservation.reservationDate) }}</p>
                          <p><el-icon><User /></el-icon> 参观人数：{{ reservation.visitors }} 人</p>
                        </div>
                        <div class="reservation-actions">
                          <el-button 
                            type="primary" 
                            size="small" 
                            @click="router.push(`/exhibition/${reservation.exhibitionId}`)"
                          >
                            查看展览
                          </el-button>
                        </div>
                      </div>
                    </div>
                  </el-card>
                </div>
                <el-empty v-else description="暂无历史预约记录" />
              </el-tab-pane>
            </el-tabs>
          </div>
          
          <!-- 消息通知 -->
          <div v-show="activeTab === 'notifications'" class="profile-section">
            <h2 class="section-title">消息通知</h2>
            
            <el-empty description="暂无消息通知" />
          </div>
          
          <!-- 账号设置 -->
          <div v-show="activeTab === 'settings'" class="profile-section">
            <h2 class="section-title">账号设置</h2>
            
            <div class="settings-section">
              <h3>密码设置</h3>
              <el-form 
                :model="passwordForm"
                label-position="top"
                @submit.prevent="handlePasswordUpdate"
              >
                <el-form-item label="当前密码">
                  <el-input 
                    v-model="passwordForm.currentPassword"
                    type="password" 
                    show-password
                  />
                </el-form-item>
                
                <el-form-item label="新密码">
                  <el-input 
                    v-model="passwordForm.newPassword"
                    type="password" 
                    show-password
                  />
                </el-form-item>
                
                <el-form-item label="确认新密码">
                  <el-input 
                    v-model="passwordForm.confirmPassword"
                    type="password" 
                    show-password
                  />
                </el-form-item>
                
                <el-form-item>
                  <el-button type="primary" @click="handlePasswordUpdate">修改密码</el-button>
                </el-form-item>
              </el-form>
            </div>
            
            <div class="settings-section">
              <h3>通知设置</h3>
              <div class="notification-settings">
                <el-switch
                  v-model="notificationSettings.email"
                  active-text="邮件通知"
                />
                <el-switch
                  v-model="notificationSettings.sms"
                  active-text="短信通知"
                />
                <el-switch
                  v-model="notificationSettings.push"
                  active-text="APP推送"
                />
              </div>
            </div>
            
            <div class="settings-section danger-zone">
              <h3>危险操作</h3>
              <el-button type="danger" @click="handleDeleteAccount">注销账号</el-button>
            </div>
          </div>
        </div>
      </div>
    </div>
    
    <!-- 取消预约确认对话框 -->
    <el-dialog
      v-model="cancelReservationDialog"
      title="取消预约确认"
      width="400px"
      center
    >
      <div class="cancel-reservation-content">
        <p>您确定要取消 <strong>{{ selectedReservation?.exhibitionTitle }}</strong> 的预约吗？</p>
        <p>预约日期：{{ selectedReservation ? formatDate(selectedReservation.date || selectedReservation.reservationDate) : '' }}</p>
      </div>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="cancelReservationDialog = false">取消</el-button>
          <el-button type="danger" @click="confirmCancelReservation">确定取消预约</el-button>
        </span>
      </template>
    </el-dialog>
    
    <!-- 头像设置对话框 -->
    <el-dialog
      v-model="avatarDialogVisible"
      title="设置头像"
      width="500px"
      center
    >
      <div class="avatar-url-container">
        <div class="avatar-preview">
          <el-avatar :size="120" :src="avatarPreviewUrl || avatarUrl" />
        </div>
        
        <el-form :model="avatarForm" label-position="top">
          <el-form-item label="头像URL地址">
            <el-input 
              v-model="avatarForm.url" 
              placeholder="请输入头像图片URL地址"
              @input="handleAvatarUrlChange"
            />
          </el-form-item>
          <el-form-item>
            <div class="url-tips">
              <p>请输入有效的图片URL地址，支持jpg、png、gif等格式</p>
              <p>建议图片尺寸为正方形，文件大小不超过2MB</p>
            </div>
          </el-form-item>
        </el-form>
        
        <div class="avatar-upload-actions">
          <el-button @click="cancelAvatarEdit">取消</el-button>
          <el-button type="primary" @click="saveAvatar" :disabled="!avatarForm.url">保存</el-button>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted, computed, nextTick, watchEffect, watch } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { User, Star, Calendar, Bell, Setting, Edit, Delete, View, InfoFilled, Picture, Avatar, Message, Check, RefreshLeft } from '@element-plus/icons-vue'
import { useUserStore } from '@/stores/user'
import { useCollectionsStore } from '@/stores/collections'
import { useExhibitionsStore } from '@/stores/exhibitions'
import CollectionCard from '@/components/collection/CollectionCard.vue'
import ExhibitionCard from '@/components/exhibition/ExhibitionCard.vue'

const router = useRouter()
const route = useRoute()
const userStore = useUserStore()
const collectionsStore = useCollectionsStore()
const exhibitionsStore = useExhibitionsStore()

// 使用本地变量存储活动标签，不再依赖URL参数
const activeTab = ref('account')
const favoritesTab = ref('collections')
const reservationsTab = ref('upcoming')
const cancelReservationDialog = ref(false)
const selectedReservation = ref(null)
const accountFormLoading = ref(false)
const accountFormRef = ref(null)

// 头像相关的变量
const avatarDialogVisible = ref(false)
const avatarPreviewUrl = ref('')
const avatarForm = reactive({
  url: ''
})

// 表单数据
const accountForm = reactive({
  name: '',
  username: '',
  email: ''
  // 移除了phone字段
})

const passwordForm = reactive({
  currentPassword: '',
  newPassword: '',
  confirmPassword: ''
})

const notificationSettings = reactive({
  email: true,
  sms: false,
  push: true
})

// 账号表单验证规则
const accountFormRules = {
  name: [
    { required: true, message: '请输入姓名', trigger: 'blur' },
    { min: 2, max: 20, message: '姓名长度应为2-20个字符', trigger: 'blur' }
  ],
  email: [
    { required: true, message: '请输入邮箱地址', trigger: 'blur' },
    { type: 'email', message: '请输入正确的邮箱格式', trigger: 'blur' }
  ]
}

// 从用户存储获取收藏数据
const favoriteCollections = computed(() => userStore.favoriteCollections)
const favoriteExhibitions = computed(() => userStore.favoriteExhibitions)

// 预约记录
const reservations = computed(() => userStore.exhibitionReservations)
const upcomingReservations = computed(() => {
  const now = new Date();
  return reservations.value.filter(res => {
    const resDate = new Date(res.date);
    return resDate >= now;
  }).sort((a, b) => new Date(a.date) - new Date(b.date));
});

const pastReservations = computed(() => {
  const now = new Date();
  return reservations.value.filter(res => {
    const resDate = new Date(res.date);
    return resDate < now;
  }).sort((a, b) => new Date(b.date) - new Date(a.date));
});

// 计算属性，获取当前的头像URL
const avatarUrl = computed(() => {
  return userStore.user?.avatar || 'https://tse3.mm.bing.net/th/id/OIP.X4GUZXZNfKzzmfMGh_8dlwAAAA?rs=1&pid=ImgDetMain&o=7&rm=3'
})

// 简化的标签切换函数，不再修改URL
function handleTabChange(tab) {
  activeTab.value = tab;
}

function handleDeleteAccount() {
  ElMessageBox.confirm('确定要注销账号吗？注销后将无法恢复，所有数据将被删除！', '危险操作', {
    confirmButtonText: '确定注销',
    cancelButtonText: '取消',
    type: 'error',
    dangerouslyUseHTMLString: true,
    message: '<strong>警告：</strong>注销账号后，您的所有数据将被永久删除，且无法恢复！<br/>请确认您要执行此操作。'
  }).then(async () => {
    try {
      const result = await userStore.deleteAccount();
      
      if (result.success) {
        ElMessage({
          message: result.message,
          type: 'success'
        });
        
        // 跳转到首页
        router.push('/');
      } else {
        ElMessage({
          message: result.message,
          type: 'error'
        });
      }
    } catch (error) {
      console.error('注销账号失败:', error);
      ElMessage({
        message: '注销账号失败，请重试',
        type: 'error'
      });
    }
  }).catch(() => {})
}

function removeCollectionFromFavorites(collection) {
  ElMessageBox.confirm('确定要移除这个收藏吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      const result = await userStore.toggleCollectionFavorite(collection)
      ElMessage({
        message: result.message,
        type: result.success ? 'success' : 'error'
      })
    } catch (error) {
      console.error('移除收藏失败:', error)
      ElMessage({
        message: '操作失败，请重试',
        type: 'error'
      })
    }
  }).catch(() => {})
}

function removeExhibitionFromFavorites(exhibition) {
  ElMessageBox.confirm('确定要移除这个收藏吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      const result = await userStore.toggleExhibitionFavorite(exhibition)
      ElMessage({
        message: result.message,
        type: result.success ? 'success' : 'error'
      })
    } catch (error) {
      console.error('移除收藏失败:', error)
      ElMessage({
        message: '操作失败，请重试',
        type: 'error'
      })
    }
  }).catch(() => {})
}

function cancelReservation(reservation) {
  selectedReservation.value = reservation;
  cancelReservationDialog.value = true;
}

async function confirmCancelReservation() {
  if (selectedReservation.value) {
    try {
      const result = await userStore.cancelExhibitionReservation(selectedReservation.value.id);
      cancelReservationDialog.value = false;
      ElMessage({
        message: result.message,
        type: result.success ? 'success' : 'error'
      });
      selectedReservation.value = null;
    } catch (error) {
      console.error('取消预约失败:', error);
      ElMessage({
        message: '取消预约失败，请重试',
        type: 'error'
      });
    }
  }
}

function formatDate(dateString) {
  const date = new Date(dateString);
  return date.toLocaleDateString('zh-CN', {
    year: 'numeric',
    month: 'numeric',
    day: 'numeric',
    hour: '2-digit',
    minute: '2-digit'
  });
}

function formatCollectionDate(dateString) {
  if (!dateString) return '-';
  const date = new Date(dateString);
  return date.toLocaleDateString('zh-CN', {
    year: 'numeric',
    month: 'numeric',
    day: 'numeric'
  });
}

function formatExhibitionDate(exhibition) {
  if (exhibition.endDate === '长期') {
    return '常设展览';
  }
  
  const formatDateSimple = (dateString) => {
    const date = new Date(dateString);
    return date.toLocaleDateString('zh-CN', {
      year: 'numeric',
      month: 'numeric',
      day: 'numeric'
    });
  };
  
  return `${formatDateSimple(exhibition.startDate)} - ${formatDateSimple(exhibition.endDate)}`;
}

// 获取预约状态对应的标签类型
function getReservationStatusType(status) {
  switch (status) {
    case 'confirmed':
      return 'success';
    case 'cancelled':
      return 'danger';
    default:
      return 'info';
  }
}

// 获取预约状态文本
function getReservationStatusText(status) {
  switch (status) {
    case 'confirmed':
      return '已确认';
    case 'cancelled':
      return '已取消';
    default:
      return '待确认';
  }
}

// 添加处理账户表单提交的函数
async function handleAccountFormSubmit() {
  if (!accountFormRef.value) return
  
  try {
    // 验证表单
    await accountFormRef.value.validate()
    
    accountFormLoading.value = true
    
    // 使用 userStore 的 updateUserInfo 方法更新用户信息
    const result = await userStore.updateUserInfo({
      name: accountForm.name,
      email: accountForm.email
      // 移除了phone字段
    });
    
    if (result.success) {
      ElMessage({
        message: '用户信息已更新',
        type: 'success',
        duration: 3000
      });
    } else {
      ElMessage({
        message: result.message || '更新失败，请重试',
        type: 'error'
      });
    }
  } catch (error) {
    if (error === false) {
      // 表单验证失败
      ElMessage({
        message: '请检查输入内容',
        type: 'warning'
      });
    } else {
      console.error('更新用户信息失败:', error);
      ElMessage({
        message: '更新失败，请重试',
        type: 'error'
      });
    }
  } finally {
    accountFormLoading.value = false
  }
}

// 重置账号表单 - 清空输入框内容
function resetAccountForm() {
  // 清空表单内容
  accountForm.name = '';
  accountForm.email = '';
  // 用户名保持原值，因为不可修改
  accountForm.username = userStore.user?.username || '';
  
  // 清除验证状态
  if (accountFormRef.value) {
    accountFormRef.value.clearValidate()
  }
  
  ElMessage({
    message: '表单已清空',
    type: 'info'
  });
}

// 恢复原始数据
function restoreOriginalData() {
  if (userStore.user) {
    accountForm.name = userStore.user.name || '';
    accountForm.username = userStore.user.username || '';
    accountForm.email = userStore.user.email || '';
  }
  
  // 清除验证状态
  if (accountFormRef.value) {
    accountFormRef.value.clearValidate()
  }
  
  ElMessage({
    message: '已恢复为原始数据',
    type: 'info'
  });
}

// 添加处理密码更新的函数
async function handlePasswordUpdate() {
  // 简单校验
  if (!passwordForm.currentPassword) {
    ElMessage.warning('请输入当前密码');
    return;
  }
  
  if (!passwordForm.newPassword) {
    ElMessage.warning('请输入新密码');
    return;
  }
  
  if (passwordForm.newPassword !== passwordForm.confirmPassword) {
    ElMessage.error('两次输入的新密码不一致');
    return;
  }
  
  if (passwordForm.newPassword.length < 6) {
    ElMessage.error('新密码长度不能少于6位');
    return;
  }
  
  try {
    const result = await userStore.changePassword({
      currentPassword: passwordForm.currentPassword,
      newPassword: passwordForm.newPassword,
      confirmPassword: passwordForm.confirmPassword
    });
    
    if (result.success) {
      ElMessage({
        message: result.message,
        type: 'success'
      });
      
      // 重置表单
      passwordForm.currentPassword = '';
      passwordForm.newPassword = '';
      passwordForm.confirmPassword = '';
    } else {
      ElMessage({
        message: result.message,
        type: 'error'
      });
    }
  } catch (error) {
    console.error('修改密码失败:', error);
    ElMessage({
      message: '修改密码失败，请重试',
      type: 'error'
    });
  }
}

// 显示头像设置对话框
function showAvatarDialog() {
  avatarForm.url = userStore.user?.avatar || ''
  avatarPreviewUrl.value = avatarForm.url
  avatarDialogVisible.value = true
}

// 处理头像URL变化
function handleAvatarUrlChange() {
  // 防抖处理，避免频繁更新预览
  clearTimeout(window.avatarPreviewTimeout)
  window.avatarPreviewTimeout = setTimeout(() => {
    if (avatarForm.url && isValidUrl(avatarForm.url)) {
      avatarPreviewUrl.value = avatarForm.url
    } else {
      avatarPreviewUrl.value = ''
    }
  }, 500)
}

// 验证URL是否有效
function isValidUrl(string) {
  try {
    new URL(string)
    return true
  } catch (_) {
    return false
  }
}

// 取消头像编辑
function cancelAvatarEdit() {
  avatarDialogVisible.value = false
  avatarForm.url = ''
  avatarPreviewUrl.value = ''
}

// 保存头像
async function saveAvatar() {
  if (!avatarForm.url) {
    ElMessage.error('请输入头像URL地址')
    return
  }
  
  if (!isValidUrl(avatarForm.url)) {
    ElMessage.error('请输入有效的URL地址')
    return
  }
  
  try {
    // 更新用户头像
    const result = await userStore.updateAvatar(avatarForm.url)
    
    ElMessage({
      message: result.message,
      type: result.success ? 'success' : 'error'
    })
    
    if (result.success) {
      // 关闭对话框并清理状态
      avatarDialogVisible.value = false
      avatarForm.url = ''
      avatarPreviewUrl.value = ''
    }
  } catch (error) {
    console.error('保存头像失败:', error)
    ElMessage({
      message: '保存头像失败，请重试',
      type: 'error'
    })
  }
}

// 当组件挂载时，从路由参数初始化标签，但不再在导航时更新URL
onMounted(async () => {
  // 仅在初始加载时检查URL参数
  if (route.query.tab && ['account', 'favorites', 'reservations', 'notifications', 'settings'].includes(route.query.tab)) {
    activeTab.value = route.query.tab.toString();
  }
  
  // 填充账户表单
  if (userStore.user) {
    accountForm.name = userStore.user.name || '';
    accountForm.username = userStore.user.username || '';
    accountForm.email = userStore.user.email || '';
    // 移除了phone字段的初始化
  }
  
  // 如果用户已登录，加载用户数据
  if (userStore.isLoggedIn) {
    try {
      // 直接调用各个加载方法
      await Promise.all([
        userStore.loadFavoriteCollections(),
        userStore.loadFavoriteExhibitions(),
        userStore.loadReservations()
      ]);
    } catch (error) {
      console.error('加载用户数据失败:', error);
    }
  }
})
</script>

<style scoped>
.profile-page {
  padding: 2rem 0 4rem;
}

.page-title {
  margin-bottom: 2rem;
  color: var(--primary-color);
}

.profile-content {
  display: grid;
  grid-template-columns: 300px 1fr;
  gap: 2rem;
}

.profile-sidebar {
  display: flex;
  flex-direction: column;
  gap: 1.5rem;
}

.profile-card {
  background-color: var(--white);
  border-radius: 8px;
  padding: 2rem;
  text-align: center;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
}

.profile-avatar {
  position: relative;
  display: inline-block;
  margin-bottom: 1.5rem;
}

.avatar-edit-btn {
  position: absolute;
  bottom: 0;
  right: 0;
  background-color: var(--primary-color);
  color: white;
  border: 2px solid white;
}

.profile-name {
  font-size: 1.5rem;
  margin-bottom: 0.5rem;
  color: var(--text-color);
}

.profile-username {
  color: var(--text-light);
  margin-bottom: 0.5rem;
}

.profile-email {
  color: var(--text-light);
  font-size: 0.9rem;
}

.profile-menu {
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
}

.profile-menu :deep(.el-menu-item) {
  display: flex;
  align-items: center;
  gap: 0.8rem;
  height: 50px;
}

.profile-menu :deep(.el-menu-item.is-active) {
  color: var(--primary-color);
  background-color: rgba(107, 26, 35, 0.1);
}

.profile-main {
  background-color: var(--white);
  border-radius: 8px;
  padding: 2rem;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
}

.section-title {
  font-size: 1.5rem;
  margin-bottom: 1.5rem;
  color: var(--primary-color);
  padding-bottom: 0.8rem;
  border-bottom: 1px solid var(--border-color);
}

.account-form {
  max-width: 600px;
}

.account-form :deep(.el-form-item__label) {
  font-weight: 600;
  color: var(--primary-color);
  font-size: 14px;
}

.account-form :deep(.el-input__wrapper) {
  border-radius: 8px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  transition: all 0.3s ease;
}

.account-form :deep(.el-input__wrapper:hover) {
  box-shadow: 0 2px 8px rgba(107, 26, 35, 0.15);
}

.account-form :deep(.el-input.is-focus .el-input__wrapper) {
  box-shadow: 0 0 0 2px rgba(107, 26, 35, 0.2);
}

.account-form :deep(.el-input.is-disabled .el-input__wrapper) {
  background-color: #f5f5f5;
  border-color: #e0e0e0;
}

.form-actions {
  margin-top: 2rem;
  margin-bottom: 0;
}

.form-actions :deep(.el-form-item__content) {
  display: flex;
  gap: 12px;
  flex-wrap: wrap;
}

.form-actions .el-button {
  border-radius: 8px;
  font-weight: 500;
  padding: 12px 24px;
  transition: all 0.3s ease;
}

.form-actions .el-button--primary {
  background: linear-gradient(135deg, var(--primary-color), #8B1538);
  border: none;
}

.form-actions .el-button--primary:hover {
  background: linear-gradient(135deg, #8B1538, var(--primary-color));
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(107, 26, 35, 0.3);
}

.settings-section {
  margin-bottom: 2rem;
  padding-bottom: 2rem;
  border-bottom: 1px solid var(--border-color);
}

.settings-section:last-child {
  margin-bottom: 0;
  padding-bottom: 0;
  border-bottom: none;
}

.settings-section h3 {
  font-size: 1.2rem;
  margin-bottom: 1rem;
  color: var(--text-color);
}

.notification-settings {
  display: flex;
  flex-direction: column;
  gap: 1rem;
}

.danger-zone {
  display: flex;
  flex-direction: column;
  gap: 1rem;
  align-items: flex-start;
}

.danger-zone .el-button {
  width: auto;
}

/* 收藏列表样式 */
.collection-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 1.5rem;
}

.collection-card {
  height: 100%;
  transition: transform 0.3s;
}

.collection-card:hover {
  transform: translateY(-5px);
}

.collection-card-content {
  display: flex;
  flex-direction: column;
  height: 100%;
}

.collection-card-image {
  height: 180px;
  overflow: hidden;
  border-radius: 4px;
  margin-bottom: 1rem;
}

.collection-card-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.collection-card-info {
  display: flex;
  flex-direction: column;
  flex: 1;
}

.collection-card-info h3 {
  font-size: 1.2rem;
  margin-bottom: 0.5rem;
  color: var(--primary-color);
}

.collection-card-category {
  color: var(--text-color);
  font-weight: 500;
  margin-bottom: 0.5rem;
}

.collection-card-date {
  color: var(--text-light);
  font-size: 0.9rem;
  margin-bottom: 1rem;
}

.collection-card-actions {
  display: flex;
  gap: 0.5rem;
  margin-top: auto;
}

/* 预约记录样式 */
.reservations-list {
  display: flex;
  flex-direction: column;
  gap: 1rem;
}

.reservation-card {
  transition: transform 0.3s;
}

.reservation-card:hover {
  transform: translateY(-3px);
}

.reservation-content {
  display: flex;
  gap: 1.5rem;
}

.reservation-image {
  width: 120px;
  height: 120px;
  border-radius: 4px;
  overflow: hidden;
  flex-shrink: 0;
}

.reservation-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.reservation-info {
  flex: 1;
  display: flex;
  flex-direction: column;
}

.reservation-title {
  font-size: 1.2rem;
  margin-bottom: 0.8rem;
  color: var(--primary-color);
}

.reservation-details {
  margin-bottom: 1rem;
}

.reservation-details p {
  display: flex;
  align-items: center;
  gap: 0.5rem;
  margin-bottom: 0.5rem;
  color: var(--text-color);
}

.reservation-actions {
  margin-top: auto;
  display: flex;
  gap: 0.5rem;
  align-items: center;
}

.cancelled-tag {
  font-weight: 500;
}

.cancel-reservation-content {
  text-align: center;
  padding: 1rem 0;
}

.cancel-reservation-content p {
  margin-bottom: 0.5rem;
}

/* 头像设置相关样式 */
.avatar-url-container {
  display: flex;
  flex-direction: column;
  gap: 20px;
  padding: 20px;
}

.avatar-preview {
  display: flex;
  justify-content: center;
  margin-bottom: 20px;
}

.url-tips {
  background-color: #f5f7fa;
  padding: 15px;
  border-radius: 4px;
  border-left: 4px solid #409eff;
}

.url-tips p {
  margin: 0;
  color: #606266;
  font-size: 14px;
  line-height: 1.5;
}

.url-tips p:not(:last-child) {
  margin-bottom: 8px;
}

.avatar-upload-actions {
  display: flex;
  gap: 10px;
  justify-content: flex-end;
}

@media (max-width: 992px) {
  .profile-content {
    grid-template-columns: 1fr;
  }
  
  .profile-card {
    text-align: center;
  }
  
  .collection-grid {
    grid-template-columns: 1fr;
  }
  
  .reservation-content {
    flex-direction: column;
    align-items: center;
  }
  
  .reservation-image {
    width: 100%;
    height: 160px;
  }
  
  .reservation-info {
    text-align: center;
  }
  
  .reservation-actions,
  .collection-card-actions {
    justify-content: center;
  }
}
</style>