# Session 30: Core 模块 ProvidedAdapter 与 Reference 解析修复

**日期**: 2026-05-18
**关键决策**: [ADR-012](./ADR-012-PROVIDED模板生成策略.md), [ADR-013](./ADR-013-CallReference两段式自动提升.md)
**阶段**: Core 模块修复

---

## 成果摘要

修复了 FreeMarkerCodeGenerator 中 PROVIDED 模板在每个业务模块重复生成的问题，改为仅在 common 模块生成一次；修复了 CallReferenceDependencyAdapter 的 NPE，通过在 LinkingPass 中对两段式引用自动提升为三段式；新增了 UnresolvedReferenceValidator 递归校验所有 Reference 是否已解析。

## 详细结论

### 1. PROVIDED 模板生成修复

修改 [FreeMarkerCodeGenerator.java](file:///e:/Code/flowaid/flowaid-core/engine/src/main/java/com/flowaid/core/engine/FreeMarkerCodeGenerator.java)：
- `buildModuleTasks()` 在 FileType 循环中跳过 `FileType.PROVIDED`
- `plan()` 在模块循环结束后单独调用 `buildProvidedTasks("common")`

结果：PROVIDED 任务从 6 个减少到 2 个。

### 2. CallReference NPE 修复

修改 [DefaultLinkingPass.java](file:///e:/Code/flowaid/flowaid-core/dsl/src/main/java/com/flowaid/core/dsl/linking/DefaultLinkingPass.java)：
在 `linkCallReference()` 的两段式分支末尾（resolveInChildScope 之后），从当前 scope 获取模块名，创建 `Reference<ModuleFile>` 并调用 `callRef.setModule(promotedModuleRef)`。

两段式引用（`UserService.checkRefund`）和三段式引用（`pay.PayService.refund`）解析后，CallReference 都拥有已解析的 module/file/method 三个字段。

### 3. Reference 解析校验器

新建 [UnresolvedReferenceValidator.java](file:///e:/Code/flowaid/flowaid-core/dsl/src/main/java/com/flowaid/core/dsl/validating/UnresolvedReferenceValidator.java)：
- 监听 `ValidatingEvent.NodeVisited` 事件
- 对每个节点递归检查是否为 Reference 且 `isResolved() == false`
- 未解析则添加 ERROR 诊断

### 4. 测试类

- 推倒重写 [ProvidedAdapterTest.java](file:///e:/Code/flowaid/flowaid-core/engine/src/test/java/com/flowaid/core/engine/adapter/ProvidedAdapterTest.java)
- 新建 [FreeMarkerCodeGeneratorE2ETest.java](file:///e:/Code/flowaid/flowaid-core/engine/src/test/java/com/flowaid/core/engine/FreeMarkerCodeGeneratorE2ETest.java)

### 根因分析过程

使用 systematic-debugging 技能四阶段分析：
1. **根因调查**：通过 NPE 堆栈追溯到 CallReferenceDependencyAdapter，识别出 module == null 的根本原因
2. **模式分析**：对比三段式和两段式的 LinkingPass 分支差异，发现两段式缺少模块提升
3. **假设验证**：确认 ModuleContext 和 SymbolTable 提供了足够的上下文做引用提升
4. **实施修复**：两处代码变更 + 一个新校验器

## 经验教训

1. **Reference 模型中的 null 语义**：两段式 CallReference 的 module 字段在解析阶段被设为 null 是设计上的盲点。正确的做法应该是 module 字段总是存在，由 LinkingPass 负责填充，adapter 层不需要做 null 判断。
2. **树遍历覆盖所有 Reference**：Node.children() 递归遍历是检查所有 Reference 的最简洁方式，不应该只针对特定节点类型（如 CallReference）做检查。
3. **E2E 测试的价值**：端到端测试发现了很多单元测试无法覆盖的问题（如 E2E 测试中 .flowaid DSL 文件的 calls: 字段触发了真实的 NPE）。

## 产生的待办

| 待办 | 模块 | 优先级 | 状态 |
|------|------|--------|------|
| E2E 测试发现很多 Reference 未解析，需继续排查 LinkingPass 解析逻辑 | core/dsl | 高 | ⏳ 进行中 |
| FreeMarkerCodeGeneratorE2ETest 全部测试通过 | core/engine | 高 | ⏳ 进行中 |
| ProvidedAdapterTest 重写后运行通过 | core/engine | 中 | ✅ 完成 |
| Provided 模板在 common 模块生成一次 | core/engine | 高 | ✅ 完成 |
| CallReference 两段式自动提升 module | core/dsl | 高 | ✅ 完成 |
| UnresolvedReferenceValidator 递归校验 | core/dsl | 高 | ✅ 完成 |

## 交叉引用

- ADR: [ADR-012-PROVIDED模板生成策略](./ADR-012-PROVIDED模板生成策略.md)
- ADR: [ADR-013-CallReference两段式自动提升](./ADR-013-CallReference两段式自动提升.md)
- 设计文档: [2026-05-18-flowaid-core-provided-adapter-fix.md](../specs/2026-05-18-flowaid-core-provided-adapter-fix.md)
- 实现计划: [2026-05-18-flowaid-core-provided-adapter-implementation.md](../plans/2026-05-18-flowaid-core-provided-adapter-implementation.md)
