# Session 08: Phase 1 Task 2 - Model 设计完成

**日期**: 2026-04-29
**主题**: Phase 1 Task 2 - DSL Model 数据模型设计与 POJO 实现

***

## 成果摘要

完成了 Task 2 的最后一项核心工作：**DSL Model 数据模型设计**。确定了 20+ 个 POJO 类及其结构，涵盖 7 种 DSL 文件类型、类型系统、结构元素和属性类型。同时完善了 ANTLR4 语法文件，统一了 entityType 和 enumType 的设计（支持简单引用、具名内联、匿名内联三种形式）。

***

## 详细结论

### 1. ANTLR4 生成的代码分离

将 ANTLR4 生成的 Lexer/Parser/Visitor 代码与手写代码分离：

- 生成的代码：`target/generated-sources/antlr4/`
- 手写代码：`src/main/java/com/flowaid/core/dsl/model/`

### 2. Model 类设计原则

| 原则              | 说明                                  |
| --------------- | ----------------------------------- |
| 不依赖 ANTLR4      | POJO 是纯 Java 对象，不直接引用 ANTLR4 类      |
| 使用 record       | 简洁、不可变、无需 Lombok                    |
| 统一 Type 接口      | 所有类型实现 `Type` 接口，提供 `getTypeName()` |
| 用 String 代替复杂类型 | 标识符、路径变量等用 String，必要时再拆解            |

### 3. POJO 类清单

**文件类型（7种）**：

| 类                | 说明    |
| ---------------- | ----- |
| `FlowaidFile`    | 基类接口  |
| `ModuleFile`     | 模块文件  |
| `ServiceFile`    | 服务文件  |
| `ControllerFile` | 控制器文件 |
| `EntityFile`     | 实体文件  |
| `EnumFile`       | 枚举文件  |
| `UtilFile`       | 工具文件  |
| `ComponentFile`  | 组件文件  |

**类型系统**：

| 类               | 说明                     |
| --------------- | ---------------------- |
| `Type`          | 类型接口                   |
| `PrimitiveType` | 原始类型（String, Long 等）   |
| `EntityType`    | 实体类型（简单引用、具名/匿名内联）     |
| `EnumType`      | 枚举类型（简单引用、具名/匿名内联）     |
| `ListSetType`   | List/Set 泛型            |
| `MapType`       | Map 泛型                 |
| `WildcardType`  | 通配符类型（? extends/super） |
| `VoidType`      | void 类型                |

**结构元素**：

| 类                     | 说明           |
| --------------------- | ------------ |
| `MethodDeclaration`   | 方法声明         |
| `Parameter`           | 参数（支持注解、默认值） |
| `FieldDeclaration`    | 字段声明         |
| `EndpointDeclaration` | 端点声明         |

**属性类型**：

| 类               | 说明                            |
| --------------- | ----------------------------- |
| `Description`   | 描述                            |
| `Business`      | 业务描述（需要解析竖线意图）                |
| `CallReference` | 方法调用引用（module.service.method） |
| `Literal`       | 字面量                           |
| `Path`          | HTTP 路径（支持路径变量解析）             |
| `PathSegment`   | 路径段（区分普通文本和路径变量）              |

### 4. entityType / enumType 设计

统一的设计，支持三种形式：

```antlr
entityType
    : Identifier entityBody    // 具名内联：OrderItem { id: Long }
    | entityBody               // 匿名内联：{ id: Long }
    | Identifier              // 简单引用：Coupon
    ;

enumType
    : Identifier enumBody       // 具名内联：Status [PENDING, PAID]
    | enumBody                 // 匿名内联：[HIGH, MEDIUM]
    | Identifier               // 简单引用：OrderStatus
    ;
```

对应的 POJO：

```java
public record EntityType(
    String identifier,                    // null 表示匿名
    List<FieldDeclaration> fields        // null 表示简单引用
) implements Type {}

public record EnumType(
    String identifier,                    // null 表示匿名
    List<String> values                   // null 表示简单引用
) implements Type {}
```

### 5. g4 语法文件更新

- 统一 entityType/enumType 设计
- 更新 sessions/04、05、06 文档

***

## 更新日志

| 会话文件                                       | 更新内容                        |
| ------------------------------------------ | --------------------------- |
| 02\_Phase1开发计划\_20260426.md                | 更新 Task 2 描述，反映最新 DSL 设计    |
| 04\_Phase1\_Task2\_DSL设计\_20260427.md      | 更新类型系统，entity/enum 内联语法     |
| 05\_Phase1\_Task2\_BNF规范\_20260427.md      | 更新 entityType/enumType 定义   |
| 06\_Phase1\_Task2\_ANTLR4语法文件\_20260428.md | 更新 entityType/enumType 语法说明 |

***

## 下一步

**Phase 1 Task 2 核心完成！** 剩余工作：

- [ ] 实现 Visitor（FlowaidDSLVisitorImpl）
- [ ] 实现 Parser 封装（FlowaidParser）

**Phase 1 Task 3 即将开始**：

- [ ] 设计 FreeMarker 模板
- [ ] 实现模板渲染器
- [ ] 实现代码输出
- [ ] 支持代码覆盖策略

***

## 附录：POJO 字段命名

| 类                   | 字段                                                                   | 说明            |
| ------------------- | -------------------------------------------------------------------- | ------------- |
| EntityType          | `identifier`, `fields`                                               | 简洁清晰          |
| EnumType            | `identifier`, `values`                                               | 简洁清晰          |
| Description         | `value`                                                              | 统一用 value     |
| Business            | `value`                                                              | 统一用 value     |
| EndpointDeclaration | `service`, `method`                                                  | delegates 的拆分 |
| Parameter           | `parameterAnnotation`, `identifier`, `parameterType`, `defaultValue` | 与 g4 一致       |

***

**给 AI 的提示**：继续工作时，请先阅读 [02\_Phase1开发计划\_20260426.md](02_Phase1开发计划_20260426.md) 了解整体计划，阅读本文档了解 Model 设计。
