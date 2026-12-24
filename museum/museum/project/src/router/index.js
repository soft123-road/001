import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '@/stores/user'
import { useAdminStore } from '@/stores/admin'

const routes = [
  {
    path: '/',
    name: 'Home',
    component: () => import('@/views/HomePage.vue'),
    meta: { title: '首页 - 中国国家博物馆' }
  },
  {
    path: '/collections',
    name: 'Collections',
    component: () => import('@/views/CollectionsPage.vue'),
    meta: { title: '馆藏精品 - 中国国家博物馆' }
  },
  {
    path: '/collection/:id',
    name: 'CollectionDetail',
    component: () => import('@/views/CollectionDetailPage.vue'),
    meta: { title: '藏品详情 - 中国国家博物馆' }
  },
  {
    path: '/exhibitions',
    name: 'Exhibitions',
    component: () => import('@/views/ExhibitionsPage.vue'),
    meta: { title: '展览 - 中国国家博物馆' }
  },
  {
    path: '/exhibition/:id',
    name: 'ExhibitionDetail',
    component: () => import('@/views/ExhibitionDetailPage.vue'),
    meta: { title: '展览详情 - 中国国家博物馆' }
  },
  {
    path: '/about',
    name: 'About',
    component: () => import('@/views/AboutPage.vue'),
    meta: { title: '关于我们 - 中国国家博物馆' }
  },
  {
    path: '/conservation',
    name: 'Conservation',
    component: () => import('@/views/ConservationPage.vue'),
    meta: { title: '保护修复 - 中国国家博物馆' }
  },
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/LoginPage.vue'),
    meta: { title: '登录 - 中国国家博物馆' }
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('@/views/RegisterPage.vue'),
    meta: { title: '注册 - 中国国家博物馆' }
  },
  {
    path: '/forgot-password',
    name: 'ForgotPassword',
    component: () => import('@/views/ForgotPasswordPage.vue'),
    meta: { title: '忘记密码 - 中国国家博物馆' }
  },
  {
    path: '/user',
    name: 'UserProfile',
    component: () => import('@/views/UserProfilePage.vue'),
    meta: { title: '个人中心 - 中国国家博物馆', requiresAuth: true }
  },
  {
    path: '/search',
    name: 'Search',
    component: () => import('@/views/SearchPage.vue'),
    meta: { title: '搜索结果 - 中国国家博物馆' }
  },
  {
    path: '/news',
    name: 'News',
    component: () => import('@/views/NewsPage.vue'),
    meta: { title: '最新动态 - 中国国家博物馆' }
  },
  {
    path: '/news/:id',
    name: 'NewsDetail',
    component: () => import('@/views/NewsDetailPage.vue'),
    meta: { title: '新闻详情 - 中国国家博物馆' }
  },
  // 管理员端路由
  {
    path: '/admin/login',
    name: 'AdminLogin',
    component: () => import('@/admin/views/AdminLoginPage.vue'),
    meta: { title: '管理员登录 - 博物馆管理系统' }
  },
  {
    path: '/admin',
    component: () => import('@/admin/components/AdminLayout.vue'),
    meta: { requiresAdminAuth: true },
    children: [
      {
        path: '',
        redirect: '/admin/dashboard'
      },
      {
        path: 'dashboard',
        name: 'AdminDashboard',
        component: () => import('@/admin/views/AdminDashboard.vue'),
        meta: { title: '数据看板 - 管理后台', requiresAdminAuth: true }
      },
      {
        path: 'profile',
        name: 'AdminProfile',
        component: () => import('@/admin/views/AdminProfilePage.vue'),
        meta: { title: '个人中心 - 管理后台', requiresAdminAuth: true }
      },
      // 管理功能路由
      {
        path: 'collections',
        name: 'AdminCollections',
        component: () => import('@/admin/views/AdminCollectionsPage.vue'),
        meta: { title: '文物管理 - 管理后台', requiresAdminAuth: true }
      },
      {
        path: 'exhibitions',
        name: 'AdminExhibitions', 
        component: () => import('@/admin/views/AdminExhibitionsPage.vue'),
        meta: { title: '展览管理 - 管理后台', requiresAdminAuth: true }
      },
      {
        path: 'news',
        name: 'AdminNews',
        component: () => import('@/admin/views/AdminNewsPage.vue'),
        meta: { title: '新闻管理 - 管理后台', requiresAdminAuth: true }
      },
      {
        path: 'reservations',
        name: 'AdminReservations',
        component: () => import('@/admin/views/AdminReservationsPage.vue'),
        meta: { title: '预约管理 - 管理后台', requiresAdminAuth: true }
      },
      {
        path: 'users',
        name: 'AdminUsers',
        component: () => import('@/admin/views/AdminUsersPage.vue'),
        meta: { title: '用户管理 - 管理后台', requiresAdminAuth: true }
      },
      {
        path: 'settings',
        name: 'AdminSettings',
        component: () => import('@/admin/views/AdminSystemInfoPage.vue'),
        meta: { title: '系统介绍 - 管理后台', requiresAdminAuth: true }
      }
    ]
  },
  {
    path: '/:pathMatch(.*)*',
    name: 'NotFound',
    component: () => import('@/views/NotFoundPage.vue'),
    meta: { title: '404 - 页面未找到' }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes,
  scrollBehavior() {
    return { top: 0 }
  }
})

router.beforeEach((to, from, next) => {
  // Update page title
  document.title = to.meta.title || '中国国家博物馆'
  
  // Check if route requires user authentication
  if (to.meta.requiresAuth) {
    const userStore = useUserStore()
    if (!userStore.isLoggedIn) {
      next({ name: 'Login', query: { redirect: to.fullPath } })
      return
    }
  }
  
  // Check if route requires admin authentication
  if (to.meta.requiresAdminAuth) {
    const adminStore = useAdminStore()
    if (!adminStore.isAdminLoggedIn) {
      next({ name: 'AdminLogin', query: { redirect: to.fullPath } })
      return
    }
  }
  
  next()
})

export default router