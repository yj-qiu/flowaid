# DSL 4-Pass Pipeline 架构

**定义**: flowaid-core 的 DSL 解析器采用 4-Pass Pipeline 架构，依次执行 Discovering → Indexing → Linking → Validating 四个阶段，将 .fld 文件转换为链接完整的 ModuleContext。

**适用范围**: 理解 DSL 解析流程、新增 Pass 或 Validator、调试解析问题。

---

## 架构总览

```
  .fld 文件 / .module 文件
           │
           ▼
  ┌─────────────────────┐
  │ 1. DiscoveringPass  │  ANTLR4 解析 → AST → Node 树
  └─────────┬───────────┘
            ▼
  ┌─────────────────────┐
  │ 2. DefaultIndexingPass│  注册定义到 ModuleContext 符号表
  └─────────┬───────────┘
            ▼
  ┌─────────────────────┐
  │ 3. DefaultLinkingPass│  解析引用 + 类型消解（TypeResolver）
  └─────────┬───────────┘
            ▼
  ┌─────────────────────┐
  │ 4. DefaultValidatingPass│  语义校验（事件分发器模式）
  └─────────┬───────────┘
            ▼
     ModuleContext（fully linked）
```

依次调用 4 个 pass，每个 pass 完成后才能进入下一个。统一由 `FlowaidDslProcessor` 调度。

---

## Pass 详解

### Pass 1: DiscoveringPass

- 输入：.fld / .module 文件的路径和内容
- 输出：`Map<FileMeta, Node>`（文件路径 → AST Node 树）
- 职责：调用 ANTLR4 解析器（`FlowaidDSLParser`）生成 AST，遍历 AST 创建对应的 Node 对象（EntityFile, ServiceFile, ModuleFile 等）
- 基类：`BaseDiscoveringPass` 提供 ANTLR4 Visitor 骨架

### Pass 2: DefaultIndexingPass

- 输入：Pass 1 产出的 Node 树
- 输出：填充 `ModuleContext` 的符号表
- 职责：遍历 Node 树，将 Entity/Enum/Service/Controller/Component 等定义注册到 `ModuleContext` 的命名空间索引中

### Pass 3: DefaultLinkingPass

- 输入：Pass 2 产出的 ModuleContext（已索引但未链接）
- 输出：引用全部解析完成的 ModuleContext
- 职责：遍历 Node 树，遇到 `UnresolvedTypeName` → 调用 `TypeResolver` 解析为具体类型（PrimitiveType/EntityType/EnumType）；遇到 `Reference` → 调用 context 的路径解析
- 包含逻辑：
  - **类型消解**：将字符串类型名映射到已注册的类型定义
  - **引用链接**：将 CallReference 的两段式（`UserService.method`）补全为三段式（`order.UserService.method`）
  - **循环引用保护**：children() 方法不跨 Reference 返回 target

### Pass 4: DefaultValidatingPass

- 输入：Pass 3 产出的已链接 ModuleContext
- 输出：诊断信息（错误/警告集合）
- 架构：**事件分发器模式**，ValidatingDispatcher 分发事件，多个 Validator 监听处理
- 内置 Validator：

| Validator | 职责 |
|-----------|------|
| NamingValidator | 文件名匹配检查 |
| DuplicateDefinitionValidator | 重复定义检测 |
| DefaultValueTypeValidator | 默认值类型匹配 |
| PathVariableValidator | @PathVariable 存在性 |
| DelegatesValidator | delegates 参数/返回值一致性 |
| UtilCallsValidator | util 调用限制 |
| UndeclaredFileValidator | 未在 module 中声明的文件扫描 |
| FilePathValidator | 文件路径有效性 |

---

## 核心类关系

```
DslProcessor (接口)
  └── FlowaidDslProcessor (实现)
        ├── DiscoveringPass
        ├── IndexingPass (接口) → DefaultIndexingPass
        ├── LinkingPass (接口)  → DefaultLinkingPass + TypeResolver
        ├── ValidatingPass (接口) → DefaultValidatingPass
        │     └── ValidatingDispatcher
        │           └── Validator (接口)
        │                 ├── NamingValidator
        │                 ├── DuplicateDefinitionValidator
        │                 └── ...（共 8 个）
        └── ModuleContext  ← 最终产物
```

## 与 Engine 模块的关系

```
Pipeline 输出（ModuleContext）
           │
           ▼
Engine 模块（Adapter → Template Data → FreeMarker Renderer）
           │
           ▼
      生成的 Java 代码
```

**相关参考**: [ADR-005](../adr/ADR-005-4Pass-Pipeline.md), [Session 12](../sessions/12_Phase1_Task2_4Pass设计_20260501.md)
