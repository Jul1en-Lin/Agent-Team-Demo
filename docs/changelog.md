# 变更日志 (Changelog)

本文档记录项目的所有重要变更。

## 版本记录

| 日期 | 版本 | 变更项 | 作者 | 关联 Issue |
|-----|-----|-------|-----|-----------|
| 2026-04-10 | - | 后端 API 实现完成 | Backend Developer | - |
| 2026-04-10 | - | 创建测试策略文档 | QA Engineer | - |
| 2026-04-10 | - | 创建测试用例文档（16个用例） | QA Engineer | - |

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

## 变更类型说明

- `feat`: 新功能
- `fix`: Bug 修复
- `docs`: 文档更新
- `refactor`: 代码重构
- `test`: 测试相关
- `chore`: 构建/工具变更
