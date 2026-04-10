# 🔮 塔罗牌占卜 Web 应用

[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.5-green.svg)](https://spring.io/projects/spring-boot)
[![Vue.js](https://img.shields.io/badge/Vue.js-3.4-blue.svg)](https://vuejs.org/)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

一个基于 **Agent Teams 协作开发模式** 构建的塔罗牌占卜 Web 应用，采用前后端分离架构，支持完整的占卜流程体验。

## ✨ 功能特性

- 🎴 **完整塔罗牌体系**：包含 78 张标准韦特塔罗牌（22 张大阿卡纳 + 56 张小阿卡纳）
- 🔀 **随机抽牌算法**：真正的随机抽牌，支持正逆位判定（50% 概率）
- 🌐 **多语言支持**：中文、英文双语切换
- 📋 **多种问题类型**：综合、感情、事业、健康四大类别
- 🎨 **精美 UI 设计**：深色主题配合金色点缀，营造神秘氛围
- 📱 **响应式布局**：适配桌面和移动设备
- ⚡ **流畅动画**：洗牌、切牌、抽牌交互动画

## 🏗️ 项目架构

```
tarot-divination/
├── backend/                 # Spring Boot 后端
│   ├── src/main/java/       # Java 源码
│   ├── src/test/java/       # 单元测试
│   └── src/main/resources/  # 配置文件和数据
├── frontend/                # Vue 3 前端
│   ├── src/views/           # 页面视图
│   ├── src/components/      # 可复用组件
│   ├── src/stores/          # Pinia 状态管理
│   └── src/api/             # API 服务层
└── docs/                    # 项目文档
```

## 🛠️ 技术栈

### 后端
- **框架**：Spring Boot 3.2.5
- **语言**：Java 17
- **构建工具**：Maven
- **测试**：JUnit 5 + Mockito
- **数据存储**：JSON 文件（MVP 阶段）

### 前端
- **框架**：Vue 3 + TypeScript
- **构建工具**：Vite
- **状态管理**：Pinia
- **UI 组件库**：Element Plus
- **HTTP 客户端**：Axios
- **测试**：Vitest

## 🚀 快速开始

### 环境要求
- Java 17+
- Node.js 18+
- Maven 3.8+

### 1. 克隆项目

```bash
git clone https://github.com/Jul1en-Lin/Agent-Team-Demo.git
cd Agent-Team-Demo
```

### 2. 启动后端服务

```bash
cd backend
mvn spring-boot:run
```

后端服务将在 http://localhost:8080 启动

### 3. 启动前端开发服务器

```bash
cd frontend
npm install
npm run dev
```

前端服务将在 http://localhost:5173 启动

### 4. 访问应用

打开浏览器访问 http://localhost:5173，开始你的塔罗牌占卜之旅！

## 📡 API 文档

### 获取所有塔罗牌

```http
GET /api/v1/cards
```

**响应示例：**
```json
{
  "success": true,
  "data": [
    {
      "id": "fool",
      "name": "愚人",
      "nameEn": "The Fool",
      "arcana": "MAJOR",
      "number": 0,
      "imageUrl": "/images/cards/fool.jpg",
      "keywords": ["开端", "自由", "冒险"]
    }
  ]
}
```

### 获取单张牌详情

```http
GET /api/v1/cards/{id}
```

### 执行占卜

```http
POST /api/v1/divination
Content-Type: application/json

{
  "language": "zh",
  "questionType": "general"
}
```

**响应示例：**
```json
{
  "success": true,
  "data": {
    "card": {
      "id": "magician",
      "name": "魔术师",
      "nameEn": "The Magician",
      "arcana": "MAJOR",
      "number": 1,
      "imageUrl": "/images/cards/magician.jpg",
      "keywords": ["创造力", "技能", "意志力"]
    },
    "position": "REVERSED",
    "interpretation": {
      "title": "逆位 - 魔术师",
      "meaning": "逆位的警示含义...",
      "advice": "保持开放心态，相信自己的直觉。"
    },
    "timestamp": "2026-04-10T08:31:34.820709200Z"
  }
}
```

## 🧪 测试

### 后端测试

```bash
cd backend
mvn test
mvn jacoco:report  # 生成覆盖率报告
```

### 前端测试

```bash
cd frontend
npm run test
```

## 📊 项目统计

| 类别 | 数量 |
|------|------|
| Git 提交 | 15+ |
| 后端 Java 文件 | 17 |
| 前端 Vue/TS 文件 | 19 |
| 测试方法 | 25 |
| 测试覆盖率 | 目标 ≥ 80% |

## 🤝 Agent Teams 协作模式

本项目采用 **Agent Teams 并行协作开发模式**：

- **Backend Developer Agent**：负责 Spring Boot API 开发
- **Frontend Developer Agent**：负责 Vue 3 UI 开发  
- **QA Engineer Agent**：负责测试策略、代码审查、质量门禁

三个 Agent 通过共享文档和 Git 协作，并行完成开发任务。

## 📁 关键文档

| 文档 | 路径 | 说明 |
|------|------|------|
| 项目规格 | `docs/project_spec.md` | PRD + EDD + Agent Teams 规范 |
| 变更日志 | `docs/changelog.md` | 开发进度记录 |
| 项目状态 | `docs/project_status.md` | 当前里程碑和待办 |
| 测试策略 | `docs/testing-strategy.md` | 测试计划 |
| 测试用例 | `docs/test-cases.md` | 16 个测试用例 |
| QA 报告 | `docs/qa-report.md` | 质量评估报告 |
| 代码审查 | `docs/backend-code-review.md` | 后端审查报告 |
| 代码审查 | `docs/frontend-code-review.md` | 前端审查报告 |

## 🗺️ 路线图

- [x] MVP 版本发布
  - [x] 后端 API 完整实现
  - [x] 前端 UI 完整实现
  - [x] 基础测试覆盖
  - [x] 代码审查完成
- [ ] 后续迭代
  - [ ] 补充完整 78 张塔罗牌数据
  - [ ] E2E 测试
  - [ ] 用户历史记录
  - [ ] 多种牌阵支持
  - [ ] AI 解读增强

## 📄 免责声明

塔罗牌占卜仅供娱乐参考，结果不应作为人生重大决策的唯一依据。请理性看待占卜结果，保持独立思考。

## 📜 License

[MIT License](LICENSE)

---

<p align="center">
  Built with ❤️ using Agent Teams
</p>
