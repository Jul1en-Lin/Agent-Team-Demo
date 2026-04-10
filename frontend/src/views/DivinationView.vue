<template>
  <div class="divination-view">
    <div class="progress-bar">
      <div class="progress-step" :class="{ active: step >= 1, completed: step > 1 }">1. 洗牌</div>
      <div class="progress-step" :class="{ active: step >= 2, completed: step > 2 }">2. 切牌</div>
      <div class="progress-step" :class="{ active: step >= 3 }">3. 抽牌</div>
    </div>

    <div class="divination-content">
      <div v-if="step === 1" class="step-content">
        <h2>第一步：洗牌</h2>
        <p class="instruction">在心中默念你的问题，然后点击牌组开始洗牌</p>
        <CardDeck
          :is-shuffling="isShuffling"
          @shuffle="startShuffling"
        />
      </div>

      <div v-else-if="step === 2" class="step-content">
        <h2>第二步：切牌</h2>
        <p class="instruction">选择切牌位置</p>
        <div class="cut-options">
          <el-button @click="cutDeck('left')">左边</el-button>
          <el-button @click="cutDeck('middle')">中间</el-button>
          <el-button @click="cutDeck('right')">右边</el-button>
        </div>
      </div>

      <div v-else-if="step === 3" class="step-content">
        <h2>第三步：抽牌</h2>
        <p class="instruction">点击牌背抽取你的命运之牌</p>
        <div class="draw-area">
          <div class="card-slot" @click="drawCard">
            <div class="card-back" v-if="!hasDrawn"></div>
            <div v-else class="drawn-message">已抽取</div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { useDivinationStore } from '@/stores/divination'
import { performDivination } from '@/api/divination'
import CardDeck from '@/components/CardDeck.vue'

const router = useRouter()
const store = useDivinationStore()

const step = ref(1)
const isShuffling = ref(false)
const hasDrawn = ref(false)

const startShuffling = () => {
  if (isShuffling.value) return

  isShuffling.value = true
  setTimeout(() => {
    isShuffling.value = false
    step.value = 2
  }, 2000)
}

const cutDeck = (position: string) => {
  console.log('Cut at:', position)
  step.value = 3
}

const drawCard = async () => {
  if (hasDrawn.value) return

  hasDrawn.value = true
  store.setLoading(true)

  try {
    const result = await performDivination({
      language: store.language,
      questionType: store.questionType
    })
    store.setResult(result)
    router.push('/result')
  } catch (error) {
    store.setError(error instanceof Error ? error.message : '占卜失败')
    hasDrawn.value = false
  } finally {
    store.setLoading(false)
  }
}
</script>

<style scoped>
.divination-view {
  min-height: 100vh;
  padding: 20px;
  display: flex;
  flex-direction: column;
}

.progress-bar {
  display: flex;
  justify-content: center;
  gap: 20px;
  margin-bottom: 3rem;
  padding-top: 2rem;
}

.progress-step {
  padding: 10px 20px;
  border-radius: 20px;
  background: rgba(255, 255, 255, 0.1);
  color: rgba(255, 255, 255, 0.5);
  font-size: 0.9rem;
  transition: all 0.3s ease;
}

.progress-step.active {
  background: rgba(255, 215, 0, 0.2);
  color: #ffd700;
}

.progress-step.completed {
  background: rgba(76, 175, 80, 0.2);
  color: #4caf50;
}

.divination-content {
  flex: 1;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
}

.step-content {
  text-align: center;
}

h2 {
  font-size: 1.75rem;
  margin-bottom: 1rem;
  color: #ffd700;
}

.instruction {
  color: rgba(255, 255, 255, 0.7);
  margin-bottom: 2rem;
}

.cut-options {
  display: flex;
  gap: 1rem;
}

.draw-area {
  margin-top: 2rem;
}

.card-slot {
  width: 150px;
  height: 240px;
  border-radius: 12px;
  cursor: pointer;
  transition: transform 0.3s ease;
}

.card-slot:hover {
  transform: scale(1.05);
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
}

.card-back::before {
  content: '✦';
  font-size: 3rem;
  color: #ffd700;
}

.drawn-message {
  width: 100%;
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #ffd700;
  font-size: 1.25rem;
}
</style>
