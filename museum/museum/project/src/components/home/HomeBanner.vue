<template>
  <div class="home-banner">
    <el-carousel height="500px" :interval="5000" arrow="always" indicator-position="none">
      <el-carousel-item v-for="(item, index) in bannerItems" :key="index">
        <div class="carousel-content" :style="{ backgroundImage: `url(${item.image})` }">
          <div class="carousel-overlay"></div>
          <div class="carousel-text container">
            <h2>{{ item.title }}</h2>
            <p>{{ item.subtitle }}</p>
            <router-link v-if="item.link" :to="item.link" class="banner-btn">
              {{ item.buttonText }}
            </router-link>
          </div>
        </div>
      </el-carousel-item>
    </el-carousel>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const bannerItems = ref([
  {
    title: '中国国家博物馆藏品总目',
    subtitle: '第一期 第二期',
    image: 'https://ts1.tc.mm.bing.net/th/id/R-C.83c3bcfe4d72b13ecab0863fd18efa71?rik=k6ViPFAC7q5hww&riu=http%3a%2f%2fculture.cnjiwang.com%2fwhrx%2f201605%2fW020160518579127968155.jpg&ehk=q9qwVEWzeJmHyMhBJUF2Z7nZe9He0PAmfI9CRVvoWv8%3d&risl=&pid=ImgRaw&r=0',
    link: '/collections',
    buttonText: '浏览藏品'
  },
  {
    title: '辉煌中华',
    subtitle: '统一多民族国家的发展历程',
    image: 'https://tse3-mm.cn.bing.net/th/id/OIP-C.RLfmAnduWEPEwLUMnyCUWgHaDU?rs=1&pid=ImgDetMain',
    link: '/exhibitions',
    buttonText: '了解更多'
  },
  {
    title: '古代中国',
    subtitle: '文明起源与早期发展',
    image: 'https://ts1.tc.mm.bing.net/th/id/R-C.76c152498d4da606b7ed1e5dccf73ea4?rik=9dHSZm%2bwUtY8Cw&riu=http%3a%2f%2fn.sinaimg.cn%2fsinacn20%2f79%2fw2048h1231%2f20180907%2f4aff-hivtsyi5579428.jpg&ehk=cIPBiIdIf2gZ8yjh0cUzkWc853oMo6ZvbbE5OMiEdS0%3d&risl=&pid=ImgRaw&r=0',
    link: '/exhibitions',
    buttonText: '参观展览'
  }
])
</script>

<style scoped>
.home-banner {
  margin-bottom: 2rem;
}

.carousel-content {
  width: 100%;
  height: 100%;
  background-size: cover;
  background-position: center;
  position: relative;
  display: flex;
  align-items: center;
}

.carousel-overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: rgba(0, 0, 0, 0.3);
}

.carousel-text {
  position: relative;
  z-index: 10;
  color: white;
  text-align: left;
  max-width: 600px;
}

.carousel-text h2 {
  font-size: 2.5rem;
  margin-bottom: 1rem;
  font-weight: bold;
}

.carousel-text p {
  font-size: 1.5rem;
  margin-bottom: 2rem;
}

.banner-btn {
  display: inline-block;
  padding: 0.8rem 2rem;
  background-color: var(--secondary-color);
  color: var(--white);
  font-size: 1.1rem;
  border-radius: 4px;
  transition: background-color 0.3s;
}

.banner-btn:hover {
  background-color: #d3ad6c;
}

:deep(.el-carousel__arrow) {
  background-color: rgba(0, 0, 0, 0.3);
  font-size: 20px;
  width: 50px;
  height: 50px;
}

:deep(.el-carousel__arrow:hover) {
  background-color: rgba(0, 0, 0, 0.5);
}

@media (max-width: 768px) {
  .carousel-text h2 {
    font-size: 2rem;
  }
  
  .carousel-text p {
    font-size: 1.2rem;
  }
  
  .banner-btn {
    padding: 0.6rem 1.5rem;
    font-size: 1rem;
  }
}
</style>