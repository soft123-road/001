<template>
  <div class="admin-sidebar">
    <div class="sidebar-header">
      <h3>管理菜单</h3>
    </div>
    
    <div class="sidebar-menu">
      <div class="menu-item active">
        <i class="icon-dashboard"></i>
        <span>数据看板</span>
      </div>
      
      <div class="menu-item">
        <i class="icon-collections"></i>
        <span>文物管理</span>
      </div>
      
      <div class="menu-item">
        <i class="icon-exhibitions"></i>
        <span>展览管理</span>
      </div>
      
      <div class="menu-item">
        <i class="icon-news"></i>
        <span>新闻管理</span>
      </div>
      
      <div class="menu-item">
        <i class="icon-reservations"></i>
        <span>预约管理</span>
      </div>
      
      <div class="menu-item">
        <i class="icon-users"></i>
        <span>用户管理</span>
      </div>
      
      <div class="menu-item">
        <i class="icon-settings"></i>
                    <span>系统介绍</span>
      </div>
    </div>
  </div>
</template>

<script setup>
// 简单的侧边栏组件，用于未来扩展
</script>

<style scoped>
.admin-sidebar {
  width: 250px;
  background: #2c3e50;
  height: 100vh;
  color: white;
}

.sidebar-header {
  padding: 20px;
  border-bottom: 1px solid #34495e;
}

.sidebar-header h3 {
  margin: 0;
  font-size: 18px;
}

.sidebar-menu {
  padding: 20px 0;
}

.menu-item {
  padding: 12px 20px;
  cursor: pointer;
  display: flex;
  align-items: center;
  transition: background 0.3s ease;
}

.menu-item:hover {
  background: #34495e;
}

.menu-item.active {
  background: #3498db;
}

.menu-item i {
  margin-right: 10px;
  width: 16px;
}
</style> 