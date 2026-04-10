# 塔罗牌占卜 Web 应用 - 项目规格文档

> 文档版本: 1.0  
> 最后更新: 2026-04-10  
> 状态: 规划中

---

## 第一部分：PRD（产品需求文档）

### 1. 项目背景与目标

#### 1.1 本质意图
本项目是一个**学习型工程实践**，核心目标是通过构建塔罗牌占卜 Web 应用，深入掌握 **Agent Teams 协作开发模式**，并总结出可复用的协作模板与规范供未来项目使用。

#### 1.2 项目目标
- **主要目标**: 验证并掌握 Agent Teams 并行协作开发流程
- **次要目标**: 产出可分享的完整项目 Demo，包含技术实现与协作方法论
- **交付物**: 
  - 可运行的塔罗牌占卜 Web 应用
  - Agent Teams 协作模板/规范文档
  - 可供演示的完整项目仓库

### 2. 用户画像

#### 2.1 目标用户
- **主要用户**: 对塔罗牌占卜感兴趣的普通用户
- **用户特征**: 
  - 新手用户（默认假设）
  - 对塔罗牌文化有好奇心但缺乏专业知识
  - 期望获得简单、直观的占卜体验

#### 2.2 用户痛点
- 不了解塔罗牌占卜流程，需要引导
- 担心占卜结果的准确性和解读的权威性
- 希望获得清晰的牌义解释

### 3. 功能需求

#### 3.1 MVP 硬性边界（必须实现）

| 功能模块 | 需求描述 | 优先级 |
|---------|---------|--------|
| 牌组数据 | 标准韦特塔罗牌 78 张（22 张大阿卡纳 + 56 张小阿卡纳） | P0 |
| 抽牌机制 | 完全随机算法，支持正位/逆位判定 | P0 |
| 占卜流程 | 用户确认式交互：洗牌 → 切牌 → 抽牌 → 结果展示 | P0 |
| 结果展示 | 静态文本解释（支持正位/逆位不同解读） | P0 |
| 新手引导 | 占卜规则说明、使用引导、风险免责声明 | P0 |
| 单牌占卜 | 单次抽取一张牌进行解读 | P0 |
| 多语言支持 | 中文（默认）、英文 | P1 |

#### 3.2 扩展版本（后续迭代）

| 功能模块 | 需求描述 | 优先级 |
|---------|---------|--------|
| 用户账户 | 注册/登录系统，支持 JWT 认证 | P2 |
| 历史记录 | 保存占卜历史（时间、牌面、解读） | P2 |
| 多种牌阵 | 支持三张牌阵、凯尔特十字等复杂牌阵 | P3 |
| 视觉增强 | 牌面动画、翻转效果、主题切换 | P3 |
| AI 解读 | 基于大模型的个性化动态解读 | P4 |

### 4. 用户流程

```
[进入应用]
    ↓
[风险免责声明] ← 首次访问强制展示
    ↓
[新手引导页] ← 介绍塔罗牌基本规则
    ↓
[占卜准备页] ← 用户集中意念，准备问题
    ↓
[洗牌交互] ← 用户触发洗牌动画
    ↓
[切牌交互] ← 用户选择切牌位置
    ↓
[抽牌交互] ← 用户点击抽牌
    ↓
[结果展示页] ← 展示牌面、正逆位、解读
    ↓
[结束/重新占卜]
```

### 5. 成功指标

#### 5.1 技术指标
- 单张牌 API 响应时间 < 500ms
- 单元测试覆盖率 ≥ 80%
- 静态代码分析零严重警告

#### 5.2 业务指标
- 占卜流程可完整运行无报错
- 新手引导信息清晰可理解
- 正逆位判定逻辑准确

---

## 第二部分：EDD（工程设计文档）

### 1. 技术栈

#### 1.1 前端
- **框架**: Vue 3（组合式 API）
- **构建工具**: Vite
- **状态管理**: Pinia（如需要）
- **UI 组件**: Element Plus / Naive UI（待定）
- **HTTP 客户端**: Axios

#### 1.2 后端
- **框架**: Spring Boot 3.x
- **语言**: Java 17+
- **构建工具**: Maven/Gradle（待定）
- **API 风格**: RESTful

#### 1.3 数据存储（MVP）
- **牌组数据**: JSON 文件（`src/main/resources/data/tarot-cards.json`）
- **解释文本**: 内嵌在应用中（i18n 资源文件）
- **用户数据**: 无（纯内存/静态数据）

#### 1.4 部署
- **服务器**: Linux 自有服务器
- **部署方式**: 手动部署（JAR + 静态资源）
- **反向代理**: 不使用
- **CI/CD**: 暂不需要

### 2. 系统架构

#### 2.1 架构概览

```
┌─────────────────────────────────────────────────────────────┐
│                      客户端 (Vue 3)                          │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────────┐   │
│  │ 新手引导页   │  │ 占卜交互页   │  │ 结果展示页       │   │
│  └──────────────┘  └──────────────┘  └──────────────────┘   │
└──────────────────────────┬──────────────────────────────────┘
                           │ HTTP/REST
┌──────────────────────────▼──────────────────────────────────┐
│                   服务端 (Spring Boot)                       │
│  ┌──────────────────────────────────────────────────────┐   │
│  │                Controller 层                        │   │
│  │   ┌──────────────┐  ┌──────────────┐                │   │
│  │   │ Divination   │  │   Cards      │                │   │
│  │   │ Controller   │  │  Controller  │                │   │
│  │   └──────────────┘  └──────────────┘                │   │
│  └──────────────────────────────────────────────────────┘   │
│  ┌──────────────────────────────────────────────────────┐   │
│  │                Service 层                           │   │
│  │   ┌──────────────────────────────────────────────┐   │   │
│  │   │      DivinationService（占卜逻辑）           │   │   │
│  │   └──────────────────────────────────────────────┘   │   │
│  └──────────────────────────────────────────────────────┘   │
│  ┌──────────────────────────────────────────────────────┐   │
│  │                Data 层                              │   │
│  │   ┌──────────────┐  ┌──────────────┐                │   │
│  │   │ TarotCards   │  │  I18n        │                │   │
│  │   │  JSON        │  │  Messages    │                │   │
│  │   └──────────────┘  └──────────────┘                │   │
│  └──────────────────────────────────────────────────────┘   │
└─────────────────────────────────────────────────────────────┘
```

#### 2.2 模块划分

```
tarot-divination/
├── frontend/                 # Vue 3 前端项目
│   ├── src/
│   │   ├── views/           # 页面组件
│   │   ├── components/      # 公共组件
│   │   ├── api/             # API 接口定义
│   │   ├── stores/          # Pinia 状态管理
│   │   └── i18n/            # 国际化资源
│   └── package.json
├── backend/                  # Spring Boot 后端项目
│   ├── src/main/java/
│   │   ├── controller/      # 控制器层
│   │   ├── service/         # 业务逻辑层
│   │   ├── dto/             # 数据传输对象
│   │   └── exception/       # 全局异常处理
│   └── src/main/resources/
│       └── data/
│           └── tarot-cards.json
└── docs/                     # 项目文档
    ├── PRD.md
    ├── EDD.md
    ├── architecture.md       # 架构决策记录
    ├── changelog.md          # 变更日志
    └── project_status.md     # 项目状态看板
```

### 3. API 设计

#### 3.1 接口规范
- **协议**: HTTP/1.1
- **格式**: JSON
- **编码**: UTF-8
- **版本控制**: URL 路径（`/api/v1/...`）

#### 3.2 错误响应格式
```json
{
  "code": "ERROR_CODE",
  "message": "用户友好的错误描述",
  "timestamp": "2026-04-10T12:00:00Z",
  "path": "/api/v1/divination"
}
```

#### 3.3 核心端点

##### POST /api/v1/divination
执行占卜，返回抽牌结果

**请求体:**
```json
{
  "language": "zh",        // 语言: zh | en
  "questionType": "general" // 问题类型: general | love | career | health
}
```

**响应体:**
```json
{
  "success": true,
  "data": {
    "card": {
      "id": "fool",
      "name": "愚人",
      "nameEn": "The Fool",
      "imageUrl": "/images/cards/fool.jpg",
      "keywords": ["开端", "自由", "冒险"]
    },
    "position": "upright",     // upright | reversed
    "interpretation": {
      "title": "正位 - 愚人",
      "meaning": "新的开始，充满潜力和可能性...",
      "advice": "保持开放的心态，勇敢迈出第一步..."
    },
    "timestamp": "2026-04-10T12:00:00Z"
  }
}
```

##### GET /api/v1/cards
获取所有塔罗牌基础信息

**查询参数:**
- `language`: 语言（zh | en）
- `arcana`: 牌组类型（major | minor | all）

**响应体:**
```json
{
  "success": true,
  "data": [
    {
      "id": "fool",
      "name": "愚人",
      "nameEn": "The Fool",
      "arcana": "major",
      "number": 0,
      "imageUrl": "/images/cards/fool.jpg",
      "keywords": ["开端", "自由", "冒险"]
    }
  ]
}
```

##### GET /api/v1/cards/{id}
获取单张牌的详细信息

**响应体:**
```json
{
  "success": true,
  "data": {
    "id": "fool",
    "name": "愚人",
    "nameEn": "The Fool",
    "arcana": "major",
    "number": 0,
    "imageUrl": "/images/cards/fool.jpg",
    "keywords": ["开端", "自由", "冒险"],
    "uprightMeaning": "新的开始，天真，自发性...",
    "reversedMeaning": "鲁莽，冒险，轻信...",
    "element": "空气",
    "planet": "天王星"
  }
}
```

### 4. 数据模型

#### 4.1 塔罗牌数据结构 (JSON)

```json
{
  "cards": [
    {
      "id": "fool",
      "name": {
        "zh": "愚人",
        "en": "The Fool"
      },
      "arcana": "major",
      "number": 0,
      "image": "fool.jpg",
      "keywords": {
        "zh": ["开端", "自由", "冒险"],
        "en": ["beginnings", "freedom", "adventure"]
      },
      "meanings": {
        "upright": {
          "zh": {
            "general": "新的开始，充满潜力和可能性...",
            "love": "在感情上将迎来新的机遇...",
            "career": "工作中可能出现意想不到的机会..."
          },
          "en": {
            "general": "New beginnings, filled with potential...",
            "love": "New opportunities in relationships...",
            "career": "Unexpected opportunities at work..."
          }
        },
        "reversed": {
          "zh": {
            "general": "鲁莽行事，缺乏计划...",
            "love": "感情中过于冲动...",
            "career": "工作中冒险过度..."
          },
          "en": {
            "general": "Acting recklessly, lack of planning...",
            "love": "Being too impulsive in relationships...",
            "career": "Taking unnecessary risks at work..."
          }
        }
      },
      "element": "air",
      "planet": "uranus"
    }
  ]
}
```

#### 4.2 后端 DTO

```java
// Card.java
public record Card(
    String id,
    String name,
    String nameEn,
    ArcanaType arcana,
    Integer number,
    String imageUrl,
    List<String> keywords
) {}

// DivinationRequest.java
public record DivinationRequest(
    String language,
    String questionType
) {}

// DivinationResult.java
public record DivinationResult(
    Card card,
    CardPosition position,
    Interpretation interpretation,
    Instant timestamp
) {}

// Interpretation.java
public record Interpretation(
    String title,
    String meaning,
    String advice
) {}

// CardPosition.java
public enum CardPosition {
    UPRIGHT, REVERSED
}

// ArcanaType.java
public enum ArcanaType {
    MAJOR, MINOR
}
```

### 5. 核心业务逻辑

#### 5.1 抽牌算法

```java
@Service
public class DivinationService {
    
    public DivinationResult performDivination(DivinationRequest request) {
        // 1. 从牌组中随机选择一张牌
        Card card = drawRandomCard();
        
        // 2. 判定正逆位（50% 概率）
        CardPosition position = determinePosition();
        
        // 3. 根据语言和问题类型获取解读
        Interpretation interpretation = getInterpretation(
            card, 
            position, 
            request.language(), 
            request.questionType()
        );
        
        // 4. 组装结果
        return new DivinationResult(card, position, interpretation, Instant.now());
    }
    
    private CardPosition determinePosition() {
        return Math.random() < 0.5 ? CardPosition.UPRIGHT : CardPosition.REVERSED;
    }
}
```

### 6. 全局异常处理

```java
@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(CardNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleCardNotFound(CardNotFoundException ex) {
        ErrorResponse error = new ErrorResponse(
            "CARD_NOT_FOUND",
            ex.getMessage(),
            Instant.now(),
            request.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
    
    @ExceptionHandler(InvalidLanguageException.class)
    public ResponseEntity<ErrorResponse> handleInvalidLanguage(InvalidLanguageException ex) {
        ErrorResponse error = new ErrorResponse(
            "INVALID_LANGUAGE",
            "不支持的语言: " + ex.getLanguage(),
            Instant.now(),
            request.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
        ErrorResponse error = new ErrorResponse(
            "INTERNAL_ERROR",
            "服务器内部错误，请稍后重试",
            Instant.now(),
            request.getRequestURI()
        );
        // 记录详细错误日志
        log.error("Unexpected error: ", ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}
```

### 7. 测试策略

#### 7.1 测试层级

| 测试类型 | 覆盖率目标 | 工具 | 说明 |
|---------|-----------|------|------|
| 单元测试 | ≥ 80% | JUnit 5 + Mockito | 业务逻辑、工具类 |
| 集成测试 | 核心流程 | Spring Boot Test | Controller、Service 集成 |
| E2E 测试 | 不适用 | - | 暂不需要 |

#### 7.2 关键测试场景

**后端单元测试:**
- 抽牌随机性验证（分布均匀性）
- 正逆位判定概率验证
- 多语言解读获取逻辑
- 边界条件处理（空牌组、无效语言）

**集成测试:**
- `/api/v1/divination` 端到端流程
- `/api/v1/cards` 数据完整性验证
- 错误响应格式验证

### 8. 部署方案

#### 8.1 部署架构

```
用户请求 → Linux 服务器
              ↓
        ┌─────┴─────┐
        ↓           ↓
    Spring Boot   静态资源
    (8080端口)    (Vue 构建产物)
        ↑
    内嵌 Tomcat
```

#### 8.2 部署步骤

1. **后端部署**
   ```bash
   # 构建 JAR
   ./mvnw clean package
   
   # 上传到服务器
   scp target/tarot-divination.jar user@server:/opt/tarot/
   
   # 启动服务
   java -jar tarot-divination.jar --spring.profiles.active=prod
   ```

2. **前端部署**
   ```bash
   # 构建生产包
   npm run build
   
   # 上传静态资源
   scp -r dist/* user@server:/opt/tarot/static/
   ```

#### 8.3 Bug 管理流程

- 任何代理发现 Bug 时，使用 `/create-issue` 命令创建 GitHub Issue
- Issue 模板应包含：问题描述、复现步骤、期望行为、实际行为
- 测试人员代理负责验证修复并关闭 Issue

---

## 第三部分：Agent Teams 协作规范

### 1. 代理角色定义

#### 1.1 前端开发代理 (Frontend Developer)

**职责范围:**
- Vue 3 应用架构设计与实现
- 用户界面组件开发
- 前后端 API 对接
- 前端性能优化

**决策权限:**
- 前端技术选型（UI 库、状态管理方案）
- 组件结构设计
- 样式方案选择

**交付物:**
- `frontend/` 目录下的所有代码
- 前端 API 接口定义文档

#### 1.2 后端开发代理 (Backend Developer)

**职责范围:**
- Spring Boot 服务架构设计
- RESTful API 设计与实现
- 业务逻辑实现
- 数据模型定义

**决策权限:**
- API 接口设计（最终拍板权）
- 数据库选型（扩展版本）
- 全局异常处理策略
- 技术分歧时的最终决策权

**交付物:**
- `backend/` 目录下的所有代码
- API 接口文档
- 数据模型定义

#### 1.3 测试人员代理 (QA Engineer)

**职责范围:**
- 测试策略制定
- 单元测试编写指导
- 代码审查参与（早期介入）
- Bug 跟踪与验证
- 质量门禁把控

**决策权限:**
- 测试覆盖率标准
- Bug 严重程度判定
- 发布质量评估

**交付物:**
- 测试计划文档
- 测试用例
- Bug 报告与验证记录

### 2. 记忆与规则管理

#### 2.1 规则文件结构

```
.claude/
├── CLAUDE.md              # 全局规则（人类架构师维护）
├── rules/
│   ├── FRONTEND.md        # 前端开发代理专属规则
│   ├── BACKEND.md         # 后端开发代理专属规则
│   └── QA.md              # 测试人员代理专属规则
└── templates/
    └── issue-template.md  # Bug 报告模板
```

```
docs/
├── architecture.md        # 架构决策记录（ADR）
│   ├── 技术选型决策
│   ├── 接口设计变更
│   └── 重要设计变更
├── changelog.md           # 变更日志
│   ├── 日期
│   ├── 变更内容
│   ├── 变更代理
│   └── 关联 Issue/PR
└── project_status.md      # 项目状态看板
    ├── 当前 Sprint 目标
    ├── 各模块进度
    ├── 阻塞项
    └── 待办事项
```

#### 2.2 规则更新流程

```
代理提议修改 → 创建 Proposal → 人类架构师审核 → 
批准/拒绝 → 更新规则文件 → 通知相关代理
```

**规则:**
- 代理可在执行过程中提议规则修改
- 所有规则变更必须经过人类架构师审核
- 审核通过后更新对应规则文件
- 变更记录在 `changelog.md` 中

#### 2.3 上下文共享机制

**共享文件:**
- `docs/architecture.md` - 架构决策与变更
- `docs/changelog.md` - 每日变更记录
- `docs/project_status.md` - 实时项目状态

**同步机制:**
- 代理完成工作后更新 `changelog.md`
- 遇到阻塞更新 `project_status.md` 阻塞项
- 重大决策记录在 `architecture.md`

### 3. 协作流程

#### 3.1 并行协作模式

```
项目启动
    ↓
┌───┴───┬───────┬───────┐
↓       ↓       ↓       ↓
前端   后端    测试    持续同步
开发   开发    评审    （通过共享文件）
↓       ↓       ↓       ↓
定期询问机制 ───────────┘
（代理之间可主动询问进度）
```

#### 3.2 每日协作节奏

1. **启动阶段**
   - 三个代理同时激活
   - 各自读取专属规则文件
   - 检查 `project_status.md` 了解整体进度

2. **开发阶段**
   - 并行推进各自模块
   - 遇到依赖问题主动询问相关代理
   - 定期（如每完成一个功能点）更新 `changelog.md`

3. **同步阶段**
   - 通过共享文件保持信息同步
   - API 接口变更时后端代理通知前端代理
   - 测试代理参与接口设计评审

4. **收尾阶段**
   - 更新 `project_status.md` 标记完成的任务
   - 记录遗留问题和技术债务

#### 3.3 沟通协议

**代理之间询问格式:**
```
To: [代理名称]
From: [代理名称]
Subject: [询问主题]

[具体问题描述]
[相关上下文]
[期望回复]
```

**changelog.md 更新格式:**
```markdown
## 2026-04-10

### Frontend Developer
- [完成] 初始化 Vue 3 项目
- [完成] 实现首页组件
- [进行中] 占卜流程页面（预计明日完成）
- [阻塞] 等待后端 API 定义确认

### Backend Developer
- [完成] 定义塔罗牌数据模型
- [完成] 实现 `/api/v1/cards` 端点
- [进行中] 实现占卜核心逻辑

### QA Engineer
- [完成] 制定测试策略
- [完成] 审查后端接口设计
- [进行中] 准备单元测试模板
```

#### 3.4 技术分歧解决

**决策权归属:**
- 前端技术分歧 → 前端开发代理决定
- 后端技术分歧 → 后端开发代理决定
- 跨端分歧（如 API 设计）→ **后端开发代理最终拍板**

**流程:**
1. 提出分歧点并记录
2. 相关代理讨论并提出方案
3. 拥有决策权的代理做出决定
4. 记录在 `architecture.md` 中
5. 所有代理遵循决策执行

### 4. 质量门禁

#### 4.1 代码合并前检查清单

- [ ] 代码审查通过（至少一个代理评审）
- [ ] 静态分析无严重警告
- [ ] 单元测试通过率 100%
- [ ] 覆盖率 ≥ 80%
- [ ] 相关文档已更新

#### 4.2 Bug 管理流程

```
发现 Bug → /create-issue → GitHub Issue 创建
                                      ↓
                              分配修复代理
                                      ↓
                              修复并提交
                                      ↓
                              测试代理验证
                                      ↓
                              关闭 Issue
```

---

## 附录

### A. 塔罗牌数据参考

**大阿卡纳 (22张):**
0. 愚人 (The Fool)
1. 魔术师 (The Magician)
2. 女祭司 (The High Priestess)
3. 皇后 (The Empress)
4. 皇帝 (The Emperor)
5. 教皇 (The Hierophant)
6. 恋人 (The Lovers)
7. 战车 (The Chariot)
8. 力量 (Strength)
9. 隐士 (The Hermit)
10. 命运之轮 (Wheel of Fortune)
11. 正义 (Justice)
12. 倒吊人 (The Hanged Man)
13. 死神 (Death)
14. 节制 (Temperance)
15. 恶魔 (The Devil)
16. 塔 (The Tower)
17. 星星 (The Star)
18. 月亮 (The Moon)
19. 太阳 (The Sun)
20. 审判 (Judgement)
21. 世界 (The World)

**小阿卡纳 (56张):**
- 权杖组 (Wands): 14张 (Ace-10, Page, Knight, Queen, King)
- 圣杯组 (Cups): 14张 (Ace-10, Page, Knight, Queen, King)
- 宝剑组 (Swords): 14张 (Ace-10, Page, Knight, Queen, King)
- 星币组 (Pentacles): 14张 (Ace-10, Page, Knight, Queen, King)

### B. 风险提示文本（MVP 必需）

**中文:**
```
塔罗牌占卜仅供娱乐参考，结果不应作为人生重大决策的唯一依据。
请理性看待占卜结果，保持独立思考。
```

**English:**
```
Tarot readings are for entertainment purposes only and should not be 
the sole basis for major life decisions. Please view results rationally 
and maintain independent thinking.
```

---

## 变更记录

| 版本 | 日期 | 变更内容 | 作者 |
|-----|------|---------|------|
| 1.0 | 2026-04-10 | 初始版本 | Claude |
