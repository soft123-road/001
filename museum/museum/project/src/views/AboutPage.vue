<template>
  <div class="about-page">
    <div class="page-banner" style="background-image: url('https://img.livekong.com/img/source/2022-03-07/4kKP3rtaNa.jpg!livekong')">
      <div class="overlay"></div>
      <div class="container">
        <h1>关于我们</h1>
        <p>了解中国国家博物馆的历史与使命</p>
      </div>
    </div>

    <section class="about-intro">
      <div class="container">
        <h2 class="section-title">博物馆简介</h2>
        <div class="intro-content">
          <div class="intro-image">
            <img src="https://ts1.tc.mm.bing.net/th/id/R-C.a01f309ee06a49d05dcd75bd2a7f8f3f?rik=l7Uz9RYqZ0bgPw&riu=http%3a%2f%2fseopic.699pic.com%2fphoto%2f50064%2f1380.jpg_wh1200.jpg&ehk=FEWe7FNqAqBA7A2vw2r%2flKJ5BkGv9DNVEFCwTRKtOf8%3d&risl=&pid=ImgRaw&r=0" alt="中国国家博物馆" />
          </div>
          <div class="intro-text">
            <p>中国国家博物馆坐落于北京市中心天安门广场东侧，是中国历史与艺术类综合性国家博物馆，由原中国历史博物馆和中国革命博物馆合并组建而成，于2003年正式组建，2011年3月1日新馆全面对外开放。</p>
            <p>中国国家博物馆占地面积约7万平方米，建筑面积近20万平方米，展厅面积近8万平方米，是世界上单体建筑面积最大的博物馆之一。</p>
            <p>作为国家文化标志性建筑，中国国家博物馆承载着收藏、展示、研究、传播中华优秀文化艺术遗产的重要使命，是建设中华民族共有精神家园、弘扬社会主义核心价值观的重要阵地。</p>
          </div>
        </div>
      </div>
    </section>

    <section class="museum-history">
      <div class="container">
        <h2 class="section-title">发展历程</h2>
        <el-timeline>
          <el-timeline-item
            v-for="(event, index) in historyEvents"
            :key="index"
            :timestamp="event.year"
            placement="top"
            :color="event.color"
          >
            <el-card>
              <h3>{{ event.title }}</h3>
              <p>{{ event.description }}</p>
            </el-card>
          </el-timeline-item>
        </el-timeline>
      </div>
    </section>

    <section class="museum-collection">
      <div class="container">
        <h2 class="section-title">馆藏概况</h2>
        <div class="collection-content">
          <div class="collection-text">
            <p>中国国家博物馆现有藏品总数达143万余件（套），是中国收藏中华文物最丰富的博物馆之一。馆藏文物跨越从远古人类初始阶段直至当代的各个历史时期，涵盖了政治、军事、经济、社会、文化、艺术、科技等各个领域，尤其珍贵的是与中国革命、社会主义建设和改革开放相关的文物资料。</p>
            <p>主要馆藏包括：青铜器、陶瓷器、玉器、古钱币、书法绘画、古籍善本、竹木漆器、民族民俗文物、印章、文房四宝等。其中，有许多国宝级文物，如"司母戊鼎"、"四羊方尊"、"妇好鸮尊"、"大盂鼎"等。</p>
          </div>
          <div class="collection-stats">
            <el-row :gutter="20">
              <el-col :span="8" v-for="(stat, index) in collectionStats" :key="index">
                <div class="stat-card">
                  <div class="stat-number">{{ stat.number }}</div>
                  <div class="stat-title">{{ stat.title }}</div>
                </div>
              </el-col>
            </el-row>
          </div>
        </div>
      </div>
    </section>

    <section class="organization">
      <div class="container">
        <h2 class="section-title">组织机构</h2>
        <div class="org-content">
          <el-tabs tab-position="left" v-model="activeTab">
            <el-tab-pane v-for="(department, index) in departments" :key="index" :label="department.name" :name="department.name">
              <div class="dept-content">
                <h3>{{ department.name }}</h3>
                <p>{{ department.description }}</p>
                <h4 v-if="department.functions.length > 0">主要职能</h4>
                <ul v-if="department.functions.length > 0">
                  <li v-for="(func, fIndex) in department.functions" :key="fIndex">{{ func }}</li>
                </ul>
              </div>
            </el-tab-pane>
          </el-tabs>
        </div>
      </div>
    </section>

    <section class="contact-info">
      <div class="container">
        <h2 class="section-title">联系我们</h2>
        <div class="contact-content">
          <div class="contact-map">
            <img src="/images/2.png" alt="博物馆地图" />
          </div>
          <div class="contact-details">
            <div class="detail-item">
              <el-icon><Location /></el-icon>
              <span>地址：北京市东城区天安门广场东侧</span>
            </div>
            <div class="detail-item">
              <el-icon><Phone /></el-icon>
              <span>电话：010-65116400</span>
            </div>
            <div class="detail-item">
              <el-icon><Message /></el-icon>
              <span>邮箱：service@chnmuseum.cn</span>
            </div>
            <div class="detail-item">
              <el-icon><Clock /></el-icon>
              <span>开放时间：周二至周日 9:00-17:00（16:00停止入场）</span>
            </div>
            <div class="detail-item">
              <el-icon><Connection /></el-icon>
              <span>网址：www.chnmuseum.cn</span>
            </div>
            <div class="social-media">
              <h4>关注我们</h4>
              <div class="social-icons">
                <el-button circle><el-icon><Share /></el-icon></el-button>
                <el-button circle><el-icon><ChatDotRound /></el-icon></el-button>
                <el-button circle><el-icon><Connection /></el-icon></el-button>
              </div>
            </div>
          </div>
        </div>
      </div>
    </section>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { Location, Phone, Message, Clock, Connection, Share, ChatDotRound } from '@element-plus/icons-vue'

const activeTab = ref('办公室')

const historyEvents = [
  {
    year: '1912年',
    title: '筹备历史博物馆',
    description: '北京历史博物馆（中国国家博物馆前身之一）开始筹备。',
    color: '#409EFF'
  },
  {
    year: '1926年',
    title: '历史博物馆开馆',
    description: '历史博物馆在故宫午门正式开馆。',
    color: '#409EFF'
  },
  {
    year: '1950年',
    title: '中央革命博物馆筹建',
    description: '中央革命博物馆（中国国家博物馆前身之一）开始筹建。',
    color: '#409EFF'
  },
  {
    year: '1959年',
    title: '两馆建成',
    description: '中国历史博物馆和中国革命博物馆在天安门广场东侧落成并对外开放。',
    color: '#409EFF'
  },
  {
    year: '2003年',
    title: '合并组建国家博物馆',
    description: '中国历史博物馆和中国革命博物馆合并，组建中国国家博物馆。',
    color: '#E6A23C'
  },
  {
    year: '2007年',
    title: '改扩建工程启动',
    description: '中国国家博物馆改扩建工程正式启动。',
    color: '#E6A23C'
  },
  {
    year: '2011年',
    title: '新馆全面开放',
    description: '中国国家博物馆改扩建工程完成，新馆全面对外开放。',
    color: '#67C23A'
  },
  {
    year: '2012年',
    title: '国博建馆百年',
    description: '举办"国博建馆百年"系列纪念活动。',
    color: '#67C23A'
  },
  {
    year: '2018年',
    title: '入选国家一级博物馆',
    description: '中国国家博物馆入选第一批国家一级博物馆。',
    color: '#67C23A'
  }
]

const collectionStats = [
  {
    number: '143万+',
    title: '馆藏文物总数'
  },
  {
    number: '48件',
    title: '国家一级文物'
  },
  {
    number: '8万㎡',
    title: '展厅面积'
  }
]

const departments = [
  {
    name: '办公室',
    description: '负责博物馆日常行政事务的管理和协调工作。',
    functions: [
      '负责文秘、会务、信息、档案、保密、信访、接待等日常行政工作',
      '协调各部门工作关系，督促检查重要工作落实情况',
      '负责重要文件、报告的起草工作',
      '负责博物馆对外联络和公共关系'
    ]
  },
  {
    name: '展览部',
    description: '负责博物馆展览的策划、设计和实施工作。',
    functions: [
      '负责常设展览和临时展览的策划、设计和实施',
      '组织展览学术研讨和交流活动',
      '负责展览宣传和推广工作',
      '负责国内外展览交流工作'
    ]
  },
  {
    name: '藏品部',
    description: '负责博物馆藏品的收藏、保管和研究工作。',
    functions: [
      '负责馆藏文物的收集、鉴定和入藏工作',
      '负责馆藏文物的保管、整理和登记工作',
      '组织开展文物研究工作',
      '编制馆藏文物目录和图录'
    ]
  },
  {
    name: '保护修复部',
    description: '负责博物馆藏品的保护、修复和研究工作。',
    functions: [
      '负责馆藏文物的保护和修复工作',
      '开展文物保护科学研究',
      '组织文物保护技术培训',
      '负责文物保护设备的管理和使用'
    ]
  },
  {
    name: '社会教育部',
    description: '负责博物馆的社会教育和公共服务工作。',
    functions: [
      '策划和组织各类社会教育活动',
      '开发博物馆教育资源和教育产品',
      '组织志愿者队伍和培训工作',
      '负责观众服务和反馈工作'
    ]
  },
  {
    name: '研究部',
    description: '负责博物馆的学术研究和出版工作。',
    functions: [
      '组织开展历史、考古、文物等领域的学术研究',
      '策划和组织学术会议和讲座',
      '负责博物馆学术刊物和研究成果的出版工作',
      '负责博物馆学术资料中心的建设和管理'
    ]
  },
  {
    name: '信息技术部',
    description: '负责博物馆的信息化建设和数字化工作。',
    functions: [
      '负责博物馆信息化系统的规划、建设和管理',
      '负责博物馆官网和新媒体平台的建设和运营',
      '负责馆藏文物的数字化工作',
      '开发数字博物馆和虚拟展览'
    ]
  },
  {
    name: '安全保卫部',
    description: '负责博物馆的安全保卫工作。',
    functions: [
      '负责博物馆的安全管理和监督工作',
      '负责展厅和库房的安防设施管理',
      '组织安全教育和培训',
      '负责突发事件的应急处理'
    ]
  },
  {
    name: '人事部',
    description: '负责博物馆的人力资源管理工作。',
    functions: [
      '负责人员招聘、调配和管理',
      '负责职称评定和职务晋升工作',
      '负责员工培训和继续教育',
      '负责工资福利和社会保险工作'
    ]
  }
]
</script>

<style scoped>
.page-banner {
  height: 300px;
  background-size: cover;
  background-position: center;
  position: relative;
  display: flex;
  align-items: center;
  margin-bottom: 2rem;
}

.overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: rgba(0, 0, 0, 0.5);
}

.page-banner .container {
  position: relative;
  z-index: 10;
  color: white;
  text-align: center;
}

.page-banner h1 {
  font-size: 2.5rem;
  margin-bottom: 0.5rem;
}

.page-banner p {
  font-size: 1.2rem;
  max-width: 600px;
  margin: 0 auto;
}

.about-intro,
.museum-history,
.museum-collection,
.organization,
.contact-info {
  padding: 3rem 0;
}

.about-intro,
.museum-collection,
.contact-info {
  background-color: var(--white);
}

.museum-history,
.organization {
  background-color: var(--background-color);
}

.intro-content {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 2rem;
  align-items: center;
}

.intro-image {
  border-radius: 4px;
  overflow: hidden;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.intro-image img {
  width: 100%;
  height: auto;
  display: block;
}

.intro-text p {
  margin-bottom: 1rem;
  line-height: 1.8;
  text-align: justify;
}

.collection-content {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 2rem;
  align-items: center;
}

.collection-text p {
  margin-bottom: 1rem;
  line-height: 1.8;
  text-align: justify;
}

.collection-stats {
  display: flex;
  justify-content: space-between;
}

.stat-card {
  background-color: var(--primary-color);
  color: white;
  padding: 2rem;
  border-radius: 4px;
  text-align: center;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.stat-number {
  font-size: 2rem;
  font-weight: 700;
  margin-bottom: 0.5rem;
}

.stat-title {
  font-size: 1rem;
}

.org-content {
  margin-top: 2rem;
}

.dept-content {
  padding: 1.5rem;
}

.dept-content h3 {
  font-size: 1.5rem;
  color: var(--primary-color);
  margin-bottom: 1rem;
}

.dept-content p {
  margin-bottom: 1.5rem;
  line-height: 1.8;
}

.dept-content h4 {
  font-size: 1.2rem;
  margin-bottom: 0.8rem;
  color: var(--text-color);
}

.dept-content ul {
  padding-left: 1.5rem;
  line-height: 1.8;
}

.dept-content li {
  margin-bottom: 0.5rem;
}

.contact-content {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 2rem;
  margin-top: 2rem;
}

.contact-map {
  border-radius: 4px;
  overflow: hidden;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.contact-map img {
  width: 100%;
  height: auto;
  display: block;
}

.contact-details {
  display: flex;
  flex-direction: column;
  gap: 1rem;
}

.detail-item {
  display: flex;
  align-items: center;
  gap: 1rem;
  font-size: 1.1rem;
}

.detail-item .el-icon {
  color: var(--primary-color);
}

.social-media {
  margin-top: 2rem;
}

.social-media h4 {
  margin-bottom: 1rem;
  font-size: 1.2rem;
}

.social-icons {
  display: flex;
  gap: 1rem;
}

@media (max-width: 992px) {
  .intro-content,
  .collection-content,
  .contact-content {
    grid-template-columns: 1fr;
  }
}
</style>