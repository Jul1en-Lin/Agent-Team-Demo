<template>
  <div class="guide-view">
    <div class="content">
      <h1>塔罗牌占卜指南</h1>
      <div class="guide-content">
        <section>
          <h2>什么是塔罗牌？</h2>
          <p>塔罗牌是一套象征符号系统，包含 78 张牌，分为大阿卡纳（22张）和小阿卡纳（56张）。</p>
        </section>
        <section>
          <h2>如何使用？</h2>
          <ol>
            <li>静心思考你想询问的问题</li>
            <li>按照引导完成洗牌、切牌</li>
            <li>抽取一张牌获得指引</li>
          </ol>
        </section>
        <section>
          <h2>正位与逆位</h2>
          <p>正位：牌面正向，通常代表积极的含义</p>
          <p>逆位：牌面倒置，通常代表需要反思的警示</p>
        </section>
      </div>
      <el-button type="primary" size="large" @click="startDivination">
        开始占卜
      </el-button>
    </div>
  </div>
</template>

<script setup lang="ts">
import { useRouter } from 'vue-router'

const router = useRouter()

const startDivination = () => {
  router.push('/preparation')
}
</script>

<style scoped>
.guide-view {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 20px;
}

.content {
  max-width: 700px;
  text-align: center;
}

h1 {
  font-size: 2.5rem;
  margin-bottom: 2rem;
  background: linear-gradient(45deg, #ffd700, #ff6b6b);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
}

.guide-content {
  text-align: left;
  background: rgba(255, 255, 255, 0.05);
  border-radius: 12px;
  padding: 2rem;
  margin-bottom: 2rem;
}

section {
  margin-bottom: 1.5rem;
}

section:last-child {
  margin-bottom: 0;
}

h2 {
  color: #ffd700;
  margin-bottom: 0.75rem;
  font-size: 1.25rem;
}

p, ol {
  color: rgba(255, 255, 255, 0.85);
  line-height: 1.8;
}

ol {
  padding-left: 1.5rem;
}

li {
  margin-bottom: 0.5rem;
}
</style>
