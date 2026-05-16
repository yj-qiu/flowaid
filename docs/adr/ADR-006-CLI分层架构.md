# ADR-006: CLI 分层架构

**日期**: 2026-05-16
**来源**: docs/superpowers/specs/2026-05-16-flowaid-cli-manager-layer-design.md

**上下文**: flowaid-cli 是 Phase 2 的最后一个任务，需要设计一个可扩展的 CLI 框架。CLI 的生命周期早于 Server（需要先启动 Server 才能用业务功能），因此 CLI 涉及两个不同性质的功能：作为命令行工具管理 Server 进程和项目初始化（自有 IO），以及作为网络客户端与 Server 通信（业务 IO）。

**选项**:
- **A（选中的方案）**：Manager + Client 两层架构。CLI 分两层，Manager 层负责 CLI 自有 IO（配置加载、Server 进程管理、项目初始化），Client 层负责 REST API 封装。Phase 2 只实现 Manager 层。
- **B**：最简启动器。CLI 只做两件事——启动 Server 进程 + HTTP 客户端，所有操作走 Server API。
- **C**：全功能客户端（kubectl 风格）。CLI 维护本地状态缓存，在线/离线都可用。

**决策**: 采用方案 A（Manager + Client 两层架构）。

**理由**:
1. CLI 的生命周期早于 Server，`init` 和 `server start` 等操作必须在 Server 启动前完成，不能通过 Server API 实现
2. Manager 层职责清晰，与 Client 层分离后可以独立迭代
3. 为 Phase 3+ 预留了 Client 层的扩展空间

**被否决选项的原因**:
- **方案 B**：必须先启动 Server 才能做任何事，`flowaid init` 体验差，且启动 Server 本身就需要 Manager 层
- **方案 C**：功能丰富但 MVP 阶段过度设计，复杂度远超当前需求

**影响**:
1. Manager 层（JS + JSDoc）零外部 npm 依赖，仅用 Node.js 内置模块
2. Client 层（TS）在 Phase 3+ 实现，JS 可直接 import TS 编译产物
3. CLI 命令分两类：`server start/stop/status` 和 `init` 走 Manager 层，`compile/generate` 等未来走 Client 层
