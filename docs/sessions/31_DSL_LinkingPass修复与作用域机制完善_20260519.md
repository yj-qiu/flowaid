# Session 31: DSL LinkingPass 修复与作用域机制完善

**日期**: 2026-05-19
**关键决策**: [ADR-013](./adr/ADR-013-CallReference两段式自动提升.md)
**阶段**: compiler 模块 - Reference 解析修复

---

## 成果摘要

修复了 DSL LinkingPass 的多个问题，解决了 `shouldResolveCrossModuleAndInlineTypes` 测试失败。

## 详细结论

### 1. LinkingPass 传入 FileMeta

**问题**：`FlowaidDslProcessor` 调用 `LinkingPass.link(node)` 时没有传入模块名，导致作用域查找错误。

**修复**：
- [LinkingPass.java](file:///e:/Code/flowaid/flowaid-core/dsl/src/main/java/com/flowaid/core/dsl/linking/LinkingPass.java) - 添加 `link(Node, FileMeta)` 方法
- [FlowaidDslProcessor.java](file:///e:/Code/flowaid/flowaid-core/dsl/src/main/java/com/flowaid/core/dsl/FlowaidDslProcessor.java) - 传入 FileMeta

```java
// Before
linkingPass.link(node);

// After
linkingPass.link(entry.getValue(), entry.getKey());
```

### 2. SymbolTable.resolve() 向上递归查找

**问题**：`extends` 引用需要在模块作用域中解析，但作用域链不完整。

**修复**：[SymbolTable.java](file:///e:/Code/flowaid/flowaid-core/dsl/src/main/java/com/flowaid/core/dsl/model/context/SymbolTable.java) - 添加 `resolve(name, searchParent)` 重载

```java
public Optional<Node> resolve(String name) {
    return resolveWithParent(name, true);
}

private Optional<Node> resolveWithParent(String name, boolean searchParent) {
    if (symbols.containsKey(name)) {
        return Optional.ofNullable(symbols.get(name));
    }
    if (searchParent && parent != null) {
        return parent.resolve(name, true);
    }
    return Optional.empty();
}
```

### 3. 多个独立的 linkXxxFile 方法

**问题**：`extends` 引用没有被 LinkingPass 处理，`Reference` 类型不在 HANDLERS 中。

**修复**：[DefaultLinkingPass.java](file:///e:/Code/flowaid/flowaid-core/dsl/src/main/java/com/flowaid/core/dsl/linking/DefaultLinkingPass.java) - 拆分独立的处理方法

```java
private SymbolTable linkEntityFile(EntityFile entity, SymbolTable currentScope) {
    entity.extends_().ifPresent(ref -> resolveInScope(ref, EntityFile.class, currentScope));
    return currentScope.getChildScope(entity.identifier()).orElse(null);
}
// 类似: linkServiceFile, linkUtilFile, linkComponentFile, linkControllerFile
```

### 4. EndpointAdapter null 安全

**问题**：`endpoint.path()` 为 null 时 NPE。

**修复**：[EndpointAdapter.java](file:///e:/Code/flowaid/flowaid-core/dsl/src/main/java/com/flowaid/core/engine/adapter/component/EndpointAdapter.java)

```java
endpoint.path() != null ? endpoint.path().toString() : null
```

### 5. controller.ftl 模板条件判断

**修复**：[controller.ftl](file:///e:/Code/flowaid/flowaid-core/dsl/src/main/java/com/flowaid/core/dsl/linking/LinkingPass.java) - 条件生成 Mapping 注解

```freemarker
@${endpoint.httpMethod}Mapping(<#if endpoint.path??>"${endpoint.path}"</#if>)
```

### 6. 测试数据补充

**修复**：创建缺失的 [CreateUserRequest.fld](file:///e:/Code/flowaid/flowaid-core/dsl/src/test/.flowaid/modules/order/entities/requests/CreateUserRequest.fld)

## 经验教训

1. **防御性编程陷阱**：静默忽略 null 会让问题更难排查
2. **作用域链完整性**：每个节点的处理都需要正确的模块上下文
3. **instanceof 分发**：在已有分发机制时应避免重复分发

## 产生的待办

| 待办 | 模块 | 优先级 | 状态 |
|------|------|--------|------|
| 继续完善端到端编译测试 | compiler | 高 | ⏳ |

## 交叉引用

- ADR: [ADR-013-CallReference两段式自动提升](./adr/ADR-013-CallReference两段式自动提升.md)
- Session: [30-Core模块ProvidedAdapter与Reference解析修复](./30_Core模块ProvidedAdapter与Reference解析修复_20260518.md)
