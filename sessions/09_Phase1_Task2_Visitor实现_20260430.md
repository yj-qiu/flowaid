# Session 09: Phase 1 Task 2 - Visitor 实现与 Parser 封装

**日期**: 2026-04-30
**主题**: Phase 1 Task 2 - Visitor 实现与 DSL 解析引擎

---

## 成果摘要

完成了 Phase 1 Task 2 的最后一部分工作：实现 `FlowaidDSLVisitorImpl` 解析器和封装 `FlowaidParser`。确定了 DSL 到 Java 代码引擎的核心模块架构：Lexer/Parser → Visitor → Model POJO → Template Engine。

---

## 详细结论

### 1. 模块架构确定

```
flowaid-core (pom)
├── dsl (flowaid-core-dsl)
│   ├── model/          ← POJO 类
│   ├── antlr4/         ← ANTLR4 生成的代码
│   ├── visitor/        ← FlowaidDSLVisitorImpl
│   └── parser/         ← FlowaidParser 封装
│
└── engine (flowaid-core-engine)  ← 对外唯一入口
    ├── templates/      ← FreeMarker 模板
    └── FlowaidEngine.java
```

### 2. 核心模块职责

| 模块 | 职责 | 状态 |
|------|------|------|
| **Lexer** | 词法分析：将 DSL 文本转换为 Token 流 | ✅ ANTLR4 生成 |
| **Parser** | 语法分析：将 Token 流转换为 ParseTree | ✅ ANTLR4 生成 |
| **Visitor** | 遍历 ParseTree，转换为 Model POJO | 🔴 实现中 |
| **Model POJO** | 纯 Java 领域对象 | ✅ 已完成 |
| **Parser Facade** | 封装 Lexer/Parser/Visitor，提供简洁 API | 🔴 实现中 |
| **Template Engine** | 模板渲染（FreeMarker） | 🔴 Task 3 |
| **Engine** | 对外暴露的唯一入口 | 🔴 Task 3 |

### 3. Visitor 基类选择

**错误方案**：
```java
extends AbstractParseTreeVisitor<FlowaidFile>
implements FlowaidDSLVisitor<FlowaidFile>  // ❌ 需要实现所有 50+ 方法
```

**正确方案**：
```java
extends FlowaidDSLBaseVisitor<FlowaidFile>  // ✅ 已实现所有方法，只需 override 我们需要的
```

### 4. 语法修正

修正了 `serviceBody`、`controllerBody`、`endpointBody`、`utilBody`、`componentBody` 的语法，从 `(xxx | yyy)+` 改为 `property? items*`：

```antlr
serviceBody      : serviceProperty? methodDeclaration* ;
controllerBody   : controllerProperty? endpointDeclaration* ;
endpointBody     : endpointProperty* ;
utilBody         : utilProperty? methodDeclaration* ;
componentBody    : componentProperty? methodDeclaration* ;
```

`basePathProperty` 语法修正为使用 `path` 规则（而非 StringLiteral）：

```antlr
basePathProperty
    : BASEPATH COLON path
    ;

path
    : SLASH (Identifier | pathSegment) (SLASH (Identifier | pathSegment))*
    ;

pathSegment
    : LBRACE Identifier RBRACE
    ;
```

### 5. 语义验证

在 Visitor 中实现了重复属性检查：

```java
if (description != null) {
    throw new DslException(
        "Duplicate description in module '" + identifier + "'",
        prop.getStart().getLine(),
        prop.getStart().getCharPositionInLine()
    );
}
```

### 6. 自定义异常

创建了 `DslException extends RuntimeException`，支持行号和列号定位。

### 7. 类型系统解析

实现了完整的类型解析方法：

| 方法 | 说明 |
|------|------|
| `parsePrimitiveType()` | 解析 String, Long, Integer 等 |
| `parseEntityType()` | 解析实体类型（引用/具名内联/匿名内联） |
| `parseEnumType()` | 解析枚举类型 |
| `parseGenericType()` | 解析 List/Set/Map/通配符 |
| `parseParameterType()` | 参数类型解析 |
| `parseReturnType()` | 返回类型解析（支持 void） |

### 8. Parser 封装思路

```java
public class FlowaidParser {
    public static FlowaidFile parse(Path dslFilePath) { ... }
    public static ModuleFile parseModule(Path moduleFilePath) { ... }
    public static ServiceFile parseService(Path serviceFilePath) { ... }
}
```

### 9. Delegates 类

将 `EndpointDeclaration` 中的 `service + method` 两个字段封装为 `Delegates` record：

```java
public record Delegates(
        String service,
        String method
) {}
```

这样使 `EndpointDeclaration` 结构更清晰，委托目标的语义更完整。

---

## 待完成工作

### Phase 1 Task 2 剩余

- [x] Phase 1 Task 2 全部完成 ✅

### Phase 1 Task 3

- [ ] 设计 FreeMarker 模板
- [ ] 实现模板渲染器
- [ ] 实现代码输出
- [ ] 支持代码覆盖策略

---

## 关键设计决策记录

| 决策 | 结论 |
|------|------|
| Visitor 基类 | 继承 `FlowaidDSLBaseVisitor`，只 override 需要的 7 个文件级别方法 |
| 语义验证 | 在 Visitor 内直接检查，不单独抽取 |
| 类型解析 | 每个类型上下文有独立的 parse 方法，逻辑相似的参数/返回类型共用基础方法 |
| 模块拆分 | 暂不拆分 dsl 模块，保持 model + parser 在同一模块 |
| 模块命名 | generator → engine，更准确地反映角色 |

---

## 更新文件列表

| 文件 | 操作 |
|------|------|
| `FlowaidDSL.g4` | 修改多处 body 规则，basePathProperty 改为使用 path 规则；parameterType/returnType 移除 genericType，限制裸通配符 |
| `DslException.java` | 新建 |
| `Delegates.java` | 新建，封装 service + method |
| `EndpointDeclaration.java` | 修改，使用 Delegates 替代两个独立字段 |
| `FlowaidDSLVisitorImpl.java` | 修改 parsePath、parseEndpointDeclaration、parseParameterType、parseReturnType 方法 |
| `FlowaidParser.java` | 新建，解析器接口 |
| `DefaultFlowaidParser.java` | 新建，解析器实现类，添加语法错误检查 |
| `FlowaidParserTest.java` | 新建，解析器单元测试 |
| `TestDslHelper.java` | 新建，测试辅助工具类 |
| `dsl/valid/*.fld` | 新建，31 个有效 DSL 测试用例 |
| `dsl/invalid/*.fld` | 新建，5 个无效 DSL 测试用例 |
| `dsl/valid/*.fld` | 修正，多个文件修复参数命名和泛型语法 |
| `02_Phase1开发计划_20260426.md` | 修正 enum 语法（去掉冒号） |
| `05_Phase1_Task2_BNF规范_20260427.md` | 更新 descriptionProperty 引用，修正 enum 语法 |
| `06_Phase1_Task2_ANTLR4语法文件_20260428.md` | 更新 body 规则说明，修正 enum 语法 |
| `10_Phase1_Task2_测试覆盖_20260501.md` | 新建，测试覆盖与语法修正记录 |

---

## 下一步

Phase 1 Task 2 已全部完成，进入 **Task 3: 代码生成引擎**

---

**给 AI 的提示**：继续工作时，请先阅读 [02_Phase1开发计划_20260426.md](02_Phase1开发计划_20260426.md) 了解整体计划，阅读本文档了解当前进度。
