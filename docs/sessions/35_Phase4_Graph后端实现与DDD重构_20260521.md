# Session 35: Phase 4 Graph 后端实现与 DDD 重构

**日期**: 2026-05-21
**关键决策**: [ADR-016](../adr/ADR-016-Graph作为Compilation聚合根衍生视图.md)
**阶段**: Phase 4

---

## 成果摘要

完成了 Phase 4 后端 Graph API 的实现，同时对 compiler 模块进行了 DDD 分层重构，修正了应用服务层依赖错误，提取了 DslFileScanner 基础设施组件。

## 详细结论

### 1. Graph 领域模型创建

在 `domain/model/graph/` 下创建了 5 个文件：

- **GraphNode** — 节点抽象基类（id, module, name）
- **GraphEdge** — 边（source, target, type, label）
- **ModuleGraph** — 模块图（含 ModuleNode）
- **EntityGraph** — 实体图（含 EntityNode, Field）
- **ServiceGraph** — 服务图（含 ServiceNode, Method, Param, CallRef）

### 2. Compilation 聚合根扩展

在 `Compilation.java` 中新增：
- `buildModuleGraph()` — 遍历 `allModules()` + 从 service calls 提取模块依赖
- `buildEntityGraph(moduleName)` — 按模块过滤实体 + extends/has 边
- `buildServiceGraph(moduleName)` — 按模块过滤 services/components/utils + calls 边
- `requireAnyCompiledState()` — 确保 COMPILED/PLANNED/GENERATED 状态后才可调用
- `extractEntityReference()` — 从 Type 中提取实体引用（支持 EntityType 和 ListSetType）

### 3. DDD 分层重构

**问题**：`GraphAppService` 直接依赖 `DslFileScanner`（基础设施层），且 `CompilationAppService.compileInternal()` 包含了文件扫描的低级逻辑。

**修复**：

```
Before:
GraphAppService → DslFileScanner (infra) ❌
CompilationAppService → (内嵌文件扫描逻辑) ❌

After:
GraphAppService → CompilerService (domain) ✅
CompilationAppService → CompilerService (domain) ✅
CompilerService.compile() → CoreDslCompiler → DslFileScanner (infra) ✅
```

具体改动：
- `DslFileScanner` 提取为 `infrastructure/` 层组件（`scanModules()` + `readContents()`）
- `CompilerService` 新增无参 `compile()` 方法
- `CoreDslCompiler` 注入 `DslFileScanner`
- `CompilationAppService` 仅依赖 `CompilerService`，去除文件扫描逻辑
- `GraphAppService` 仅依赖 `CompilerService`

### 4. GraphController + DTO 创建

- `GraphController` — 三个 GET 端点：`/compiler/graph/module`、`/compiler/graph/entity/{moduleName}`、`/compiler/graph/service/{moduleName}`
- `ModuleGraphDto`、`EntityGraphDto`、`ServiceGraphDto` — 与前端类型定义匹配

### 5. 前后端类型同步

`extends` → `extends_` 统一（Java 关键字冲突）。

## 经验教训

1. **应用服务不应依赖基础设施层** — `GraphAppService` 直接依赖 `DslFileScanner` 是明显的 DDD 违规，正确的做法是通过领域服务接口（`CompilerService`）间接使用
2. **应用服务之间不应互相依赖** — `GraphAppService` 曾经依赖 `CompilationAppService`，这是两个编排层之间的违规依赖，都应依赖领域层
3. **DslFileScanner 的提取** — 编译流程中的文件扫描逻辑在 `CompilationAppService` 和 `GraphAppService` 中重复，提取为基础设施层组件后两处复用

## 产生的待办

| 待办 | 模块 | 优先级 |
|------|------|--------|
| 图形化建模前端完善（节点拖拽、编辑） | ui | 中 |
| 模块图跨模块联合展示 | ui | 低 |

## 交叉引用

- ADR: [ADR-016](../adr/ADR-016-Graph作为Compilation聚合根衍生视图.md)
- 设计文档: [Phase 4 图形化 DSL 建模设计规格](../superpowers/specs/2026-05-20-phase4-graph-dsl-design.md), [后端 Graph API 设计](../superpowers/specs/2026-05-21-phase4-backend-graph-api-design.md)
- 实现计划: [Graph API 实现计划](../superpowers/plans/2026-05-21-phase4-backend-graph-api-implementation.md)
- 知识库: [DDD 架构约定](../knowledge/DDD架构约定.md)
