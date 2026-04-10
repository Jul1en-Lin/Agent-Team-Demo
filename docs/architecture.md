# 系统架构文档 (System Architecture)

## 架构图 (Architecture Diagram)

<!-- 在此插入系统架构图 -->
```
[架构图占位区域]
```

## 核心组件说明 (Core Components)

### 前端组件 (Frontend Components)

| 组件名称 | 职责描述 | 关键文件/模块 |
|---------|---------|--------------|
| 页面路由 | 管理5个主要页面的导航流程 | `src/router/index.ts` |
| 状态管理 | Pinia store 管理占卜状态 | `src/stores/divination.ts` |
| API 客户端 | Axios 封装，处理后端通信 | `src/api/client.ts`, `src/api/divination.ts` |
| 牌组组件 | 洗牌动画交互组件 | `src/components/CardDeck.vue` |
| 牌面展示 | 塔罗牌展示，支持正逆位 | `src/components/CardDisplay.vue` |
| 解读面板 | 占卜结果解读展示 | `src/components/InterpretationPanel.vue` |
| 免责声明页 | 风险提示和用户确认 | `src/views/DisclaimerView.vue` |
| 新手引导页 | 塔罗牌使用指南 | `src/views/GuideView.vue` |
| 准备页面 | 语言和问题类型选择 | `src/views/PreparationView.vue` |
| 占卜流程页 | 洗牌/切牌/抽牌流程 | `src/views/DivinationView.vue` |
| 结果展示页 | 占卜结果和解读展示 | `src/views/ResultView.vue` |

## 技术栈清单 (Tech Stack)

| 类别 | 技术选型 | 版本 | 用途说明 |
|-----|---------|-----|---------|
| 编程语言 | Java | 17+ | 后端开发 |
| 编程语言 | TypeScript | 5.4+ | 前端开发 |
| 前端框架 | Vue | 3.4+ | UI 框架 (组合式 API) |
| 前端路由 | Vue Router | 4.3+ | 页面导航 |
| 状态管理 | Pinia | 2.1+ | 全局状态管理 |
| UI 组件库 | Element Plus | 2.6+ | 表单、按钮等组件 |
| HTTP 客户端 | Axios | 1.6+ | API 通信 |
| 后端框架 | Spring Boot | 3.x | 后端服务 |
| 构建工具 | Vite | 5.2+ | 前端构建 |
| 构建工具 | Maven | - | 后端构建 |
| 测试框架 | Vitest | 1.4+ | 前端单元测试 |
| 测试框架 | JUnit 5 | - | 后端单元测试 |

## 架构决策记录 (Architecture Decision Records)

| 日期 | 决策内容 | 原因/背景 |
|-----|---------|----------|
| 2026-04-10 | 使用 Vue 3 组合式 API | 更好的 TypeScript 支持，逻辑复用更灵活 |
| 2026-04-10 | 使用 Pinia 进行状态管理 | Vue 官方推荐，TypeScript 支持好，API 简洁 |
| 2026-04-10 | 使用 Element Plus UI 库 | 成熟的 Vue 3 组件库，支持深色主题定制 |
| 2026-04-10 | 使用 Axios 拦截器处理响应 | 统一错误处理，简化组件代码 |
| 2026-04-10 | 深色主题 + 金色点缀 | 符合塔罗牌神秘氛围的设计语言 |
