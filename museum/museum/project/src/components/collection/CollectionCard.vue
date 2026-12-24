<template>
  <div class="collection-card" @click="navigateToCollection">
    <div class="card-image">
      <img :src="collection.image" :alt="collection.name" />
    </div>
    <div class="card-content">
      <div class="collection-category">{{ collection.category }}</div>
      <h3 class="collection-name">{{ collection.name }}</h3>
      <div class="collection-info">
        <div class="info-item">
          <span class="info-label">朝代：</span>
          <span>{{ collection.dynasty }}</span>
        </div>
        <div class="info-item">
          <span class="info-label">年代：</span>
          <span>{{ collection.year }}</span>
        </div>
        <div class="info-item">
          <span class="info-label">材质：</span>
          <span>{{ collection.material }}</span>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { useRouter } from 'vue-router'

const props = defineProps({
  collection: {
    type: Object,
    required: true
  }
})

const router = useRouter()

function navigateToCollection() {
  router.push(`/collection/${props.collection.id}`)
}
</script>

<style scoped>
.collection-card {
  background-color: var(--white);
  border-radius: 4px;
  overflow: hidden;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s, box-shadow 0.3s;
  cursor: pointer;
  height: 100%;
  display: flex;
  flex-direction: column;
}

.collection-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.15);
}

.card-image {
  height: 250px;
  overflow: hidden;
}

.card-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.5s;
}

.collection-card:hover .card-image img {
  transform: scale(1.05);
}

.card-content {
  padding: 1.5rem;
  flex: 1;
  display: flex;
  flex-direction: column;
}

.collection-category {
  display: inline-block;
  padding: 0.3rem 0.8rem;
  background-color: var(--primary-color);
  color: var(--white);
  font-size: 0.8rem;
  border-radius: 20px;
  margin-bottom: 0.8rem;
}

.collection-name {
  font-size: 1.3rem;
  margin-bottom: 0.8rem;
  color: var(--primary-color);
}

.collection-info {
  margin-top: auto;
}

.info-item {
  margin-bottom: 0.5rem;
  color: var(--text-light);
}

.info-label {
  font-weight: 500;
  color: var(--text-color);
}
</style>