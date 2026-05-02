# Session 11: Phase 1 Task 2 - Model 层重构与类型消解设计

**日期**: 2026-05-01
**主题**: DSL Model 层架构设计与类型消解机制

---

## 成果摘要

设计了 DSL Model 层的完整类型系统，通过引入 `UnresolvedTypeName` 实现 Deferred Type Binding，解决了类型引用在被引用文件解析前无法确定类型的核心问题。建立了完整的类型层次结构，包括 PrimitiveType、EntityType、EnumType、ListSetType 等。

---

## 详细结论

### 1. 类型层次结构

```
Type (抽象基类)
├── PrimitiveType     - 基本类型 (String, Long, Integer, Boolean...)
├── UnresolvedTypeName - 未解析的类型名称 (延迟绑定)
├── EntityType        - 实体引用 (带 Reference<EntityFile>)
├── EnumType          - 枚举引用 (带 Reference<EnumFile>)
├── ListSetType       - 集合类型 (List/Set<ElementType>)
└── MapType           - Map类型 (Map<KeyType, ValueType>)
```

### 2. Deferred Type Binding（延迟类型绑定）

**问题**：类型引用（如 `OrderStatus`）在被引用文件解析之前就需要确定其类型。

**解决方案**：
```java
public class UnresolvedTypeName extends Type {
    private final String name;
    private final Range range;
    private final Path filePath;
    private final List<Diagnostic> errors = new ArrayList<>();

    public String name() { return name; }
    public boolean hasErrors() { return !errors.isEmpty(); }
    public void addError(String msg) { errors.add(...); }
}
```

### 3. 类型消解流程

```
DiscoveryPass                    LinkingPass
    │                               │
    ▼                               ▼
UnresolvedTypeName ────────────► TypeResolver.resolve()
    │                               │
    │                    ┌──────────┼──────────┐
    ▼                    ▼          ▼          ▼
 存入 Node          PrimitiveType  EntityType  EnumType
```

**关键设计**：LinkingPass 遍历到 `UnresolvedTypeName` 节点时，调用 `TypeResolver.resolve()` 将其转换为具体类型。

### 4. TypeResolver

```java
public class TypeResolver {
    public Type resolve(UnresolvedTypeName unresolved) {
        String name = unresolved.name();

        if (isPrimitive(name)) {
            return new PrimitiveType(name, unresolved.range(), unresolved.filePath());
        }
        if (isEnum(name)) {
            Reference<EnumFile> ref = Reference.single(name, unresolved.filePath(), unresolved.range());
            context.getEnum(name).ifPresent(ref::resolve);
            return new EnumType(ref, unresolved.range(), unresolved.filePath());
        }
        if (isEntity(name)) {
            Reference<EntityFile> ref = Reference.single(name, unresolved.filePath(), unresolved.range());
            context.getEntity(name).ifPresent(ref::resolve);
            return new EntityType(ref, unresolved.range(), unresolved.filePath());
        }

        unresolved.addError("Unknown type: " + name);
        return new PrimitiveType(name, unresolved.range(), unresolved.filePath());
    }
}
```

### 5. Reference<T> 引用机制

用于可延迟解析的引用（Entity、Enum、Service、Controller 等）：

```java
public class Reference<T> {
    private final String rawText;
    private final Path filePath;
    private final Range range;
    private T target;

    public boolean isResolved() { return target != null; }
    public Optional<T> reference() { return Optional.ofNullable(target); }
    public void resolve(T node) { this.target = node; }
    public void resolveIfAbsent(T node) { if (!isResolved()) this.target = node; }
}
```

### 6. Model 类设计

| 类 | 职责 |
|---|---|
| `EntityFile` | 实体定义，包含 entityBody: List<FieldDeclaration> |
| `EnumFile` | 枚举定义，包含 values: List<String> |
| `FieldDeclaration` | 字段声明，type: Type |
| `Parameter` | 参数定义，parameterType: Type |
| `MethodDeclaration` | 方法定义，returnType: Type |
| `EndpointDeclaration` | 端点定义，returnType: Type |

### 7. 关键设计决策

1. **UnresolvedTypeName 是一等公民**：直接作为 `Type` 子类存储在 Node 中，通过正常遍历被处理

2. **禁止直接使用 Type**：因为 Type 不支持引用消解，必须使用具体子类型

3. **类型字段直接存储 Type**：不使用 `Reference<Type>` 包装，避免死锁（见 12 号会话）

---

## 文件清单

| 文件 | 职责 |
|------|------|
| `model/type/Type.java` | 类型抽象基类 |
| `model/type/PrimitiveType.java` | 基本类型 |
| `model/type/UnresolvedTypeName.java` | 未解析类型名 |
| `model/type/EntityType.java` | 实体引用类型 |
| `model/type/EnumType.java` | 枚举引用类型 |
| `model/type/ListSetType.java` | 集合类型 |
| `model/type/MapType.java` | Map类型 |
| `model/component/FieldDeclaration.java` | 字段声明 |
| `model/component/Parameter.java` | 参数定义 |
| `model/component/MethodDeclaration.java` | 方法定义 |
| `model/component/EndpointDeclaration.java` | 端点定义 |
| `model/core/Reference.java` | 延迟引用 |
| `resolver/TypeResolver.java` | 类型解析器 |

---

## 下一步

1. 完善 ListSetType、MapType 的 children() 实现
2. 实现更多 Java 原生类型的支持
3. 补充缺失的 Model 组件类