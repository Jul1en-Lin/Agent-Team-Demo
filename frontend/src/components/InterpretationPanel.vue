<template>
  <div class="interpretation-panel">
    <h3 class="panel-title">{{ interpretation.title }}</h3>

    <div class="section">
      <h4>含义</h4>
      <p>{{ interpretation.meaning }}</p>
    </div>

    <div class="section">
      <h4>建议</h4>
      <p>{{ interpretation.advice }}</p>
    </div>
  </div>
</template>

<script setup lang="ts">
import type { Interpretation } from '@/types'

defineProps<{
  interpretation: Interpretation
}>()
</script>

<style scoped>
.interpretation-panel {
  background: rgba(255, 255, 255, 0.05);
  border-radius: 12px;
  padding: 1.5rem;
  border: 1px solid rgba(255, 215, 0, 0.3);
}

.panel-title {
  color: #ffd700;
  font-size: 1.25rem;
  margin-bottom: 1rem;
  text-align: center;
}

.section {
  margin-bottom: 1.5rem;
}

.section:last-child {
  margin-bottom: 0;
}

.section h4 {
  color: rgba(255, 215, 0, 0.8);
  font-size: 1rem;
  margin-bottom: 0.5rem;
}

.section p {
  color: rgba(255, 255, 255, 0.85);
  line-height: 1.8;
}
</style>
