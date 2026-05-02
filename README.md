# Flowaid

> 读作 /ˈfluːɪd/ - 让业务逻辑像水一样流畅

## 它是什么

Flowaid 是一款**业务逻辑建模与代码生成工具**。

简单来说：你在工具里描述业务流程，它帮你生成清晰可维护的 Spring Boot 代码。

```mermaid
graph LR
    A[业务流程建模] --> B[DSL / 图形化]
    B --> C[代码生成]
    C --> D[Spring Boot 代码]
    D --> E[具体业务规则]
    E --> F[AI 辅助生成]
```

## 解决什么问题

### 业务开发中的痛点

| 痛点       | 后果             |
| -------- | -------------- |
| 业务流程模糊不清 | 代码逻辑混乱，容易出 bug |
| 功能堆砌式增长  | 代码难以维护，新人接手成本高 |
| 边界情况被忽略  | 生产环境频繁出问题      |
| 业务规则散落各处 | 修改一个规则要改多个地方   |

### Flowaid 的思路

1. **先建模，再写代码** - 用 DSL 或图形化工具把业务流程画出来
2. **生成清晰的代码框架** - 自动生成 Service 层骨架和实体类
3. **AI 辅助实现业务规则** - 用自然语言描述规则，AI 生成代码

**核心理念**：清晰大于复用，可读优于简洁；确定的事程序做，模糊的事AI做

## 核心特性

- **最低学习门槛** - 尽可能不破坏原有技术栈，保证代码可读可控
- **业务流程建模** - 用图形或 DSL 描述模块、功能和它们之间的交互
- **代码自动生成** - 生成 Spring Boot 的 Service、Controller、Entity 等
- **AI 辅助开发** - 在限界上下文内，用自然语言让 AI 生成业务规则代码
- **多端支持** - 本地 Web 应用 + IDE 插件 + CLI
- **Git 友好** - 项目嵌入设计，与现有代码一起版本控制

## 工作流程

```mermaid
graph TB
    A[1. 创建模块] --> B[2. 定义功能]
    B --> C[3. 描述交互关系]
    C --> D[4. 生成代码框架]
    D --> E[5. AI 实现业务规则]
    E --> F[6. 完善与迭代]
```

### 示例：订单退款流程

**Step 1: 建模**

```mermaid
flowchart LR
    Start([开始]) --> CheckStatus{验证订单状态}
    CheckStatus -->|已发货| Return[退货处理]
    CheckStatus -->|其他| Refund[退款处理]
    Return --> Refund
    Refund --> UpdateStock[更新库存]
    UpdateStock --> SendNotice[发送通知]
    SendNotice --> End([结束])
```

**Step 2: 生成代码框架**

```java
@Service
public class OrderRefundService {

    public RefundResponse refund(RefundRequest request) {
        // TODO: 验证订单状态
        // TODO: 退款处理
        // TODO: 更新库存
        // TODO: 发送通知
    }
}
```

**Step 3: AI 实现业务规则**

```
你: 如果订单金额大于500就免运费
AI:  已生成对应的运费计算逻辑
```

## 与其他工具的区别

| 工具        | 定位                   | Flowaid 的差异                 |
| --------- | -------------------- | --------------------------- |
| 低代码平台     | 拖拽生成完整应用，代码被完全接管     | 不直接生成 Service 层，代码可控可读      |
| 工作流引擎     | 运行时的流程执行，学习成本高       | 纯代码生成，无运行时依赖，图形化操作 + AI辅助生成 |
| Copilot 类 | AI 代码补全，不理解业务上下文胡乱生成 | 专注业务流程建模，AI 在限界上下文中生成       |

## 约束

- **目标语言**：Java / Spring Boot（其他语言待扩展）
- **不引入运行时依赖**：生成的代码就是普通代码
- **代码必须可读**：可以牺牲一定复用性

## 项目结构

```
project/
├── .flowaid/           # Flowaid 工作目录（版本控制）
│   ├── modules/        # 模块定义（DSL 文件）
│   ├── sessions/       # AI 对话历史
│   └── config.yaml     # 项目配置
└── src/               # 源代码
```

## 工具形态

| 形态        | 说明                    |
| --------- | --------------------- |
| 本地 Web 应用 | 浏览器建模（核心交互）           |
| IDE 插件    | 嵌入 IntelliJ / VS Code |
| CLI       | 项目集成、CI/CD            |

## 状态

当前处于 **Phase 1: 核心引擎** 开发阶段。

### Phase 1 进度

| Task   | 内容             | 状态     |
| ------ | -------------- | ------ |
| Task 1 | 项目初始化          | ✅ 完成   |
| Task 2 | DSL 解析器        | ✅ 完成   |
| Task 3 | 代码生成器          | 🔄 进行中 |
| Task 4 | Spring Boot 集成 | ⏳ 待开始  |

### Task 2 DSL 解析器功能

- **ANTLR4 语法**：支持 Service、Entity、Enum、Controller、Util、Component
- **3-Pass Pipeline**：Discovery → Indexing → Linking
- **类型系统**：Primitive、Entity、Enum、Generic (List/Set/Map)、Wildcard
- **跨模块引用**：两段式/三段式 CallReference 自动解析
- **代码生成测试**：基于 ModuleContext 的 Java 实体类生成测试

详细设计见 [sessions/13\_Phase1\_Task2\_完成\_20260502.md](sessions/13_Phase1_Task2_完成_20260502.md)

## 许可证

本项目采用 [MIT 许可证](LICENSE)，允许自由使用、修改和分发。

## 名称由来

Flowaid 的命名包含多层含义：

- **Flow** - 业务流程（Business Flow）
- **Aid** - 辅助（Aid）
- **AI** - AI 友好（AI-friendly）
- **Design** - 辅助设计（Design aid）

合起来，Flowaid 是一款辅助业务流程设计的 AI 友好工具。

## 一些友情提示

github代码更新可能延迟
