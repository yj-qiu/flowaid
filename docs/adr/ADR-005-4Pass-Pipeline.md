# ADR-005: DSL 编译采用 4-Pass Pipeline

**日期**: 2026-04-29（设计）→ 2026-05-01（实现）
**来源**: [Session 12](../sessions/12_Phase1_Task2_4Pass设计_20260501.md)
**已验证**: [FlowaidDslProcessor.java](../../flowaid-core/dsl/src/main/java/com/flowaid/core/dsl/FlowaidDslProcessor.java)

**上下文**: flowaid-core 的 DSL 解析器需要将 .fld 文件和 .module 文件转换为可用的 ModuleContext（含类型系统、引用解析、错误检测）。需要设计管道架构来组织多个阶段的处理。

**选项**:
  - A：**4-Pass Pipeline（选中）** — 依次执行 DiscoveringPass → IndexingPass → LinkingPass → ValidatingPass
  - B：单 Pass 遍历 — 一次遍历 AST 同时完成索引、引用解析和验证
  - C：Visitor 回调注册 — 解析时注册回调，解析完成后按需触发

**决策**: A — 4-Pass Pipeline

**理由**:
  1. 每个 pass 有明确的职责边界，可独立测试和维护
  2. 阶段间顺序依赖清晰：先发现（解析 AST 建 Node 树），再索引（注册符号表），再链接（解析引用），最后验证（语义检查）
  3. LinkingPass 内部通过 `TypeResolver` 完成类型消解（将 UnresolvedTypeName 解析为 PrimitiveType/EntityType/EnumType），不设独立的 TypePromotionPass

**被否决选项的原因**:
  - B (单 Pass)：解析和引用解析交织在一起，调试困难；无法在解析到一半时回退或重试
  - C (Visitor 回调)：回调顺序不可控，跨模块引用场景下无法保证依赖模块已完全解析

**影响**: FlowaidDslProcessor 的 `process()` 方法依次调用 4 个 pass。每个 pass 都有独立的接口和实现类，可以独立进行单元测试。ValidatingPass 采用事件分发器模式，支持多个校验器的注册和执行。

**实际 pass 结构**（与 Session 12 设计稿的差异）：

| Pass | 实际类名 | Session 12 中的类名 | 说明 |
|------|---------|-------------------|------|
| 1 | DiscoveringPass | DiscoveryPass | ANTLR4 解析 AST → Node 树 |
| 2 | DefaultIndexingPass | IndexingPass | 注册定义到 ModuleContext 符号表 |
| 3 | DefaultLinkingPass | LinkingPass | 解析引用 + 类型消解（含 TypeResolver） |
| 4 | DefaultValidatingPass | ValidationPass | 语义校验（7 个 Validator） |

**注意**：Session 12 曾提及独立的 TypePromotionPass，实际代码中并未实现。类型消解是 LinkingPass 的职责子集，通过内联的 TypeResolver 完成。
