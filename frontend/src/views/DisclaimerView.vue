<template>
  <div class="disclaimer-view">
    <div class="content">
      <h1>欢迎使用塔罗牌占卜</h1>
      <div class="disclaimer-box">
        <h2>风险提示</h2>
        <p>塔罗牌占卜仅供娱乐参考，结果不应作为人生重大决策的唯一依据。</p>
        <p>请理性看待占卜结果，保持独立思考。</p>
      </div>
      <el-button type="primary" size="large" @click="acceptDisclaimer">
        我已了解，开始使用
      </el-button>
    </div>
  </div>
</template>

<script setup lang="ts">
import { useRouter } from 'vue-router'

const router = useRouter()

const acceptDisclaimer = () => {
  localStorage.setItem('disclaimerAccepted', 'true')
  router.push('/guide')
}
</script>

<style scoped>
.disclaimer-view {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 20px;
}

.content {
  text-align: center;
  max-width: 600px;
}

h1 {
  font-size: 2.5rem;
  margin-bottom: 2rem;
  background: linear-gradient(45deg, #ffd700, #ff6b6b);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
}

.disclaimer-box {
  background: rgba(255, 255, 255, 0.1);
  border-radius: 12px;
  padding: 2rem;
  margin-bottom: 2rem;
  border: 1px solid rgba(255, 215, 0, 0.3);
}

.disclaimer-box h2 {
  color: #ffd700;
  margin-bottom: 1rem;
}

.disclaimer-box p {
  line-height: 1.8;
  margin-bottom: 0.5rem;
  color: rgba(255, 255, 255, 0.9);
}
</style>
