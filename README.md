# StudyPilot - Spring AI + MCP 校园学习助手 Agent（后端）

一个面向学生学习场景的轻量级任务型 Agent Demo，聚焦 2 天内可落地：
- 课程资料问答（RAG）
- 学习计划生成
- 知识点总结
- 邮件发送
- 学习提醒创建

---

## 阶段 1：目录结构与模块职责

```text
src/main/java/com/studypilot
├── common       # 统一响应/异常
├── config       # JPA/AI 配置
├── controller   # API 接口层
├── dto          # 请求响应对象
├── entity       # 数据实体
├── repository   # 数据访问
├── router       # 任务识别与路由
├── rag          # 轻量检索
├── service      # 核心业务服务
├── tool         # 执行型工具（邮件/提醒）
├── workflow     # 工作流编排
└── mcp          # MCP Tool 暴露
```

设计原则：
1. Workflow 独立于 Service；
2. Tool 与 MCP 复用同一业务实现；
3. Chat 主入口只做“识别 + 调度 + 会话记录”。

---

## 阶段 2：实体、DTO、Repository、接口

### 核心实体
- `ConversationSession`：会话上下文（含 `lastResultJson`）
- `ConversationMessage`：消息记录
- `KnowledgeDocument`：知识文档
- `StudyPlan`：学习计划
- `SummaryResult`：总结结果
- `EmailLog`：邮件发送日志
- `ReminderTask`：提醒任务

### API
- `POST /api/chat`
- `POST /api/knowledge/import`
- `POST /api/plan/generate`
- `POST /api/summary/generate`
- `POST /api/email/send`
- `POST /api/reminder/create`

统一返回 `ApiResponse<T>`，异常由 `GlobalExceptionHandler` 兜底。

---

## 阶段 3：任务识别与 Workflow

### 路由
`IntentRouter` 采用关键词路由（Demo 期稳定、可解释）：
- QA / PLAN / SUMMARY / EMAIL / REMINDER / COMPOSITE

### Workflow 拆分
- `QaWorkflowHandler`
- `PlanWorkflowHandler`
- `SummaryWorkflowHandler`
- `EmailWorkflowHandler`
- `ReminderWorkflowHandler`
- `CompositeWorkflowHandler`

`WorkflowDispatcher` 根据 `TaskType` 派发。

---

## 阶段 4：RAG、计划、总结

### RAG
- 先检索 `KnowledgeDocument`（`LIKE` 关键词匹配）
- 未命中则明确拒答（避免幻觉）
- 命中后将资料注入 LLM 提示词，并返回来源标题

### 学习计划
- 从自然语言提取 `subject/daysLeft/dailyHours/currentLevel/target`
- 参数缺失返回缺失字段
- 生成结构化 `PlanResult` 并落库 `StudyPlan`

### 总结
- 支持三类模式：考试重点 / 面试背诵 / 核心知识点
- 输出结构化 `SummaryResultDto`
- 保存 `SummaryResult`

---

## 阶段 5：邮件、提醒、复合流程

### 邮件（Tool Calling）
- `EmailToolService`（Spring Mail）
- 校验缺少邮箱、缺少上下文内容
- 发送日志写入 `EmailLog`

### 提醒
- `ReminderToolService` 创建单条提醒
- 支持根据学习计划批量创建（`createByPlan`）
- 第一版采用落库模拟提醒

### 复合任务
- `CompositeWorkflowHandler`
- “生成计划 + 发送邮件”：先计划后邮件

---

## 阶段 6：MCP Tool

`StudyMcpTools` 暴露以下 MCP 能力（复用内部服务）：
- `generateStudyPlan`
- `sendEmail`
- `createReminder`

> 说明：MCP 是增强点，主链路仍由 `/api/chat + workflow` 完成。

---

## 阶段 7：配置、运行、测试

## 1. 环境要求
- JDK 17
- Maven 3.9+
- MySQL 8+
- OpenAI API Key

## 2. 配置
编辑 `src/main/resources/application.yml`：
- `spring.datasource.*`
- `spring.mail.*`
- `spring.ai.openai.api-key`

## 3. 启动
```bash
mvn spring-boot:run
```

## 4. 快速测试样例

### 导入知识
```bash
curl -X POST http://localhost:8080/api/knowledge/import \
  -H 'Content-Type: application/json' \
  -d '{
    "title":"数据库索引讲义",
    "subject":"数据库",
    "source":"数据库课程PPT",
    "content":"索引通过缩小扫描范围减少磁盘IO，提高查询效率。"
  }'
```

### 统一对话
```bash
curl -X POST http://localhost:8080/api/chat \
  -H 'Content-Type: application/json' \
  -d '{"sessionKey":"s-1001","message":"数据库索引为什么能提高查询效率？"}'
```

### 生成计划
```bash
curl -X POST http://localhost:8080/api/chat \
  -H 'Content-Type: application/json' \
  -d '{"sessionKey":"s-1001","message":"我还有5天考数据库，每天2小时，目标高分"}'
```

### 发送邮件
```bash
curl -X POST http://localhost:8080/api/chat \
  -H 'Content-Type: application/json' \
  -d '{"sessionKey":"s-1001","message":"把刚才计划发到 test@example.com"}'
```

### 创建提醒
```bash
curl -X POST http://localhost:8080/api/chat \
  -H 'Content-Type: application/json' \
  -d '{"sessionKey":"s-1001","message":"明晚8点提醒我复习数据库索引"}'
```

---

## Demo 边界说明
- 不含复杂前端
- 不含多智能体自治框架
- 不含复杂权限与第三方日历集成
- 聚焦工程可运行、结构清晰、易扩展
