# ADR-016: Graph 作为 Compilation 聚合根的衍生视图

**日期**: 2026-05-21
**来源**: [Phase 4 图形化 DSL 建模设计规格](../superpowers/specs/2026-05-20-phase4-graph-dsl-design.md)

**上下文**: Phase 4 需要从 ModuleContext 中构建图形数据（模块图、实体图、服务图）供 Web 端可视化。需要决定 Graph 在 DDD 分层中的归属——是独立的聚合根，还是 Compilation 聚合根的衍生视图。

**选项**:
- A：**Graph 作为独立聚合根** — 创建 `GraphCollection` 等独立领域模型，`Compilation` 返回 Graph 领域对象，应用服务负责转换
- B：**Graph 作为 Compilation 的衍生方法** — `Compilation` 聚合根上直接添加 `buildModuleGraph()`, `buildEntityGraph()`, `buildServiceGraph()` 方法

**决策**: B（Graph 作为 Compilation 的衍生视图）

**理由**:
1. Graph 是纯查询操作，不改变 Compilation 状态机的状态——无需引入新状态
2. Graph 的生命周期完全绑定于 Compilation 的编译结果，没有独立生命周期
3. 减少了不必要的聚合根数量，简化了架构

**被否决选项的原因**:
- A：Graph 没有独立的生命周期管理需求，作为独立聚合根增加了不必要的复杂度。`Compilation` 已经管理了 `compiledContext`，Graph 只是这个上下文的查询视图

**影响**:
1. `Compilation` 新增三个方法：`buildModuleGraph()`, `buildEntityGraph()`, `buildServiceGraph()`
2. Graph 领域模型（`ModuleGraph`, `EntityGraph`, `ServiceGraph`）放置在 `domain/model/graph/` 目录下
3. DTO 转换逻辑保留在 `GraphAppService`（应用服务层），不污染领域模型
4. Graph 方法通过 `requireAnyCompiledState()` 确保只有在已编译状态下才能调用
