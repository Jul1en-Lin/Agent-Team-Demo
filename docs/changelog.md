# 变更日志 (Changelog)

本文档记录项目的所有重要变更。

## 版本记录

| 日期 | 版本 | 变更项 | 作者 | 关联 Issue |
|-----|-----|-------|-----|-----------|
| 2026-04-10 | - | 后端 API 实现完成 | Backend Developer | - |
| 2026-04-10 | - | 前端 UI 实现完成 | Frontend Developer | - |
| 2026-04-10 | - | QA 测试策略与实施 | QA Engineer | - |
| 2026-04-10 | - | 后端测试代码（10个测试方法） | QA Engineer | - |
| 2026-04-10 | - | 前端测试代码（13个测试方法） | QA Engineer | - |
| 2026-04-10 | - | 代码审查报告 | QA Engineer | - |

---

## 2026-04-10

### Backend Developer
- [完成] Spring Boot 项目初始化 (pom.xml, Application.java)
- [完成] Card 领域模型 (Card.java, ArcanaType.java, CardPosition.java)
- [完成] DTOs (DivinationRequest, DivinationResult, Interpretation, ApiResponse, ErrorResponse)
- [完成] 塔罗牌 JSON 数据文件 (2张样本牌)
- [完成] CardDataLoader 数据加载组件
- [完成] DivinationService 占卜核心逻辑 (随机抽牌 + 正逆位判定)
- [完成] CardsController (GET /api/v1/cards, GET /api/v1/cards/{id})
- [完成] DivinationController (POST /api/v1/divination)
- [完成] 全局异常处理 (GlobalExceptionHandler)
- [完成] CORS 配置 (WebConfig)
- [完成] JaCoCo 覆盖率插件配置
- [完成] 单元测试 (CardTest, DivinationServiceProbabilityTest)

---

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
- [完成] CardDeck 洗牌动画组件
- [完成] 页面过渡动画
- [完成] 生产构建

---

## 2026-04-10

### QA Engineer
- [完成] 测试策略文档 (`docs/testing-strategy.md`)
- [完成] 测试用例文档（16个用例）
- [完成] 后端概率分布测试 (`DivinationServiceProbabilityTest.java`)
- [完成] 后端 API 集成测试 (`DivinationControllerIntegrationTest.java`)
- [完成] 前端组件测试 (`CardDisplay.spec.ts`, `CardDeck.spec.ts`)
- [完成] 前端 Store 测试 (`divination.spec.ts`)
- [完成] Vitest 配置 (`vitest.config.ts`)
- [完成] 代码审查清单 (`docs/code-review-checklist.md`)
- [完成] 后端代码审查报告 (`docs/backend-code-review.md`)
- [完成] 前端代码审查报告 (`docs/frontend-code-review.md`)
- [完成] Bug 报告模板 (`.github/ISSUE_TEMPLATE/bug_report.md`)
- [完成] 质量门禁脚本 (`scripts/quality-gate.sh`)
- [完成] QA 总结报告 (`docs/qa-report.md`)

---

## 变更类型说明

- `feat`: 新功能
- `fix`: Bug 修复
- `docs`: 文档更新
- `refactor`: 代码重构
- `test`: 测试相关
- `chore`: 构建/工具变更
