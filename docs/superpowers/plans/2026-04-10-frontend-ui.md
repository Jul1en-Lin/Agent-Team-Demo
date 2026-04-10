# 前端 UI 实施计划

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** 构建完整的 Vue 3 塔罗牌占卜前端应用，包含新手引导、占卜流程、结果展示

**Architecture:** 采用 Vue 3 组合式 API + Vite + Pinia 状态管理，页面路由管理用户流程

**Tech Stack:** Vue 3, Vite, TypeScript, Vue Router, Pinia, Axios, Element Plus

---

## 第一阶段：项目初始化与基础架构

### Task 1: 初始化 Vue 3 + Vite 项目

**Files:**
- Create: `frontend/package.json`
- Create: `frontend/vite.config.ts`
- Create: `frontend/tsconfig.json`
- Create: `frontend/index.html`
- Create: `frontend/src/main.ts`
- Create: `frontend/src/App.vue`

- [ ] **Step 1: 创建 package.json**

```json
{
  "name": "tarot-divination-frontend",
  "version": "1.0.0",
  "type": "module",
  "scripts": {
    "dev": "vite",
    "build": "vue-tsc && vite build",
    "preview": "vite preview",
    "test": "vitest",
    "test:coverage": "vitest run --coverage"
  },
  "dependencies": {
    "vue": "^3.4.21",
    "vue-router": "^4.3.0",
    "pinia": "^2.1.7",
    "axios": "^1.6.8",
    "element-plus": "^2.6.3"
  },
  "devDependencies": {
    "@vitejs/plugin-vue": "^5.0.4",
    "typescript": "^5.4.5",
    "vite": "^5.2.8",
    "vue-tsc": "^2.0.11",
    "vitest": "^1.4.0",
    "@vue/test-utils": "^2.4.5",
    "jsdom": "^24.0.0"
  }
}
```

- [ ] **Step 2: 创建 Vite 配置**

```typescript
import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'
import { resolve } from 'path'

export default defineConfig({
  plugins: [vue()],
  resolve: {
    alias: {
      '@': resolve(__dirname, 'src')
    }
  },
  server: {
    port: 5173,
    proxy: {
      '/api': {
        target: 'http://localhost:8080',
        changeOrigin: true
      }
    }
  }
})
```

- [ ] **Step 3: 创建 TypeScript 配置**

```json
{
  "compilerOptions": {
    "target": "ES2020",
    "useDefineForClassFields": true,
    "module": "ESNext",
    "lib": ["ES2020", "DOM", "DOM.Iterable"],
    "skipLibCheck": true,
    "moduleResolution": "bundler",
    "allowImportingTsExtensions": true,
    "resolveJsonModule": true,
    "isolatedModules": true,
    "noEmit": true,
    "jsx": "preserve",
    "strict": true,
    "noUnusedLocals": true,
    "noUnusedParameters": true,
    "noFallthroughCasesInSwitch": true,
    "baseUrl": ".",
    "paths": {
      "@/*": ["src/*"]
    }
  },
  "include": ["src/**/*.ts", "src/**/*.tsx", "src/**/*.vue"],
  "references": [{ "path": "./tsconfig.node.json" }]
}
```

- [ ] **Step 4: 创建入口 HTML**

```html
<!DOCTYPE html>
<html lang="zh-CN">
  <head>
    <meta charset="UTF-8" />
    <link rel="icon" type="image/svg+xml" href="/vite.svg" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>塔罗牌占卜</title>
  </head>
  <body>
    <div id="app"></div>
    <script type="module" src="/src/main.ts"></script>
  </body>
</html>
```

- [ ] **Step 5: 创建入口文件 main.ts**

```typescript
import { createApp } from 'vue'
import { createPinia } from 'pinia'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import router from './router'
import App from './App.vue'

const app = createApp(App)

app.use(createPinia())
app.use(router)
app.use(ElementPlus)

app.mount('#app')
```

- [ ] **Step 6: 创建根组件 App.vue**

```vue
<template>
  <div id="app">
    <router-view />
  </div>
</template>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

body {
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, 'Helvetica Neue', Arial, sans-serif;
  background: linear-gradient(135deg, #1a1a2e 0%, #16213e 100%);
  min-height: 100vh;
  color: #fff;
}

#app {
  min-height: 100vh;
}
</style>
```

- [ ] **Step 7: 安装依赖**

Run: `cd frontend && npm install`
Expected: 所有依赖安装成功

- [ ] **Step 8: 验证开发服务器可启动**

Run: `cd frontend && npm run dev`
Expected: 应用启动成功，访问 http://localhost:5173 显示空白页面

- [ ] **Step 9: Commit**

```bash
git add frontend/
git commit -m "chore(frontend): initialize Vue 3 + Vite + TypeScript project"
```

---

### Task 2: 配置 Vue Router 路由

**Files:**
- Create: `frontend/src/router/index.ts`
- Create: `frontend/src/views/DisclaimerView.vue`
- Create: `frontend/src/views/GuideView.vue`
- Create: `frontend/src/views/PreparationView.vue`
- Create: `frontend/src/views/DivinationView.vue`
- Create: `frontend/src/views/ResultView.vue`

- [ ] **Step 1: 创建路由配置**

```typescript
import { createRouter, createWebHistory } from 'vue-router'
import DisclaimerView from '@/views/DisclaimerView.vue'
import GuideView from '@/views/GuideView.vue'
import PreparationView from '@/views/PreparationView.vue'
import DivinationView from '@/views/DivinationView.vue'
import ResultView from '@/views/ResultView.vue'

const router = createRouter({
  history: createWebHistory(),
  routes: [
    {
      path: '/',
      name: 'disclaimer',
      component: DisclaimerView
    },
    {
      path: '/guide',
      name: 'guide',
      component: GuideView
    },
    {
      path: '/preparation',
      name: 'preparation',
      component: PreparationView
    },
    {
      path: '/divination',
      name: 'divination',
      component: DivinationView
    },
    {
      path: '/result',
      name: 'result',
      component: ResultView
    }
  ]
})

export default router
```

- [ ] **Step 2: 创建免责声明页面**

```vue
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
```

- [ ] **Step 3: 创建新手引导页面**

```vue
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
```

- [ ] **Step 4: 创建准备页面**

```vue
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
```

- [ ] **Step 5: 创建占卜页面骨架**

```vue
<template>
  <div class="divination-view">
    <h1>占卜进行中</h1>
    <!-- 洗牌、切牌、抽牌交互将在这里实现 -->
  </div>
</template>

<script setup lang="ts">
// 将在后续任务中实现
</script>

<style scoped>
.divination-view {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 20px;
}

h1 {
  font-size: 2rem;
  margin-bottom: 2rem;
  background: linear-gradient(45deg, #ffd700, #ff6b6b);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
}
</style>
```

- [ ] **Step 6: 创建结果页面骨架**

```vue
<template>
  <div class="result-view">
    <h1>占卜结果</h1>
    <!-- 结果展示将在这里实现 -->
  </div>
</template>

<script setup lang="ts">
// 将在后续任务中实现
</script>

<style scoped>
.result-view {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 20px;
}

h1 {
  font-size: 2rem;
  margin-bottom: 2rem;
  background: linear-gradient(45deg, #ffd700, #ff6b6b);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
}
</style>
```

- [ ] **Step 7: 验证路由工作正常**

Run: `cd frontend && npm run dev`
Expected: 访问 `/`, `/guide`, `/preparation` 等路由显示对应页面

- [ ] **Step 8: Commit**

```bash
git add frontend/src/router/
git add frontend/src/views/
git commit -m "feat(frontend): add Vue Router with 5 main views"
```

---

### Task 3: 创建 Pinia 状态管理

**Files:**
- Create: `frontend/src/stores/divination.ts`
- Create: `frontend/src/types/index.ts`
- Create: `frontend/src/stores/__tests__/divination.spec.ts`

- [ ] **Step 1: 创建类型定义**

```typescript
// frontend/src/types/index.ts

export interface Card {
  id: string
  name: string
  nameEn: string
  arcana: 'MAJOR' | 'MINOR'
  number: number
  imageUrl: string
  keywords: string[]
}

export interface Interpretation {
  title: string
  meaning: string
  advice: string
}

export interface DivinationResult {
  card: Card
  position: 'UPRIGHT' | 'REVERSED'
  interpretation: Interpretation
  timestamp: string
}

export interface DivinationRequest {
  language: string
  questionType: string
}

export interface ApiResponse<T> {
  success: boolean
  data: T
  errorCode?: string
  message?: string
}
```

- [ ] **Step 2: 创建状态存储**

```typescript
import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import type { DivinationResult, Card } from '@/types'

export const useDivinationStore = defineStore('divination', () => {
  // State
  const language = ref('zh')
  const questionType = ref('general')
  const result = ref<DivinationResult | null>(null)
  const isLoading = ref(false)
  const error = ref<string | null>(null)

  // Getters
  const hasResult = computed(() => result.value !== null)
  const cardName = computed(() => {
    if (!result.value) return ''
    return language.value === 'zh' 
      ? result.value.card.name 
      : result.value.card.nameEn
  })
  const isReversed = computed(() => 
    result.value?.position === 'REVERSED'
  )

  // Actions
  const setLanguage = (lang: string) => {
    language.value = lang
  }

  const setQuestionType = (type: string) => {
    questionType.value = type
  }

  const setResult = (newResult: DivinationResult) => {
    result.value = newResult
    error.value = null
  }

  const setError = (msg: string) => {
    error.value = msg
    result.value = null
  }

  const clearResult = () => {
    result.value = null
    error.value = null
  }

  const setLoading = (loading: boolean) => {
    isLoading.value = loading
  }

  return {
    language,
    questionType,
    result,
    isLoading,
    error,
    hasResult,
    cardName,
    isReversed,
    setLanguage,
    setQuestionType,
    setResult,
    setError,
    clearResult,
    setLoading
  }
})
```

- [ ] **Step 3: 编写状态存储测试**

```typescript
import { describe, it, expect, beforeEach } from 'vitest'
import { setActivePinia, createPinia } from 'pinia'
import { useDivinationStore } from '../divination'

describe('Divination Store', () => {
  beforeEach(() => {
    setActivePinia(createPinia())
  })

  it('should have default values', () => {
    const store = useDivinationStore()
    expect(store.language).toBe('zh')
    expect(store.questionType).toBe('general')
    expect(store.result).toBeNull()
    expect(store.isLoading).toBe(false)
    expect(store.error).toBeNull()
  })

  it('should update language', () => {
    const store = useDivinationStore()
    store.setLanguage('en')
    expect(store.language).toBe('en')
  })

  it('should update question type', () => {
    const store = useDivinationStore()
    store.setQuestionType('love')
    expect(store.questionType).toBe('love')
  })

  it('should set and clear result', () => {
    const store = useDivinationStore()
    const mockResult = {
      card: {
        id: 'fool',
        name: '愚人',
        nameEn: 'The Fool',
        arcana: 'MAJOR' as const,
        number: 0,
        imageUrl: '/images/fool.jpg',
        keywords: ['beginnings']
      },
      position: 'UPRIGHT' as const,
      interpretation: {
        title: '正位 - 愚人',
        meaning: '新的开始',
        advice: '保持开放'
      },
      timestamp: new Date().toISOString()
    }
    
    store.setResult(mockResult)
    expect(store.result).toEqual(mockResult)
    expect(store.hasResult).toBe(true)
    
    store.clearResult()
    expect(store.result).toBeNull()
    expect(store.hasResult).toBe(false)
  })

  it('should detect reversed position', () => {
    const store = useDivinationStore()
    store.setResult({
      card: {
        id: 'fool',
        name: '愚人',
        nameEn: 'The Fool',
        arcana: 'MAJOR' as const,
        number: 0,
        imageUrl: '/images/fool.jpg',
        keywords: ['beginnings']
      },
      position: 'REVERSED' as const,
      interpretation: {
        title: '逆位 - 愚人',
        meaning: '鲁莽行事',
        advice: '谨慎思考'
      },
      timestamp: new Date().toISOString()
    })
    expect(store.isReversed).toBe(true)
  })
})
```

- [ ] **Step 4: 运行测试验证通过**

Run: `cd frontend && npm run test`
Expected: 所有测试通过

- [ ] **Step 5: Commit**

```bash
git add frontend/src/stores/
git add frontend/src/types/
git commit -m "feat(frontend): add Pinia store for divination state management"
```

---

## 第二阶段：API 集成

### Task 4: 创建 API 服务层

**Files:**
- Create: `frontend/src/api/client.ts`
- Create: `frontend/src/api/divination.ts`
- Create: `frontend/src/api/cards.ts`
- Create: `frontend/src/api/__tests__/divination.spec.ts`

- [ ] **Step 1: 创建 Axios 客户端**

```typescript
import axios from 'axios'
import type { ApiResponse } from '@/types'

const apiClient = axios.create({
  baseURL: '/api/v1',
  timeout: 10000,
  headers: {
    'Content-Type': 'application/json'
  }
})

apiClient.interceptors.response.use(
  (response) => response.data,
  (error) => {
    const message = error.response?.data?.message || '网络错误，请稍后重试'
    return Promise.reject(new Error(message))
  }
)

export default apiClient
```

- [ ] **Step 2: 创建占卜 API**

```typescript
import apiClient from './client'
import type { ApiResponse, DivinationRequest, DivinationResult, Card } from '@/types'

export const performDivination = async (
  request: DivinationRequest
): Promise<DivinationResult> => {
  const response = await apiClient.post<ApiResponse<DivinationResult>>(
    '/divination',
    request
  )
  if (!response.success) {
    throw new Error(response.message || '占卜失败')
  }
  return response.data
}

export const getAllCards = async (): Promise<Card[]> => {
  const response = await apiClient.get<ApiResponse<Card[]>>('/cards')
  if (!response.success) {
    throw new Error(response.message || '获取牌组失败')
  }
  return response.data
}

export const getCardById = async (id: string): Promise<Card> => {
  const response = await apiClient.get<ApiResponse<Card>>(`/cards/${id}`)
  if (!response.success) {
    throw new Error(response.message || '获取牌面失败')
  }
  return response.data
}
```

- [ ] **Step 3: 编写 API 测试**

```typescript
import { describe, it, expect, vi, beforeEach } from 'vitest'
import { performDivination, getAllCards } from '../divination'
import apiClient from '../client'

vi.mock('../client', () => ({
  default: {
    post: vi.fn(),
    get: vi.fn()
  }
}))

describe('Divination API', () => {
  beforeEach(() => {
    vi.clearAllMocks()
  })

  it('should perform divination successfully', async () => {
    const mockResult = {
      success: true,
      data: {
        card: {
          id: 'fool',
          name: '愚人',
          nameEn: 'The Fool',
          arcana: 'MAJOR' as const,
          number: 0,
          imageUrl: '/images/fool.jpg',
          keywords: ['beginnings']
        },
        position: 'UPRIGHT' as const,
        interpretation: {
          title: '正位 - 愚人',
          meaning: '新的开始',
          advice: '保持开放'
        },
        timestamp: new Date().toISOString()
      }
    }
    
    vi.mocked(apiClient.post).mockResolvedValue(mockResult)
    
    const result = await performDivination({ language: 'zh', questionType: 'general' })
    expect(result.card.id).toBe('fool')
    expect(apiClient.post).toHaveBeenCalledWith('/divination', {
      language: 'zh',
      questionType: 'general'
    })
  })

  it('should throw error when divination fails', async () => {
    vi.mocked(apiClient.post).mockResolvedValue({
      success: false,
      message: '服务异常'
    })
    
    await expect(
      performDivination({ language: 'zh', questionType: 'general' })
    ).rejects.toThrow('服务异常')
  })

  it('should get all cards', async () => {
    const mockCards = {
      success: true,
      data: [
        { id: 'fool', name: '愚人', nameEn: 'The Fool', arcana: 'MAJOR' as const, number: 0, imageUrl: '/images/fool.jpg', keywords: ['beginnings'] }
      ]
    }
    
    vi.mocked(apiClient.get).mockResolvedValue(mockCards)
    
    const cards = await getAllCards()
    expect(cards).toHaveLength(1)
    expect(cards[0].id).toBe('fool')
  })
})
```

- [ ] **Step 4: 运行测试验证通过**

Run: `cd frontend && npm run test`
Expected: 所有测试通过

- [ ] **Step 5: Commit**

```bash
git add frontend/src/api/
git commit -m "feat(frontend): add API service layer with Axios client"
```

---

## 第三阶段：占卜流程页面实现

### Task 5: 实现洗牌交互页面

**Files:**
- Create: `frontend/src/components/CardDeck.vue`
- Modify: `frontend/src/views/DivinationView.vue`

- [ ] **Step 1: 创建牌组组件**

```vue
<template>
  <div class="card-deck" :class="{ shuffling: isShuffling }">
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
import { ref } from 'vue'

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
```

- [ ] **Step 2: 更新占卜页面**

```vue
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
```

- [ ] **Step 3: 验证页面交互**

Run: `cd frontend && npm run dev`
Expected: 
- 点击牌组开始洗牌动画
- 2秒后自动进入切牌步骤
- 选择切牌位置后进入抽牌步骤
- 点击抽牌调用 API（需要后端运行）

- [ ] **Step 4: Commit**

```bash
git add frontend/src/components/
git add frontend/src/views/DivinationView.vue
git commit -m "feat(frontend): implement divination flow with shuffle, cut, and draw"
```

---

## 第四阶段：结果展示页面

### Task 6: 实现结果展示页面

**Files:**
- Create: `frontend/src/components/CardDisplay.vue`
- Create: `frontend/src/components/InterpretationPanel.vue`
- Modify: `frontend/src/views/ResultView.vue`

- [ ] **Step 1: 创建牌面展示组件**

```vue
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
```

- [ ] **Step 2: 创建解读面板组件**

```vue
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
```

- [ ] **Step 3: 更新结果页面**

```vue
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
```

- [ ] **Step 4: 验证结果页面**

Run: `cd frontend && npm run dev`
Expected: 完成占卜流程后正确显示结果页面

- [ ] **Step 5: Commit**

```bash
git add frontend/src/components/CardDisplay.vue
git add frontend/src/components/InterpretationPanel.vue
git add frontend/src/views/ResultView.vue
git commit -m "feat(frontend): implement result view with card display and interpretation"
```

---

## 第五阶段：完善与优化

### Task 7: 添加牌面图片资源

**Files:**
- Create: `frontend/public/images/cards/.gitkeep`

- [ ] **Step 1: 创建图片目录结构**

Run: `mkdir -p frontend/public/images/cards`

- [ ] **Step 2: 添加占位说明**

由于完整 78 张塔罗牌图片需要外部资源，在 MVP 阶段使用符号占位符。
后续可替换为真实图片文件。

- [ ] **Step 3: Commit**

```bash
git add frontend/public/images/
git commit -m "chore(frontend): add card images directory structure"
```

---

### Task 8: 添加页面过渡动画

**Files:**
- Modify: `frontend/src/App.vue`

- [ ] **Step 1: 添加路由过渡动画**

```vue
<template>
  <div id="app">
    <router-view v-slot="{ Component }">
      <transition name="fade" mode="out-in">
        <component :is="Component" />
      </transition>
    </router-view>
  </div>
</template>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

body {
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, 'Helvetica Neue', Arial, sans-serif;
  background: linear-gradient(135deg, #1a1a2e 0%, #16213e 100%);
  min-height: 100vh;
  color: #fff;
}

#app {
  min-height: 100vh;
}

.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.3s ease;
}

.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}
</style>
```

- [ ] **Step 2: Commit**

```bash
git add frontend/src/App.vue
git commit -m "feat(frontend): add page transition animations"
```

---

### Task 9: 运行完整测试并构建

**Files:**
- Run: `frontend/package.json` scripts

- [ ] **Step 1: 运行单元测试**

Run: `cd frontend && npm run test`
Expected: 所有测试通过

- [ ] **Step 2: 构建生产版本**

Run: `cd frontend && npm run build`
Expected: 构建成功，`frontend/dist/` 目录生成

- [ ] **Step 3: 验证构建输出**

Run: `ls frontend/dist/`
Expected: 包含 index.html, assets/ 等文件

- [ ] **Step 4: Commit**

```bash
git add frontend/dist/
git commit -m "build(frontend): production build complete"
```

---

### Task 10: 更新项目文档

**Files:**
- Modify: `docs/architecture.md`
- Modify: `docs/changelog.md`
- Modify: `docs/project_status.md`

- [ ] **Step 1: 更新架构文档**

添加前端技术选型说明、组件设计决策。

- [ ] **Step 2: 更新变更日志**

```markdown
## 2026-04-10

### Frontend Developer
- [完成] Vue 3 + Vite + TypeScript 项目初始化
- [完成] Vue Router 路由配置（5个主要页面）
- [完成] Pinia 状态管理
- [完成] Axios API 服务层
- [完成] 免责声明页面
- [完成] 新手引导页面
- [完成] 准备页面（语言、问题类型选择）
- [完成] 占卜流程页面（洗牌、切牌、抽牌）
- [完成] 结果展示页面
- [完成] CardDisplay 和 InterpretationPanel 组件
- [完成] 页面过渡动画
- [完成] 生产构建
```

- [ ] **Step 3: 更新项目状态**

标记前端开发完成。

- [ ] **Step 4: Commit**

```bash
git add docs/
git commit -m "docs: update documentation with frontend implementation details"
```

---

## 计划自检清单

### 1. Spec 覆盖检查

| 规格要求 | 对应任务 |
|---------|---------|
| Vue 3 + Vite + TypeScript | Task 1 |
| Vue Router 页面导航 | Task 2 |
| Pinia 状态管理 | Task 3 |
| 风险免责声明页面 | Task 2 |
| 新手引导页面 | Task 2 |
| 占卜准备页面 | Task 2 |
| 洗牌交互 | Task 5 |
| 切牌交互 | Task 5 |
| 抽牌交互 | Task 5 |
| 结果展示页面 | Task 6 |
| 牌面展示 | Task 6 |
| 解读展示 | Task 6 |
| 多语言支持 | Task 3, Task 6 |
| API 集成 | Task 4 |

### 2. Placeholder 扫描

- [x] 无 "TBD", "TODO" 占位符
- [x] 所有组件包含完整实现
- [x] 所有测试包含具体代码

### 3. 类型一致性检查

- [x] 类型定义与后端 API 匹配
- [x] Store 状态与组件 Props 匹配
- [x] API 请求/响应类型一致

---

**计划完成！**

下一步执行选项：

1. **Subagent-Driven（推荐）** - 为每个 Task 创建独立的 subagent
2. **Inline Execution** - 在当前会话中使用 executing-plans skill 批量执行

请告诉我您希望如何执行此计划。