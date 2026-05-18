# ADR-012: Provided 模板仅在 common 模块生成一次

**日期**: 2026-05-18
**来源**: [2026-05-18-flowaid-core-provided-adapter-fix.md](../specs/2026-05-18-flowaid-core-provided-adapter-fix.md)

**上下文**: FreeMarkerCodeGenerator.plan() 在遍历每个业务模块（order/user/pay）的循环中调用 buildProvidedTasks()，导致 R.java 和 BaseEntity.java 在每个模块都生成一份重复拷贝（共 6 个 PROVIDED 任务）。但这两个文件的包名固定为 `${basePackage}.common.entity`，应该是所有模块共享的公共基类。

**选项**:
  - A：在 plan() 的模块循环末尾单独调用一次 buildProvidedTasks("common")，buildModuleTasks() 跳过 PROVIDED
  - B：在每个 buildProvidedTasks(moduleName) 中判断 moduleName == "common"，不是则跳过

**决策**: A

**理由**:
1. 语义更清晰——PROVIDED 本质上是"公共"文件，不属于任何业务模块
2. buildModuleTasks() 的职责是"为某模块构建其私有任务"，PROVIDED 不是私有任务
3. 避免在 buildProvidedTasks() 中引入"是不是 common"的业务判断，保持方法纯粹性

**被否决选项的原因**:
  - B：在 buildProvidedTasks() 中加 moduleName 判断会污染方法语义，该方法本应只负责"构建 PROVIDED 任务"，不应该知道 moduleName 的业务含义

**影响**:
- plan() 返回的 PROVIDED 任务从 6 个减少到 2 个（common:R、common:BaseEntity）
- 所有 Entity 生成的 Java 代码通过模板中的 `extends BaseEntity` 引用 common 模块的基类
