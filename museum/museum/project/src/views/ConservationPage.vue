<template>
  <div class="conservation-page">
    <div class="page-banner" style="background-image: url('https://img.livekong.com/img/source/2022-03-07/4kKP3rtaNa.jpg!livekong')">
      <div class="overlay"></div>
      <div class="container">
        <h1>文物保护修复</h1>
        <p>探索中国国家博物馆的文物保护与修复工作</p>
      </div>
    </div>

    <section class="conservation-intro">
      <div class="container">
        <h2 class="section-title">文物保护中心</h2>
        <div class="intro-content">
          <div class="intro-image">
            <img src="/images/1.png" alt="文物保护中心" />
          </div>
          <div class="intro-text">
            <p>中国国家博物馆文物保护中心成立于1983年，是国内规模最大、设备最先进的文物保护修复机构之一。中心下设有陶瓷修复室、青铜修复室、书画修复室、纺织品修复室、漆木修复室和分析检测实验室六个专业部门。</p>
            <p>文物保护中心秉持"最小干预"原则，采用传统工艺与现代科技相结合的方法，对馆藏文物进行科学保护与修复。中心不仅承担着馆藏文物的保护修复工作，还积极开展文物保护科学研究，为全国文物保护事业的发展提供技术支持。</p>
            <p>近年来，文物保护中心成功修复了大量珍贵文物，包括青铜器、陶瓷器、书画、纺织品等，为保护中华文化遗产做出了重要贡献。</p>
          </div>
        </div>
      </div>
    </section>

    <section class="conservation-areas">
      <div class="container">
        <h2 class="section-title">保护修复领域</h2>
        <div class="areas-grid">
          <div class="area-card" v-for="(area, index) in conservationAreas" :key="index">
            <div class="area-image">
              <img :src="area.image" :alt="area.title" />
            </div>
            <h3 class="area-title">{{ area.title }}</h3>
            <p class="area-desc">{{ area.description }}</p>
          </div>
        </div>
      </div>
    </section>

    <section class="case-studies">
      <div class="container">
        <h2 class="section-title">修复案例</h2>
        <el-tabs v-model="activeTab">
          <el-tab-pane 
            v-for="(category, index) in caseCategories" 
            :key="index" 
            :label="category" 
            :name="category"
          >
            <div class="cases-grid">
              <div class="case-card" v-for="(caseStudy, cIndex) in getCasesByCategory(category)" :key="cIndex">
                <div class="case-images">
                  <div class="case-before">
                    <img :src="caseStudy.beforeImage" alt="修复前" />
                    <div class="image-label">修复前</div>
                  </div>
                  <div class="case-after">
                    <img :src="caseStudy.afterImage" alt="修复后" />
                    <div class="image-label">修复后</div>
                  </div>
                </div>
                <div class="case-content">
                  <h3 class="case-title">{{ caseStudy.title }}</h3>
                  <div class="case-info">
                    <div class="info-item">
                      <span class="info-label">文物类型：</span>
                      <span>{{ caseStudy.type }}</span>
                    </div>
                    <div class="info-item">
                      <span class="info-label">年代：</span>
                      <span>{{ caseStudy.period }}</span>
                    </div>
                    <div class="info-item">
                      <span class="info-label">修复时间：</span>
                      <span>{{ caseStudy.repairDate }}</span>
                    </div>
                  </div>
                  <p class="case-desc">{{ caseStudy.description }}</p>
                </div>
              </div>
            </div>
          </el-tab-pane>
        </el-tabs>
      </div>
    </section>

    <section class="conservation-tech">
      <div class="container">
        <h2 class="section-title">科技设备</h2>
        <div class="tech-content">
          <div class="tech-image">
            <img src="https://n.sinaimg.cn/sinakd2021320s/300/w1620h1080/20210320/f275-kmrcukz2262867.jpg" alt="文物保护科技设备" />
          </div>
          <div class="tech-text">
            <p>中国国家博物馆文物保护中心配备了一系列先进的科研设备，包括X射线衍射仪、扫描电子显微镜、拉曼光谱仪、X射线荧光光谱仪等，能够对文物材质、工艺、病害等进行精确分析。</p>
            <p>这些先进设备的应用，使文物保护工作更加科学化、精准化，为制定合理的保护修复方案提供了重要依据。同时，中心还引进了3D扫描、3D打印等数字技术，实现了文物的数字化保存与研究。</p>
            <h3>主要设备：</h3>
            <ul class="tech-list">
              <li>X射线衍射仪（XRD）</li>
              <li>扫描电子显微镜（SEM-EDS）</li>
              <li>拉曼光谱仪</li>
              <li>X射线荧光光谱仪（XRF）</li>
              <li>红外光谱仪（FTIR）</li>
              <li>3D激光扫描仪</li>
              <li>超声波探伤仪</li>
            </ul>
          </div>
        </div>
      </div>
    </section>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const activeTab = ref('陶瓷器')

const conservationAreas = [
  {
    title: '陶瓷修复',
    image: 'https://tse1-mm.cn.bing.net/th/id/OIP-C.yloIOp-FKlg5Bd2HuCzaSQHaFZ?rs=1&pid=ImgDetMain',
    description: '负责馆藏陶瓷器的保护与修复工作，包括器型修复、彩绘修复、釉面处理等。采用传统工艺与现代技术相结合的方法，对破损、残缺的陶瓷器进行科学修复。'
  },
  {
    title: '青铜修复',
    image: 'https://k.sinaimg.cn/n/sinakd20230310s/66/w1006h660/20230310/288c-1e42e844299b823c548102cc540d6e31.png/w700d1q75cms.jpg?by=cms_fixed_width',
    description: '专门从事青铜器的保护与修复工作，主要解决青铜器的锈蚀、断裂、变形等问题。采用机械清理、化学处理等方法，恢复青铜器的原貌，并进行科学保护。'
  },
  {
    title: '书画修复',
    image: 'https://tse4-mm.cn.bing.net/th/id/OIP-C.tOT_y_A-PDRFzDXJTy8X9QHaEr?rs=1&pid=ImgDetMain',
    description: '负责馆藏书画的保护与修复工作，包括纸张修补、托裱、除酸、除霉等。继承传统装裱技艺，结合现代科技手段，对珍贵书画进行保护性修复。'
  },
  {
    title: '纺织品修复',
    image: 'https://tse2-mm.cn.bing.net/th/id/OIP-C.oDDZy5CXH7Ez6f-Rlq7u4QHaFj?rs=1&pid=ImgDetMain',
    description: '专门从事纺织品文物的保护与修复工作，包括丝绸、棉麻、毛织品等各类纺织品。采用传统工艺与现代技术相结合的方法，对破损、褪色的纺织品进行科学修复。'
  },
  {
    title: '漆木修复',
    image: 'https://tse3-mm.cn.bing.net/th/id/OIP-C.W7ib83q3abc2J9KdZixgDAHaFY?rs=1&pid=ImgDetMain',
    description: '负责馆藏漆器、木器的保护与修复工作，包括结构加固、漆面修复、木材防虫等。继承传统髹漆技艺，结合现代保护理念，对珍贵漆木器物进行科学修复。'
  },
  {
    title: '分析检测',
    image: 'https://pic2.zhimg.com/v2-f988f038857db08980e42d60991a3191_1440w.jpg?source=172ae18b',
    description: '运用现代科学仪器设备，对文物材质、工艺、病害等进行分析检测。为文物保护修复提供科学依据，同时开展文物保护科学研究，推动文物保护技术的发展。'
  }
]

const caseCategories = ['陶瓷器', '青铜器', '书画', '纺织品']

const caseStudies = [
  {
    category: '陶瓷器',
    title: '明代青花瓷碗修复',
    type: '陶瓷器',
    period: '明代',
    repairDate: '2022年',
    beforeImage: 'https://tse4-mm.cn.bing.net/th/id/OIP-C.1ULG05vQ0YouBXihFIA8nQHaFj?rs=1&pid=ImgDetMain',
    afterImage: 'https://tse4-mm.cn.bing.net/th/id/OIP-C.1ULG05vQ0YouBXihFIA8nQHaFj?rs=1&pid=ImgDetMain',
    description: '该明代青花瓷碗出土时已破碎为多块，且有部分缺失。修复团队首先对碎片进行清洗和拼对，然后使用环氧树脂粘合，最后对缺失部分进行修补和补绘，恢复了瓷碗的完整形态。'
  },
  {
    category: '陶瓷器',
    title: '宋代官窑青瓷修复',
    type: '陶瓷器',
    period: '宋代',
    repairDate: '2021年',
    beforeImage: 'https://n.sinaimg.cn/sinakd20117/461/w567h694/20200627/f364-ivmqpck3699156.jpg',
    afterImage: 'https://n.sinaimg.cn/sinakd20117/461/w567h694/20200627/f364-ivmqpck3699156.jpg',
    description: '该宋代官窑青瓷器身多处开裂，釉面剥落严重。修复团队首先对器物进行了清洗和稳定处理，然后对裂缝进行了填充和加固，最后对剥落的釉面进行了修复，既保留了文物的历史信息，又恢复了其美观性。'
  },
  {
    category: '青铜器',
    title: '战国青铜编钟修复',
    type: '青铜器',
    period: '战国',
    repairDate: '2020年',
    beforeImage: 'https://img.redocn.com/sheying/20160321/zhanguoqingtongqiwenbianzhong_6028114.jpg',
    afterImage: 'https://img.redocn.com/sheying/20160321/zhanguoqingtongqiwenbianzhong_6028114.jpg',
    description: '该战国青铜编钟表面锈蚀严重，部分区域已经穿孔。修复团队首先对钟体进行了清理和除锈处理，然后对穿孔部位进行了加固和修补，最后进行了表面保护处理，使编钟恢复了原有的音响特性。'
  },
  {
    category: '青铜器',
    title: '商代青铜爵修复',
    type: '青铜器',
    period: '商代',
    repairDate: '2019年',
    beforeImage: 'https://tse4-mm.cn.bing.net/th/id/OIP-C.OYIoa8hA9PlQw5UXF_L1RAHaHX?rs=1&pid=ImgDetMain',
    afterImage: 'https://tse4-mm.cn.bing.net/th/id/OIP-C.OYIoa8hA9PlQw5UXF_L1RAHaHX?rs=1&pid=ImgDetMain',
    description: '该商代青铜爵足部断裂，表面锈蚀严重。修复团队采用传统工艺与现代技术相结合的方法，首先对断裂部位进行了连接，然后对锈蚀部位进行了处理，最后进行了整体保护，使青铜爵恢复了原有形态。'
  },
  {
    category: '书画',
    title: '明代山水画修复',
    type: '绢本设色',
    period: '明代',
    repairDate: '2021年',
    beforeImage: 'https://tse2-mm.cn.bing.net/th/id/OIP-C.Q0YZhEMqJWlKV_c-Beo-0wHaMk?rs=1&pid=ImgDetMain',
    afterImage: 'https://tse2-mm.cn.bing.net/th/id/OIP-C.Q0YZhEMqJWlKV_c-Beo-0wHaMk?rs=1&pid=ImgDetMain',
    description: '该明代山水画绢本多处破损，颜料脱落严重。修复团队首先对画作进行了除尘和清洁，然后对破损部位进行了修补，对脱落的颜料进行了固定，最后进行了重新装裱，使画作恢复了原有风貌。'
  },
  {
    category: '书画',
    title: '清代册页修复',
    type: '纸本水墨',
    period: '清代',
    repairDate: '2020年',
    beforeImage: 'https://tse2-mm.cn.bing.net/th/id/OIP-C.O8x9QJM225r2IZ-_AUD6AQHaMY?rs=1&pid=ImgDetMain',
    afterImage: 'https://tse2-mm.cn.bing.net/th/id/OIP-C.O8x9QJM225r2IZ-_AUD6AQHaMY?rs=1&pid=ImgDetMain',
    description: '该清代册页因长期保存不当，出现了霉变、虫蛀和酸化等问题。修复团队首先对册页进行了杀菌除霉处理，然后对虫蛀部位进行了修补，对酸化纸张进行了脱酸处理，最后进行了整体加固，使册页恢复了可读性和艺术性。'
  },
  {
    category: '纺织品',
    title: '明代龙袍修复',
    type: '丝织品',
    period: '明代',
    repairDate: '2019年',
    beforeImage: 'https://www.dpm.org.cn/Uploads/Picture/dc/17289[1024].jpg',
    afterImage: 'https://www.dpm.org.cn/Uploads/Picture/dc/17289[1024].jpg',
    description: '该明代龙袍因长期展示和保存不当，出现了褪色、断裂和污渍等问题。修复团队首先对龙袍进行了清洁处理，然后对断裂部位进行了加固和修补，对褪色部位进行了色彩复原，最后进行了整体保护，使龙袍恢复了原有光彩。'
  },
  {
    category: '纺织品',
    title: '唐代锦囊修复',
    type: '丝织品',
    period: '唐代',
    repairDate: '2018年',
    beforeImage: 'https://ts1.tc.mm.bing.net/th/id/R-C.ea1ea7e260b1e94affca39a865a1080d?rik=jD6ArXF46lKhYw&riu=http%3a%2f%2fsino.newdu.com%2fuploads%2fcollect%2f201712%2f21%2f144279936337495212.jpg&ehk=5cIK1G%2fwjixRdH8VPI9iaG1ScVhIlQeOGWwpj%2fL9uTk%3d&risl=&pid=ImgRaw&r=0',
    afterImage: 'https://ts1.tc.mm.bing.net/th/id/R-C.ea1ea7e260b1e94affca39a865a1080d?rik=jD6ArXF46lKhYw&riu=http%3a%2f%2fsino.newdu.com%2fuploads%2fcollect%2f201712%2f21%2f144279936337495212.jpg&ehk=5cIK1G%2fwjixRdH8VPI9iaG1ScVhIlQeOGWwpj%2fL9uTk%3d&risl=&pid=ImgRaw&r=0',
    description: '该唐代锦囊出土时已严重损坏，织物脆化、断裂。修复团队首先对锦囊进行了清洁和稳定处理，然后对断裂部位进行了连接和加固，最后进行了整体保护，既保留了文物的原始状态，又使其结构得到了加强。'
  }
]

function getCasesByCategory(category) {
  return caseStudies.filter(item => item.category === category)
}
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

.conservation-intro,
.conservation-areas,
.case-studies,
.conservation-tech {
  padding: 3rem 0;
}

.conservation-intro {
  background-color: var(--white);
}

.conservation-areas {
  background-color: var(--background-color);
}

.case-studies {
  background-color: var(--white);
}

.conservation-tech {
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

.areas-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 2rem;
  margin-top: 2rem;
}

.area-card {
  background-color: var(--white);
  border-radius: 4px;
  overflow: hidden;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s, box-shadow 0.3s;
}

.area-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.15);
}

.area-image {
  height: 200px;
  overflow: hidden;
}

.area-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.5s;
}

.area-card:hover .area-image img {
  transform: scale(1.05);
}

.area-title {
  padding: 1rem 1.5rem 0.5rem;
  font-size: 1.2rem;
  color: var(--primary-color);
}

.area-desc {
  padding: 0 1.5rem 1.5rem;
  color: var(--text-light);
  line-height: 1.6;
}

.cases-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 2rem;
  margin-top: 2rem;
}

.case-card {
  background-color: var(--white);
  border-radius: 4px;
  overflow: hidden;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s, box-shadow 0.3s;
}

.case-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.15);
}

.case-images {
  display: flex;
  height: 200px;
}

.case-before,
.case-after {
  position: relative;
  width: 50%;
  overflow: hidden;
}

.case-before img,
.case-after img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.image-label {
  position: absolute;
  bottom: 0;
  left: 0;
  right: 0;
  background: rgba(0, 0, 0, 0.6);
  color: white;
  text-align: center;
  padding: 0.3rem 0;
  font-size: 0.8rem;
}

.case-content {
  padding: 1.5rem;
}

.case-title {
  font-size: 1.2rem;
  margin-bottom: 1rem;
  color: var(--primary-color);
}

.case-info {
  margin-bottom: 1rem;
}

.info-item {
  margin-bottom: 0.5rem;
}

.info-label {
  font-weight: 500;
}

.case-desc {
  color: var(--text-light);
  line-height: 1.6;
}

.tech-content {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 2rem;
  align-items: center;
}

.tech-image {
  border-radius: 4px;
  overflow: hidden;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.tech-image img {
  width: 100%;
  height: auto;
  display: block;
}

.tech-text p {
  margin-bottom: 1rem;
  line-height: 1.8;
  text-align: justify;
}

.tech-text h3 {
  margin: 1.5rem 0 0.8rem;
  color: var(--primary-color);
}

.tech-list {
  padding-left: 1.5rem;
  line-height: 1.8;
}

.tech-list li {
  margin-bottom: 0.5rem;
}

@media (max-width: 992px) {
  .intro-content,
  .tech-content {
    grid-template-columns: 1fr;
  }
  
  .areas-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .cases-grid {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 576px) {
  .areas-grid {
    grid-template-columns: 1fr;
  }
  
  .case-images {
    flex-direction: column;
    height: auto;
  }
  
  .case-before,
  .case-after {
    width: 100%;
    height: 200px;
  }
}
</style>