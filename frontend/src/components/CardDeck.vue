<template>
  <div class="card-deck" :class="{ shuffling: isShuffling }" @click="handleClick">
    <div
      class="deck-card"
      v-for="n in 5"
      :key="n"
      :style="getCardStyle(n)"
    >
      <div class="card-back"></div>
    </div>
    <div class="deck-label" v-if="!isShuffling">点击开始洗牌</div>
    <div class="deck-label" v-else>洗牌中...</div>
  </div>
</template>

<script setup lang="ts">
const props = defineProps<{
  isShuffling: boolean
}>()

const emit = defineEmits<{
  shuffle: []
}>()

const getCardStyle = (index: number) => {
  const offset = (index - 3) * 2
  return {
    transform: `translateX(${offset}px) rotate(${offset}deg)`,
    zIndex: 6 - index
  }
}

const handleClick = () => {
  if (!props.isShuffling) {
    emit('shuffle')
  }
}
</script>

<style scoped>
.card-deck {
  position: relative;
  width: 150px;
  height: 240px;
  cursor: pointer;
  transition: transform 0.3s ease;
}

.card-deck:hover:not(.shuffling) {
  transform: scale(1.05);
}

.deck-card {
  position: absolute;
  width: 100%;
  height: 100%;
  border-radius: 12px;
  transition: all 0.3s ease;
}

.card-back {
  width: 100%;
  height: 100%;
  background: linear-gradient(135deg, #2d1b4e 0%, #1a1a2e 100%);
  border-radius: 12px;
  border: 2px solid #ffd700;
  display: flex;
  align-items: center;
  justify-content: center;
  box-shadow: 0 4px 15px rgba(0, 0, 0, 0.3);
}

.card-back::before {
  content: '✦';
  font-size: 2rem;
  color: #ffd700;
  opacity: 0.6;
}

.deck-label {
  position: absolute;
  bottom: -40px;
  left: 50%;
  transform: translateX(-50%);
  white-space: nowrap;
  color: rgba(255, 255, 255, 0.8);
  font-size: 0.9rem;
}

.shuffling .deck-card {
  animation: shuffle 0.5s ease-in-out infinite;
}

@keyframes shuffle {
  0%, 100% { transform: translateX(0) rotate(0deg); }
  25% { transform: translateX(-20px) rotate(-5deg); }
  75% { transform: translateX(20px) rotate(5deg); }
}
</style>
