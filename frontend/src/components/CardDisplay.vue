<template>
  <div
    class="card-display"
    :class="{ reversed: isReversed }"
  >
    <div class="card-frame">
      <div class="card-image-placeholder">
        <span class="card-symbol">{{ getCardSymbol(card.id) }}</span>
      </div>
      <div class="card-info">
        <h3 class="card-name">{{ cardName }}</h3>
        <div class="position-badge" :class="position.toLowerCase()">
          {{ positionLabel }}
        </div>
      </div>
    </div>
    <div class="keywords">
      <el-tag
        v-for="keyword in displayKeywords"
        :key="keyword"
        size="small"
        effect="dark"
      >
        {{ keyword }}
      </el-tag>
    </div>
  </div>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import type { Card } from '@/types'

const props = defineProps<{
  card: Card
  position: 'UPRIGHT' | 'REVERSED'
  language: string
}>()

const isReversed = computed(() => props.position === 'REVERSED')

const cardName = computed(() => {
  return props.language === 'zh' ? props.card.name : props.card.nameEn
})

const positionLabel = computed(() => {
  if (props.language === 'zh') {
    return isReversed.value ? '逆位' : '正位'
  }
  return isReversed.value ? 'Reversed' : 'Upright'
})

const displayKeywords = computed(() => {
  const keywords = props.card.keywords || []
  return props.language === 'zh'
    ? keywords.slice(0, 3)
    : keywords.slice(0, 3)
})

const getCardSymbol = (id: string) => {
  const symbols: Record<string, string> = {
    fool: '🃏',
    magician: '🎭',
    'high-priestess': '🌙',
    empress: '👑',
    emperor: '⚔️'
  }
  return symbols[id] || '✦'
}
</script>

<style scoped>
.card-display {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 1rem;
}

.card-frame {
  width: 200px;
  background: linear-gradient(135deg, #2d1b4e 0%, #1a1a2e 100%);
  border-radius: 16px;
  border: 3px solid #ffd700;
  overflow: hidden;
  box-shadow: 0 10px 40px rgba(0, 0, 0, 0.4);
  transition: transform 0.5s ease;
}

.reversed .card-frame {
  transform: rotate(180deg);
}

.card-image-placeholder {
  height: 280px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(180deg, #3d2463 0%, #1a1a2e 100%);
}

.card-symbol {
  font-size: 5rem;
  opacity: 0.8;
}

.card-info {
  padding: 1rem;
  text-align: center;
  background: rgba(0, 0, 0, 0.3);
}

.card-name {
  color: #ffd700;
  font-size: 1.25rem;
  margin-bottom: 0.5rem;
}

.position-badge {
  display: inline-block;
  padding: 4px 12px;
  border-radius: 12px;
  font-size: 0.875rem;
  font-weight: 500;
}

.position-badge.upright {
  background: rgba(76, 175, 80, 0.3);
  color: #4caf50;
}

.position-badge.reversed {
  background: rgba(244, 67, 54, 0.3);
  color: #f44336;
}

.keywords {
  display: flex;
  flex-wrap: wrap;
  gap: 0.5rem;
  justify-content: center;
}

:deep(.el-tag) {
  background: rgba(255, 215, 0, 0.2) !important;
  border-color: #ffd700 !important;
  color: #ffd700 !important;
}
</style>
