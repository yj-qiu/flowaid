# Flowaid

> 读作 /ˈfluːɪd/ - 让业务逻辑像水一样流畅

## 它是什么

Flowaid 是一款**业务逻辑 Harness 工具**——通过 DSL 建模明确业务流程结构，由 AI 在限界上下文内补全模糊的业务规则。

简单来说：**明确的事机器做，模糊的事 AI 做。**

```mermaid
graph LR
    A[明确结构] --> B[DSL 建模]
    B --> C[代码生成]
    C --> D[清晰可维护]
    E[模糊规则] --> F[AI 补全]
    F --> D
```

**核心理念**：清晰大于复用，可读优于简洁

## Harness Engineering

Flowaid 是另一种 **Harness Engineering** 架构的实现，核心区别在于：**明确的事不依赖不精确的 AI。**

### 与传统 Harness 的区别

| 传统开发      | 传统 Harness     | Flowaid Harness                |
| --------- | -------------- | ------------------------------ |
| 人类写所有代码   | 人类定义结构，AI 执行一切 | 人类定义结构，**程序处理明确的事，AI 只处理模糊的事** |
| 无结构约束     | 依赖 AI 理解结构     | 明确的事由程序处理，不依赖不精确的 AI           |
| AI 可能误解意图 | AI 可能误解结构      | 结构由代码解析，类型安全，无歧义               |

### 分工原则

- **明确的事 → 程序做**：类型检查、代码生成、结构验证
- **模糊的事 → AI 做**：业务规则实现、边界情况处理、自然语言补全

### 关键差异

现在的很多 Harness 方案（如 AGENTS.md）虽然定义了结构，但最终还是**依靠 AI** 去理解和执行。

Flowaid 的设计哲学是：**能程序做的就不交给 AI。**

- DSL 由程序解析，不是 AI 理解
- 类型由程序校验，不是 AI 推断
- 代码框架由程序生成，不是 AI 补全
- AI 只在**限界上下文内**处理模糊的业务规则

这样做的好处：

- 节省 AI 上下文窗口，维持Smart Zone
- 消除 AI 误解结构的风险
- 明确的事稳定可靠，模糊的事由 AI 发挥

## 解决什么问题

### 业务开发中的痛点

| 痛点       | 后果             |
| -------- | -------------- |
| 业务流程模糊不清 | 代码逻辑混乱，容易出 bug |
| 功能堆砌式增长  | 代码难以维护，新人接手成本高 |
| 边界情况被忽略  | 生产环境频繁出问题      |
| 业务规则散落各处 | 修改一个规则要改多个地方   |

### Flowaid 的思路

1. **DSL 建模** - 用领域特定语言描述模块、功能和交互关系
2. **代码生成** - 自动生成 Service 层骨架、Entity、DTO
3. **AI 补全** - 在限界上下文内，用自然语言让 AI 生成业务规则

## 核心特性

- **Harness 架构** - 明确的结构由机器处理，模糊的规则由 AI 生成
- **DSL 建模** - 用文本或图形化描述模块边界和交互关系
- **限界上下文约束** - AI 在预设的边界内生成代码
- **代码可控可读** - 生成的代码就是普通代码，无运行时依赖
- **多端支持** - 本地 Web 应用 + IDE 插件 + CLI
- **Git 友好** - 项目嵌入设计，与现有代码一起版本控制

## 工作流程

```mermaid
graph TB
    A[1. 创建模块] --> B[2. 定义功能]
    B --> C[3. 描述交互关系]
    C --> D[4. 生成代码框架]
    D --> E[5. AI 补全业务规则]
    E --> F[6. 完善与迭代]
```

### 示例：订单退款流程

**Step 1: 建模**

图形化建模或直接修改DSL，形成唯一真理

```fld
module order {
    description: "订单模块 - 处理订单创建、支付、退款等业务流程";
    services: [OrderService, OrderQueryService];
    entities: [Order, OrderItem, OrderStatus, RefundRequest, RefundResponse];
    components: [CouponCalculator, InventoryChecker];
}

service OrderService {
    method refund(orderId: Long, request: RefundRequest): RefundResponse {
        description: "处理退款请求";
        business: "
            验证订单状态和退款金额
            |检查退款资格|
            ||调用支付服务退款||
            |更新库存|
            ||发送退款通知给用户||
        ";
        calls: [pay.PayService.refund, ProductService.refreshStock];
    }
}

entity Order {
    id: Long;
    orderNo: String;
    status: OrderStatus;
    totalAmount: BigDecimal;
    items: List<OrderItem>;
}

entity RefundRequest {
    orderId: Long;
    amount: BigDecimal;
    reason: String;
}
```

**DSL 说明**：

- `module` - 定义模块边界和依赖的服务、实体
- `service` - 定义服务方法，`business` 块描述业务规则（`||` 包含的部分由 AI 实现）
- `entity` - 定义数据结构
- `calls` - 定义方法间调用关系

**Step 2: 生成代码框架**

```java
@Service
public class OrderService {

    public RefundResponse refund(Long orderId, RefundRequest request) {
        // 验证订单状态和退款金额
        // 检查退款资格
        // 调用支付服务退款
        // 更新库存
        // 发送退款通知给用户
    }
}
```

**Step 3: AI 补全业务规则**

```
你: 退款金额不能超过订单支付金额，且只有已支付的订单才能退款
AI:  已在限界上下文内生成对应的校验逻辑
```

## 与其他工具的区别

| 工具        | 定位               | Flowaid 的差异           |
| --------- | ---------------- | --------------------- |
| 低代码平台     | 拖拽生成完整应用，代码被完全接管 | 只生成框架，代码可控可读          |
| 工作流引擎     | 运行时的流程执行，学习成本高   | 纯代码生成，无运行时依赖          |
| Copilot 类 | AI 代码补全，不理解业务上下文 | AI 在限界上下文内工作，有结构约束    |
| 纯 Harness | 仅定义边界，不生成代码      | DSL 建模 + 代码生成 + AI 补全 |

## 约束

- **目标语言**：Java / Spring Boot（其他语言待扩展）
- **不引入运行时依赖**：生成的代码就是普通代码
- **代码必须可读**：可以牺牲一定复用性

## 项目架构

Flowaid 采用模块化架构，各模块分工明确：

```mermaid
graph TB
    subgraph Core["flowaid-core"]
        DSL["DSL 解析"]
        Gen["代码生成"]
        Rev["Java 反向解析"]
    end

    subgraph AI["flowaid-ai"]
        LLM["LLM 调用"]
        Prompt["Prompt 工程"]
    end

    subgraph Server["flowaid-server"]
        API["REST API"]
        File["文件管理"]
        Collab["多人协作"]
        Modeling["建模服务"]
    end

    Web["flowaid-web (浏览器前端)"]
    IDE["flowaid-ide (IDE 插件)"]
    CLI["flowaid-cli (命令行工具)"]

    Web --> Server
    IDE --> Server
    CLI --> Server
    Server --> Core
    Server --> AI
```

| 模块             | 主要技术栈       | 职责                         |
| -------------- | ----------- | -------------------------- |
| flowaid-core   | Antlr + FreeMaker        | DSL 解析、代码生成、Java 反向解析    |
| flowaid-ai     | LangChain   | LLM 调用、Prompt 工程、对话管理      |
| flowaid-server | Spring Boot | API、文件管理、多人协作、建模服务、消除其他模块副作用    |
| flowaid-web    | Vue.js      | 浏览器前端                      |
| flowaid-ide    | WebView     | IDE 插件（IntelliJ / VS Code） |
| flowaid-cli    | Node.js     | 命令行工具                      |

**flowaid-server** 可暴露为网络服务，支持多人协作建模。

## 项目自身结构

Flowaid 工具本身的代码结构：

```
flowaid/
├── flowaid-core/      # DSL 解析、代码生成（Java）
├── flowaid-ai/        # AI 相关操作（Python）
├── flowaid-server/    # 核心服务
├── flowaid-web/       # 浏览器前端
├── flowaid-ide/       # IDE 插件
└── flowaid-cli/       # CLI 工具
```

## DSL 文件结构

用户项目中的 `.flowaid/` 目录由 Flowaid 工具管理，用于存放 DSL 定义：

```
project/
├── .flowaid/           # Flowaid 工作目录（版本控制）
│   ├── modules/        # 模块定义（.fld 文件）
│   ├── sessions/       # AI 会话记录
│   └── config.yaml     # 项目配置
└── src/               # 源代码（用户手写 + AI 补全）
```

**注意**：`.flowaid/` 是 Flowaid 工具生成的，与 Flowaid 工具本身是两个不同的东西。

## 工具形态

| 形态        | 说明                    |
| --------- | --------------------- |
| 本地 Web 应用 | 浏览器建模（核心交互）           |
| IDE 插件    | 嵌入 IntelliJ / VS Code |
| CLI       | 项目集成、CI/CD            |

## 状态

当前处于 **Phase 2: Server 服务** 开发阶段。

### Phase 1 进度 ✅ 完成

| Task | 内容 | 状态 |
| --- | --- | --- |
| Task 1 | 项目初始化 | ✅ 完成 |
| Task 2 | DSL 解析器 | ✅ 完成 |
| Task 3 | 代码生成器 | ✅ 完成 |

### Phase 2 进度

| Task | 内容 | 状态 |
| --- | --- | --- |
| Task 1 | 项目初始化 | ⏳ 待开始 |
| Task 2 | 文件管理 + DSL + 生成 + 冲突检测 | ⏳ 待开始 |
| Task 3 | REST API 层 | ⏳ 待开始 |
| Task 4 | CLI 框架 | ⏳ 待开始 |

### Phase 3-5 进度

| Phase | 内容 | 状态 |
| --- | --- | --- |
| Phase 3 | Web 端基础（文件目录 + 编辑器 + 代码高亮） | ⏳ 待开始 |
| Phase 4 | 图形化建模 + 三端实现 | ⏳ 待开始 |
| Phase 5 | AI 能力嵌入 | ⏳ 待开始 |

**核心原则**：flowaid-core 是纯库，被 server 依赖，不独立运行。

详细进度见 [sessions/INDEX.md](sessions/INDEX.md)

## 许可证

本项目采用 [MIT 许可证](LICENSE)，允许自由使用、修改和分发。

## 名称由来

Flowaid 的命名包含多层含义：

- **Flow** - 业务流程（Business Flow）
- **Aid** - 辅助（Tool-aiding）
- **AI** - AI 驱动（AI-powered）

合起来，Flowaid 是一款**以 AI 为驱动、辅助业务流程设计的 Harness 工具**。
