<template>
  <div class="admin-system-info">
    <div class="page-header">
      <h1>系统介绍</h1>
      <p>博物馆预约管理系统技术架构与功能概览</p>
    </div>

    <el-row :gutter="20">
      <!-- 系统概述 -->
      <el-col :xs="24" :lg="12">
        <el-card class="overview-card">
          <template #header>
            <div class="card-header">
              <el-icon><Document /></el-icon>
              <span>系统概述</span>
            </div>
          </template>
          <div class="system-overview">
            <h3>博物馆预约管理系统</h3>
            <p>
              本系统是一个基于现代Web技术栈开发的博物馆展览预约管理平台，
              提供用户在线预约、管理员后台管理、展览信息维护等全面功能。
              系统采用前后端分离架构，具有高可用性、易扩展性和良好的用户体验。
            </p>
            
            <div class="features-list">
              <div class="feature-item">
                <el-icon class="feature-icon"><Tickets /></el-icon>
                <span>在线预约管理</span>
              </div>
              <div class="feature-item">
                <el-icon class="feature-icon"><Picture /></el-icon>
                <span>展览信息维护</span>
              </div>
              <div class="feature-item">
                <el-icon class="feature-icon"><User /></el-icon>
                <span>用户权限管理</span>
              </div>
              <div class="feature-item">
                <el-icon class="feature-icon"><DataAnalysis /></el-icon>
                <span>数据统计分析</span>
              </div>
            </div>
          </div>
        </el-card>
      </el-col>

      <!-- 技术架构 -->
      <el-col :xs="24" :lg="12">
        <el-card class="tech-card">
          <template #header>
            <div class="card-header">
              <el-icon><Monitor /></el-icon>
              <span>技术架构</span>
            </div>
          </template>
          <div class="tech-stack">
            <div class="tech-section">
              <h4>前端技术栈</h4>
              <div class="tech-items">
                <el-tag class="tech-tag" type="success">Vue 3</el-tag>
                <el-tag class="tech-tag" type="primary">Element Plus</el-tag>
                <el-tag class="tech-tag" type="warning">Vue Router</el-tag>
                <el-tag class="tech-tag" type="info">Pinia</el-tag>
                <el-tag class="tech-tag" type="danger">Axios</el-tag>
                <el-tag class="tech-tag">Vite</el-tag>
              </div>
            </div>
            
            <div class="tech-section">
              <h4>后端技术栈</h4>
              <div class="tech-items">
                <el-tag class="tech-tag" type="success">Spring Boot</el-tag>
                <el-tag class="tech-tag" type="primary">MyBatis Plus</el-tag>
                <el-tag class="tech-tag" type="warning">MySQL</el-tag>
                <el-tag class="tech-tag" type="info">JWT</el-tag>
                <el-tag class="tech-tag" type="danger">Maven</el-tag>
              </div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 功能模块 -->
    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="24">
        <el-card class="modules-card">
          <template #header>
            <div class="card-header">
              <el-icon><Menu /></el-icon>
              <span>功能模块</span>
            </div>
          </template>
          
          <el-row :gutter="20">
            <el-col :xs="24" :sm="12" :lg="8">
              <div class="module-item">
                <div class="module-header">
                  <el-icon class="module-icon"><User /></el-icon>
                  <h4>用户端功能</h4>
                </div>
                <ul class="module-features">
                  <li>用户注册登录</li>
                  <li>展览信息浏览</li>
                  <li>在线预约参观</li>
                  <li>收藏展览文物</li>
                  <li>个人中心管理</li>
                  <li>预约记录查看</li>
                </ul>
              </div>
            </el-col>
            
            <el-col :xs="24" :sm="12" :lg="8">
              <div class="module-item">
                <div class="module-header">
                  <el-icon class="module-icon"><Setting /></el-icon>
                  <h4>管理端功能</h4>
                </div>
                <ul class="module-features">
                  <li>文物信息管理</li>
                  <li>展览活动管理</li>
                  <li>新闻资讯管理</li>
                  <li>预约记录管理</li>
                  <li>用户信息管理</li>
                  <li>数据统计分析</li>
                </ul>
              </div>
            </el-col>
            
            <el-col :xs="24" :sm="12" :lg="8">
              <div class="module-item">
                <div class="module-header">
                  <el-icon class="module-icon"><DataAnalysis /></el-icon>
                  <h4>系统特色</h4>
                </div>
                <ul class="module-features">
                  <li>响应式设计</li>
                  <li>前后端分离</li>
                  <li>JWT身份认证</li>
                  <li>数据安全保障</li>
                  <li>操作日志记录</li>
                  <li>性能监控</li>
                </ul>
              </div>
            </el-col>
          </el-row>
        </el-card>
      </el-col>
    </el-row>

    <!-- 系统信息 -->
    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :xs="24" :lg="12">
        <el-card class="version-card">
          <template #header>
            <div class="card-header">
              <el-icon><InfoFilled /></el-icon>
              <span>版本信息</span>
            </div>
          </template>
          <div class="version-info">
            <div class="info-item">
              <span class="info-label">系统版本：</span>
              <span class="info-value">v1.0.0</span>
            </div>
            <div class="info-item">
              <span class="info-label">发布日期：</span>
              <span class="info-value">2025年11月</span>
            </div>
            <div class="info-item">
              <span class="info-label">开发团队：</span>
              <span class="info-value">博物馆技术团队</span>
            </div>
            <div class="info-item">
              <span class="info-label">技术支持：</span>
              <span class="info-value">7x24小时</span>
            </div>
          </div>
        </el-card>
      </el-col>
      
      <el-col :xs="24" :lg="12">
        <el-card class="performance-card">
          <template #header>
            <div class="card-header">
              <el-icon><Odometer /></el-icon>
              <span>性能指标</span>
            </div>
          </template>
          <div class="performance-stats">
            <div class="stat-item">
              <div class="stat-number">99.9%</div>
              <div class="stat-label">系统可用性</div>
            </div>
            <div class="stat-item">
              <div class="stat-number">&lt;200ms</div>
              <div class="stat-label">响应时间</div>
            </div>
            <div class="stat-item">
              <div class="stat-number">1000+</div>
              <div class="stat-label">并发用户</div>
            </div>
            <div class="stat-item">
              <div class="stat-number">SSL</div>
              <div class="stat-label">安全加密</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import {
  Document,
  Monitor,
  Menu,
  User,
  Setting,
  DataAnalysis,
  InfoFilled,
  Odometer,
  Tickets,
  Picture
} from '@element-plus/icons-vue'
</script>

<style scoped>
.admin-system-info {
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

.overview-card,
.tech-card,
.modules-card,
.version-card,
.performance-card {
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
  margin-bottom: 20px;
}

.card-header {
  display: flex;
  align-items: center;
  gap: 8px;
  color: #2c3e50;
  font-weight: 600;
}

.system-overview h3 {
  color: #2c3e50;
  margin-bottom: 15px;
  font-size: 18px;
}

.system-overview p {
  line-height: 1.6;
  color: #666;
  margin-bottom: 20px;
}

.features-list {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 15px;
}

.feature-item {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 10px;
  background: #f8f9fa;
  border-radius: 6px;
}

.feature-icon {
  color: #409EFF;
}

.tech-stack {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.tech-section h4 {
  color: #2c3e50;
  margin-bottom: 10px;
  font-size: 16px;
}

.tech-items {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.tech-tag {
  margin: 0;
}

.module-item {
  height: 100%;
  padding: 20px;
  background: #f8f9fa;
  border-radius: 8px;
  margin-bottom: 20px;
}

.module-header {
  display: flex;
  align-items: center;
  gap: 10px;
  margin-bottom: 15px;
}

.module-icon {
  color: #409EFF;
  font-size: 20px;
}

.module-header h4 {
  margin: 0;
  color: #2c3e50;
  font-size: 16px;
}

.module-features {
  list-style: none;
  padding: 0;
  margin: 0;
}

.module-features li {
  padding: 5px 0;
  color: #666;
  position: relative;
  padding-left: 15px;
}

.module-features li::before {
  content: '•';
  color: #409EFF;
  position: absolute;
  left: 0;
}

.version-info {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.info-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 10px 0;
  border-bottom: 1px solid #eee;
}

.info-item:last-child {
  border-bottom: none;
}

.info-label {
  color: #666;
  font-weight: 500;
}

.info-value {
  color: #2c3e50;
  font-weight: 600;
}

.performance-stats {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 20px;
}

.stat-item {
  text-align: center;
  padding: 20px;
  background: #f8f9fa;
  border-radius: 8px;
}

.stat-number {
  font-size: 24px;
  font-weight: 600;
  color: #409EFF;
  margin-bottom: 8px;
}

.stat-label {
  color: #666;
  font-size: 14px;
}

@media (max-width: 768px) {
  .features-list {
    grid-template-columns: 1fr;
  }
  
  .performance-stats {
    grid-template-columns: 1fr;
  }
  
  .tech-items {
    gap: 5px;
  }
  
  .tech-tag {
    font-size: 12px;
  }
}
</style> 