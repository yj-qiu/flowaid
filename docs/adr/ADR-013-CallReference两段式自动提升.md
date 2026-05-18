# ADR-013: CallReference 两段式引用自动提升为三段式

**日期**: 2026-05-18
**来源**: [2026-05-18-flowaid-core-provided-adapter-fix.md](../specs/2026-05-18-flowaid-core-provided-adapter-fix.md)

**上下文**: DSL 的 calls: 字段支持两段式（file.method）和三段式（module.file.method）两种写法。两段式在解析时 module 字段为 null，DefaultLinkingPass 正确解析了 file 和 method，但从未创建 module 引用。当后续 CallReferenceDependencyAdapter 调用 callRef.module().rawText() 时触发 NPE。CallReference 设计要求 module 字段总是存在且已解析。

**选项**:
  - A：在 DefaultLinkingPass.linkCallReference() 的两段式分支末尾，从当前 scope 获取模块名，创建 Reference<ModuleFile> 并调用 callRef.setModule()
  - B：修改 CallReferenceDependencyAdapter，对 module == null 做容错处理
  - C：在 DiscoveringPass 解析两段式时直接查询当前模块上下文并补全 module 引用

**决策**: A

**理由**:
1. 符合 CallReference 的设计契约——module 字段总是存在且已解析，adapter 不需要做 null 检查
2. LinkingPass 拥有完整的作用域上下文，最适合做引用提升
3. 不改变 adapter 层代码，保持下游消费者的简洁

**被否决选项的原因**:
  - B：只是掩盖问题，module == null 本身是不合法的状态，不应该在 adapter 层容错
  - C：DiscoveringPass 解析时还没有作用域信息，无法确定当前模块；LinkingPass 才是做引用消解的正确阶段

**影响**:
- 所有两段式 CallReference 在 LinkingPass 后都拥有 module 引用
- CallReferenceDependencyAdapter 可以安全调用 callRef.module().rawText()
- 必须配合 UnresolvedReferenceValidator 才能在编译期发现真正的解析失败
