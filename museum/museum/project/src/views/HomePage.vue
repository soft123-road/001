<template>
  <div class="home-page">
    <HomeBanner />
    <ExhibitionHighlights />
    <FeaturedCollections />
    <LatestNews />
  </div>
</template>

<script setup>
import HomeBanner from '@/components/home/HomeBanner.vue'
import ExhibitionHighlights from '@/components/home/ExhibitionHighlights.vue'
import FeaturedCollections from '@/components/home/FeaturedCollections.vue'
import LatestNews from '@/components/home/LatestNews.vue'
</script>

<style scoped>
.home-page {
  min-height: 100vh;
}
</style>