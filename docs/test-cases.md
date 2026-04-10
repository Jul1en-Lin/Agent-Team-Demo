# 测试用例文档

## 后端测试用例

### TC-BE-001: 抽牌功能 - 成功场景
**前置条件:** 牌组数据已加载
**步骤:**
1. 调用 DivinationService.performDivination()
2. 传入有效参数：language="zh", questionType="general"
**预期结果:**
- 返回 DivinationResult 对象
- card 不为 null
- position 为 UPRIGHT 或 REVERSED
- interpretation 不为 null
- timestamp 不为 null

### TC-BE-002: 正逆位概率分布
**前置条件:** 牌组数据已加载
**步骤:**
1. 执行 1000 次抽牌
2. 统计正位和逆位出现次数
**预期结果:**
- 正位出现次数在 450-550 之间
- 逆位出现次数在 450-550 之间
- 分布符合 50% 概率预期

### TC-BE-003: 随机性验证
**前置条件:** 牌组包含 78 张牌
**步骤:**
1. 执行 780 次抽牌（10 轮 × 78 张）
2. 统计每张牌出现次数
**预期结果:**
- 每张牌至少出现 1 次
- 分布相对均匀（无明显偏向）

### TC-BE-004: 无效语言参数处理
**前置条件:** 应用运行中
**步骤:**
1. 调用 POST /api/v1/divination
2. 请求体：{"language": "fr", "questionType": "general"}
**预期结果:**
- HTTP 状态码 400
- 错误响应包含 "VALIDATION_ERROR"

### TC-BE-005: 无效问题类型处理
**前置条件:** 应用运行中
**步骤:**
1. 调用 POST /api/v1/divination
2. 请求体：{"language": "zh", "questionType": "invalid"}
**预期结果:**
- HTTP 状态码 400
- 错误响应包含 "VALIDATION_ERROR"

### TC-BE-006: 获取所有牌
**前置条件:** 应用运行中
**步骤:**
1. 调用 GET /api/v1/cards
**预期结果:**
- HTTP 状态码 200
- 返回 78 张牌数据
- 每张牌包含 id, name, nameEn, arcana, number, imageUrl, keywords

### TC-BE-007: 按 ID 获取牌 - 成功
**前置条件:** 应用运行中，存在 fool 牌
**步骤:**
1. 调用 GET /api/v1/cards/fool
**预期结果:**
- HTTP 状态码 200
- 返回愚人牌详情

### TC-BE-008: 按 ID 获取牌 - 不存在
**前置条件:** 应用运行中
**步骤:**
1. 调用 GET /api/v1/cards/nonexistent
**预期结果:**
- HTTP 状态码 404
- 错误响应包含 "CARD_NOT_FOUND"

### TC-BE-009: 按牌组类型过滤
**前置条件:** 应用运行中
**步骤:**
1. 调用 GET /api/v1/cards?arcana=major
**预期结果:**
- HTTP 状态码 200
- 返回 22 张大阿卡纳牌

### TC-BE-010: 缺失请求体处理
**前置条件:** 应用运行中
**步骤:**
1. 调用 POST /api/v1/divination
2. 无请求体
**预期结果:**
- HTTP 状态码 400

## 前端测试用例

### TC-FE-001: 路由导航 - 免责声明页
**步骤:**
1. 访问根路径 /
**预期结果:**
- 显示免责声明页面
- 包含风险提示文字
- 包含"我已了解，开始使用"按钮

### TC-FE-002: 免责声明接受流程
**前置条件:** 在免责声明页
**步骤:**
1. 点击"我已了解，开始使用"按钮
**预期结果:**
- localStorage 存储 disclaimerAccepted
- 页面跳转到 /guide

### TC-FE-003: 准备页面 - 选项选择
**前置条件:** 在准备页面
**步骤:**
1. 选择语言：English
2. 选择问题类型：感情
3. 点击"我准备好了"
**预期结果:**
- Store 中 language 更新为 "en"
- Store 中 questionType 更新为 "love"
- 页面跳转到 /divination

### TC-FE-004: 占卜流程 - 完整流程
**前置条件:** 在占卜页面
**步骤:**
1. 点击牌组开始洗牌
2. 等待洗牌动画完成
3. 选择切牌位置
4. 点击抽牌
**预期结果:**
- 洗牌动画播放 2 秒
- 自动进入切牌步骤
- 切牌后进入抽牌步骤
- 抽牌后调用 API
- API 成功后跳转到结果页

### TC-FE-005: 结果页面 - 牌面展示
**前置条件:** 已有占卜结果
**步骤:**
1. 查看结果页面
**预期结果:**
- 显示抽到的牌
- 显示正位/逆位标识
- 显示关键词标签
- 显示解读内容

### TC-FE-006: 状态管理 - 清除结果
**前置条件:** 在结果页面，已有结果
**步骤:**
1. 点击"再次占卜"
**预期结果:**
- Store 中 result 被清除
- 页面跳转到准备页
