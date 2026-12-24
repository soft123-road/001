<template>
  <footer class="app-footer">
    <div class="footer-main">
      <div class="container">
        <div class="footer-content">
          <div class="footer-logo">
            <img src="@/assets/images/logo-footer.png" alt="中国国家博物馆" />
          </div>
          <div class="footer-links">
            <div class="link-group">
              <h4>关于我们</h4>
              <ul>
                <li><router-link to="/about">博物馆简介</router-link></li>
                <li><router-link to="/about">组织机构</router-link></li>
                <li><router-link to="/about">联系方式</router-link></li>
              </ul>
            </div>
            <div class="link-group">
              <h4>参观服务</h4>
              <ul>
                <li><a href="#">开放时间</a></li>
                <li><a href="#">参观须知</a></li>
                <li><a href="#">交通指南</a></li>
              </ul>
            </div>
            <div class="link-group">
              <h4>展览资讯</h4>
              <ul>
                <li><router-link to="/exhibitions">当前展览</router-link></li>
                <li><router-link to="/exhibitions">展览预告</router-link></li>
                <li><router-link to="/exhibitions">展览回顾</router-link></li>
              </ul>
            </div>
            <div class="link-group">
              <h4>学术研究</h4>
              <ul>
                <li><a href="#">学术动态</a></li>
                <li><a href="#">出版物</a></li>
                <li><a href="#">学术会议</a></li>
              </ul>
            </div>
          </div>
          <div class="footer-qrcode">
            <div class="qrcode-item">
              <img src="@/assets/images/wechat-qr.png" alt="微信公众号" />
              <p>官方微信</p>
            </div>
            <div class="qrcode-item">
              <img src="@/assets/images/app-qr.png" alt="APP下载" />
              <p>官方APP</p>
            </div>
          </div>
        </div>
      </div>
    </div>
    <div class="footer-bottom">
      <div class="container">
        <p>版权所有：中国国家博物馆 京ICP备11050522号-2</p>
        <p>地址：北京市东城区天安门广场东侧 邮编：100006 EMAIL：service@chnmuseum.cn</p>
      </div>
    </div>
  </footer>
</template>

<script setup>
// Footer component logic
</script>

<style scoped>
.app-footer {
  background-color: var(--primary-color);
  color: var(--white);
  margin-top: 2rem;
}

.footer-main {
  padding: 3rem 0;
}

.footer-content {
  display: flex;
  flex-wrap: wrap;
  gap: 2rem;
}

.footer-logo img {
  height: 60px;
}

.footer-links {
  flex: 1;
  display: flex;
  flex-wrap: wrap;
  gap: 2rem;
}

.link-group {
  min-width: 150px;
}

.link-group h4 {
  font-size: 1.1rem;
  margin-bottom: 1rem;
  color: var(--secondary-color);
}

.link-group ul {
  list-style: none;
  padding: 0;
}

.link-group li {
  margin-bottom: 0.5rem;
}

.link-group a {
  color: rgba(255, 255, 255, 0.8);
  transition: color 0.3s;
}

.link-group a:hover {
  color: var(--secondary-color);
}

.footer-qrcode {
  display: flex;
  gap: 1.5rem;
}

.qrcode-item {
  text-align: center;
}

.qrcode-item img {
  width: 100px;
  height: 100px;
  background-color: var(--white);
  padding: 0.5rem;
  border-radius: 4px;
}

.qrcode-item p {
  margin-top: 0.5rem;
  font-size: 0.9rem;
}

.footer-bottom {
  background-color: rgba(0, 0, 0, 0.2);
  padding: 1rem 0;
  text-align: center;
  font-size: 0.9rem;
}

.footer-bottom p {
  margin: 0.3rem 0;
  color: rgba(255, 255, 255, 0.7);
}

@media (max-width: 768px) {
  .footer-content {
    flex-direction: column;
  }
  
  .footer-links {
    flex-direction: column;
    gap: 1.5rem;
  }
  
  .footer-qrcode {
    justify-content: center;
  }
}
</style>