<template>
  <div class="result-view">
    <div v-if="store.isLoading" class="loading-state">
      <el-icon class="loading-icon"><Loading /></el-icon>
      <p>正在解读牌意...</p>
    </div>

    <div v-else-if="store.error" class="error-state">
      <el-icon class="error-icon"><CircleClose /></el-icon>
      <p>{{ store.error }}</p>
      <el-button @click="retry">重试</el-button>
    </div>

    <div v-else-if="store.result" class="result-content">
      <h1>你的占卜结果</h1>

      <div class="result-layout">
        <div class="card-section">
          <CardDisplay
            :card="store.result.card"
            :position="store.result.position"
            :language="store.language"
          />
        </div>

        <div class="interpretation-section">
          <InterpretationPanel
            :interpretation="store.result.interpretation"
          />
        </div>
      </div>

      <div class="actions">
        <el-button type="primary" size="large" @click="newDivination">
          再次占卜
        </el-button>
        <el-button size="large" @click="shareResult">
          分享结果
        </el-button>
      </div>
    </div>

    <div v-else class="empty-state">
      <p>还没有占卜结果</p>
      <el-button type="primary" @click="goToDivination">
        去占卜
      </el-button>
    </div>
  </div>
</template>

<script setup lang="ts">
import { useRouter } from 'vue-router'
import { useDivinationStore } from '@/stores/divination'
import { Loading, CircleClose } from '@element-plus/icons-vue'
import CardDisplay from '@/components/CardDisplay.vue'
import InterpretationPanel from '@/components/InterpretationPanel.vue'
import { ElMessage } from 'element-plus'

const router = useRouter()
const store = useDivinationStore()

const newDivination = () => {
  store.clearResult()
  router.push('/preparation')
}

const goToDivination = () => {
  router.push('/preparation')
}

const retry = () => {
  store.clearResult()
  router.push('/divination')
}

const shareResult = () => {
  if (store.result) {
    const text = `我在塔罗牌占卜中抽到了【${store.cardName}】${store.isReversed ? '逆位' : '正位'}！`
    if (navigator.share) {
      navigator.share({
        title: '塔罗牌占卜结果',
        text: text
      })
    } else {
      navigator.clipboard.writeText(text)
      ElMessage.success('结果已复制到剪贴板')
    }
  }
}
</script>

<style scoped>
.result-view {
  min-height: 100vh;
  padding: 2rem;
  display: flex;
  flex-direction: column;
  align-items: center;
}

.loading-state,
.error-state,
.empty-state {
  flex: 1;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  gap: 1rem;
}

.loading-icon {
  font-size: 3rem;
  color: #ffd700;
  animation: spin 1s linear infinite;
}

@keyframes spin {
  from { transform: rotate(0deg); }
  to { transform: rotate(360deg); }
}

.error-icon {
  font-size: 3rem;
  color: #f44336;
}

h1 {
  font-size: 2rem;
  margin-bottom: 2rem;
  background: linear-gradient(45deg, #ffd700, #ff6b6b);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
}

.result-content {
  width: 100%;
  max-width: 1000px;
}

.result-layout {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 3rem;
  margin-bottom: 3rem;
}

@media (max-width: 768px) {
  .result-layout {
    grid-template-columns: 1fr;
    gap: 2rem;
  }
}

.card-section {
  display: flex;
  justify-content: center;
}

.interpretation-section {
  display: flex;
  flex-direction: column;
  justify-content: center;
}

.actions {
  display: flex;
  gap: 1rem;
  justify-content: center;
}
</style>
