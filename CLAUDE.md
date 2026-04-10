# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

这是一个塔罗牌占卜 Web 应用，采用 Agent Teams 协作开发模式进行构建。项目核心目标是验证并掌握多代理并行协作开发流程，同时产出可复用的协作模板与规范。

## Tech Stack

- **Frontend**: Vue 3 + Vite + TypeScript + Pinia
- **Backend**: Spring Boot 3.x + Java 17
- **Data**: JSON files (MVP), no database
- **Deployment**: Linux server (manual deployment)

## Project Structure

```
tarot-divination/
├── frontend/              # Vue 3 frontend
├── backend/               # Spring Boot backend
├── docs/
│   ├── project_spec.md    # 完整项目规格（PRD + EDD + Agent Teams 规范）
│   ├── architecture.md    # 架构决策记录
│   ├── changelog.md       # 变更日志
│   ├── project_status.md  # 项目状态看板
│   └── agent-teams-guide.md # Agent Teams 使用指南
└── .claude/rules/         # 代理专属规则
    ├── FRONTEND.md
    ├── BACKEND.md
    └── QA.md
```

## Development Commands

### Frontend

```bash
cd frontend

# Install dependencies
npm install

# Start development server
npm run dev

# Build for production
npm run build

# Run tests
npm run test

# Run tests with coverage
npm run test:coverage
```

### Backend

```bash
cd backend

# Run tests
./mvnw test

# Run single test class
./mvnw test -Dtest=DivinationServiceTest

# Run single test method
./mvnw test -Dtest=DivinationServiceTest#testDrawCard

# Package JAR
./mvnw clean package

# Run application
./mvnw spring-boot:run

# Run with production profile
java -jar target/tarot-divination.jar --spring.profiles.active=prod
```

## API Design

RESTful API with JSON format:

- `POST /api/v1/divination` - 执行占卜
- `GET /api/v1/cards` - 获取所有塔罗牌
- `GET /api/v1/cards/{id}` - 获取单张牌详情

See `docs/project_spec.md` section 3 for complete API documentation.

## Core Business Logic

**抽牌流程** (in `DivinationService`):
1. 从 78 张牌中随机抽取一张
2. 判定正逆位（50% 概率）
3. 根据语言和问题类型获取解读文本
4. 返回完整结果

## Data Model

塔罗牌数据存储在 `backend/src/main/resources/data/tarot-cards.json`:
- 78 张牌（22 张大阿卡纳 + 56 张小阿卡纳）
- 支持中英文牌名、关键词、正逆位解读
- 按问题类型分类（general/love/career/health）

## Agent Teams Collaboration

This project uses 3 agents working in parallel:

1. **Frontend Developer** - Vue 3 UI development
2. **Backend Developer** - Spring Boot API & business logic (has final say on API design)
3. **QA Engineer** - Testing strategy, code review, bug tracking

### Communication Protocol

- Context sharing via `docs/architecture.md`, `docs/changelog.md`, `docs/project_status.md`
- Agent-specific rules in `.claude/rules/`
- Bug tracking via GitHub Issues (use `/create-issue` command)

### Quality Gates

- Code review required before merge
- Unit test coverage ≥ 80%
- Static analysis zero critical warnings
- All tests passing

## Progress Records (进度记录)

### 2026-04-10
- **Type**: Data
- **Scope**: Tarot card data (backend/src/main/resources/data/tarot-cards.json)
- **Key Changes**:
  - Expanded tarot card database from 2 to 78 cards (+76 cards)
  - Added 20 Major Arcana cards (complete 0-21 sequence)
  - Added 56 Minor Arcana cards across 4 suits:
    - 14 Wands (fire element)
    - 14 Cups (water element)
    - 14 Swords (air element)
    - 14 Pentacles (earth element)
  - Each card includes bilingual names, keywords, upright/reversed meanings
  - All interpretations categorized by question type (general/love/career/health)
- **Milestone**: Complete tarot deck data ready for divination service

### 2026-04-10
- **Type**: Feature
- **Scope**: Full-stack implementation (backend + frontend + QA)
- **Key Changes**:
  - Implemented Spring Boot API with divination endpoints (17 Java files)
  - Built Vue 3 frontend with 5 views and 3 components (19 Vue/TS files)
  - Created 25 test methods across backend and frontend
  - Completed code review for both backend and frontend
  - Established QA infrastructure (test cases, review checklist, bug template)
- **Milestone**: MVP implementation complete using Agent Teams parallel development

## Key Documents

| File | Purpose |
|------|---------|
| `docs/project_spec.md` | Full PRD, EDD, and Agent Teams spec |
| `docs/architecture.md` | Architecture decisions and changes |
| `docs/changelog.md` | Daily progress updates |
| `docs/project_status.md` | Current sprint status and blockers |
| `docs/agent-teams-guide.md` | Agent Teams 使用指南和最佳实践 |

## Testing Requirements

- **Backend**: JUnit 5 + Mockito, coverage ≥ 80%
- **Frontend**: Vitest (or similar)
- **No E2E tests** for MVP

Key test scenarios:
- Random draw distribution
- Upright/reversed probability
- Multi-language interpretation lookup
- Edge cases (empty deck, invalid language)

## Deployment

Manual deployment to Linux server:

```bash
# Backend
./mvnw clean package
scp target/tarot-divination.jar user@server:/opt/tarot/
ssh user@server "java -jar /opt/tarot/tarot-divination.jar"

# Frontend
npm run build
scp -r dist/* user@server:/opt/tarot/static/
```

## Success Criteria

- Complete divination flow working end-to-end
- API response time < 500ms
- Test coverage ≥ 80%
- Clear onboarding for new users
- Proper risk disclaimer displayed

## Reference

Full specification: `docs/project_spec.md`

---

## Documentation Rules

### 文档更新规则

1. **架构对齐**：每当引入新的第三方库、修改核心类交互或调整数据库模式时，必须同步更新 `docs/architecture.md`。

2. **变更溯源**：每次 Git 提交前，需在 `docs/changelog.md` 中追加一条简要变更记录。

3. **进度锚定**：在每个任务（Issue）开始前，先读取 `docs/project_status.md` 确认当前里程碑；任务完成后，更新该文件的"已完成工作"与"待办与后续计划"部分。

## Development Core Guidelines

1. **文档更新义务**：在项目完成里程碑或主要新增内容后，更新 `docs/project_spec.md` 文件，确保规格说明与实现保持同步。

2. **提交规范**：在 git 进行提交时使用 `/update-docs-and-commit` 命令，自动将变更摘要记录到文档并生成规范的 commit message。

3. **规格溯源原则**：所有的逻辑实现必须溯源至 `docs/project_spec.md`。若代码实现与规格说明不符，以规格说明为准；若需要修改规格，必须先询问用户是否要更新文档，获得确认后再修改代码。
