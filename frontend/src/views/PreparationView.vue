<template>
  <div class="preparation-view">
    <div class="content">
      <h1>准备占卜</h1>
      <div class="preparation-form">
        <p class="hint">请集中精神，在心中默念你想询问的问题...</p>

        <el-form :model="form" label-position="top">
          <el-form-item label="选择语言">
            <el-radio-group v-model="form.language">
              <el-radio-button label="zh">中文</el-radio-button>
              <el-radio-button label="en">English</el-radio-button>
            </el-radio-group>
          </el-form-item>

          <el-form-item label="问题类型">
            <el-radio-group v-model="form.questionType">
              <el-radio-button label="general">综合</el-radio-button>
              <el-radio-button label="love">感情</el-radio-button>
              <el-radio-button label="career">事业</el-radio-button>
              <el-radio-button label="health">健康</el-radio-button>
            </el-radio-group>
          </el-form-item>
        </el-form>
      </div>

      <el-button
        type="primary"
        size="large"
        :disabled="!isReady"
        @click="proceedToDivination"
      >
        我准备好了
      </el-button>
    </div>
  </div>
</template>

<script setup lang="ts">
import { reactive, computed } from 'vue'
import { useRouter } from 'vue-router'
import { useDivinationStore } from '@/stores/divination'

const router = useRouter()
const store = useDivinationStore()

const form = reactive({
  language: 'zh',
  questionType: 'general'
})

const isReady = computed(() => form.language && form.questionType)

const proceedToDivination = () => {
  store.setLanguage(form.language)
  store.setQuestionType(form.questionType)
  router.push('/divination')
}
</script>

<style scoped>
.preparation-view {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 20px;
}

.content {
  max-width: 500px;
  text-align: center;
}

h1 {
  font-size: 2.5rem;
  margin-bottom: 2rem;
  background: linear-gradient(45deg, #ffd700, #ff6b6b);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
}

.preparation-form {
  background: rgba(255, 255, 255, 0.05);
  border-radius: 12px;
  padding: 2rem;
  margin-bottom: 2rem;
  text-align: left;
}

.hint {
  color: rgba(255, 255, 255, 0.7);
  margin-bottom: 1.5rem;
  font-style: italic;
}

:deep(.el-form-item__label) {
  color: #ffd700 !important;
}
</style>
