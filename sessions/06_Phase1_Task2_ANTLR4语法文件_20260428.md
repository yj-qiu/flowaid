# Session 06: Phase 1 Task 2 - ANTLR4 语法文件

**日期**: 2026-04-28
**主题**: Phase 1 Task 2 - Flowaid DSL ANTLR4 语法文件

---

## 成果摘要

完成了 FlowaidDSL.g4 ANTLR4 语法文件的完整设计与规范化，与 05_BNF规范 保持同步。语法文件支持模块、Service、Controller、Entity、Enum、Util、Component 七种文件类型，以及完整的类型系统、路径表达式和属性定义。

---

## 详细结论

### 1. 文件结构

```
grammar/FlowaidDSL.g4
```

### 2. 支持的文件类型

| 文件类型 | 扩展名 | 说明 |
|---------|--------|------|
| Module | `.module` | 模块主文件，定义模块元信息 |
| Service | `.fld` | 服务类文件 |
| Controller | `.fld` | 控制器类文件 |
| Entity | `.fld` | 实体类文件 |
| Enum | `.fld` | 枚举类型文件 |
| Util | `.fld` | 工具类文件 |
| Component | `.fld` | 组件类文件 |

### 3. 词法规则要点

**保留字**：`module`, `service`, `controller`, `entity`, `enum`, `util`, `component`, `method`, `endpoint`, `description`, `business`, `delegates`, `basePath`, `extends`, `List`, `Set`, `Map`, `void`, `calls` 等

**HTTP 方法**：区分大小写（GET, POST, PUT, DELETE, PATCH）

**注解**：`@PathVariable`, `@RequestParam`, `@RequestBody`, `@RequestHeader`

**标识符**：Java标识符格式（字母或下划线开头，可包含数字）

### 4. 语法规则要点

**分号作为分隔符**：
- moduleBody: `(moduleProperty SEMICOLON)+`
- serviceBody: `(serviceProperty | methodDeclaration)+`
- controllerBody: `(controllerProperty | endpointDeclaration)+`
- endpointBody: `(endpointProperty SEMICOLON)+`
- methodBody: `methodProperty (SEMICOLON methodProperty)* SEMICOLON?`

**尾随逗号支持**：
- identifierList: `Identifier (COMMA Identifier)* COMMA?`
- parameterList: `parameter (COMMA parameter)* COMMA?`
- enumValueList: `Identifier (COMMA Identifier)* COMMA?`
- callReferenceList: `Identifier (COMMA Identifier)* COMMA?`

**可选注解参数**：
- parameter: `parameterAnnotation? Identifier COLON parameterType (ASSIGN literal)?`
- 参数可带多个注解

**可选 block**：
- endpointDeclaration: `(endpointBlock | SEMICOLON)`
- methodDeclaration: `(methodBlock | SEMICOLON)`
- endpointBlock: `LBRACE endpointBody? RBRACE`

**HTTP 路径**：
- path: `SLASH (Identifier | pathSegment) (SLASH (Identifier | pathSegment))*`
- pathSegment: `LBRACE Identifier RBRACE`
- 支持 `/users/{id}/orders` 格式

**内联类型**：
- entityType: `Identifier entityBody | entityBody | Identifier`
  - 支持简单引用：`Coupon`
  - 支持具名内联：`OrderItem {id: Long; name: String}`
  - 支持匿名内联：`{id: Long; name: String}`
- enumType: `Identifier enumBody | enumBody | Identifier`
  - 支持简单引用：`OrderStatus`
  - 支持具名内联：`Status [PENDING, PAID]`
  - 支持匿名内联：`[HIGH, MEDIUM]`

### 5. 类型系统

**primitiveType**：String, Long, Integer, Boolean, Double, Float, BigDecimal, LocalDate, LocalDateTime, LocalTime, Date, Object

**entityType**：标识符（单独或带内联实体）、或内联实体

**genericType**：List<T>, Set<T>, Map<K, V>, ? extends T, ? super T

**enumType**：标识符（单独或带内联枚举）、或内联枚举

### 6. 与 BNF 规范的对应关系

| BNF 概念 | ANTLR4 语法规则 | 说明 |
|---------|----------------|------|
| `<identifier>` | `Identifier` | Java标识符格式 |
| `<string-literal>` | `StringLiteral` | 双引号或单引号 |
| `<identifier-list>` | `identifierList` | 支持尾随逗号 |
| `<parameter-annotation>*` | `parameterAnnotation?` (可重复) | 支持多个注解 |
| `<path>` | `path` | 支持路径变量 `{id}` |
| `<entity-type>` | `entityType` | 标识符可选 + entityBody |
| `<enum-type>` | `enumType` | 标识符可选 + enumBody |
| `<field-declaration-list>` | `fieldDeclarationList` | 分号分隔 |

---

## 语法示例

### Module 文件
```java
module order {
    description: "订单模块";
    services: [OrderService, OrderQueryService,];
    controllers: [OrderController,];
    entities: [Order, RefundRequest, RefundResponse,]
}
```

### Service 文件
```java
service OrderService {
    description: "订单核心服务";

    method refund(RefundRequest): RefundResponse {
        description: "退款处理";
        business: "验证订单状态，||更新库存||"
    };

    method findById(Long): Order;
}
```

### Controller 文件
```java
controller OrderController {
    basePath: "/api/orders";

    endpoint POST /{orderId}/refund(
        @PathVariable orderId: Long,
        @RequestBody request: RefundRequest
    ): RefundResponse {
        description: "退款接口";
        delegates: OrderService.refund
    };

    endpoint GET /list(
        @RequestParam status: String = "PENDING",
        @RequestParam page: Integer = 1,
        @RequestParam size: Integer = 10
    ): List<Order>;
}
```

### Entity 文件
```java
entity Order: {
    id: Long;
    orderNo: String;
    status: OrderStatus;
    amount: BigDecimal;
    items: List<OrderItem>
};

entity OrderItem: Item: {
    id: Long;
    name: String;
    quantity: Integer
};
```

### Enum 文件
```java
enum OrderStatus: [PENDING, PAID, SHIPPED, COMPLETED,];

entity Order: {
    id: Long;
    status: [PENDING, PAID, SHIPPED];
    priority: [HIGH, MEDIUM, LOW]
};
```

---

## 设计决策

| 项目 | 决策 |
|------|------|
| 分号分隔 | 所有 body 内容使用分号分隔，保持一致 |
| 尾随逗号 | identifierList、parameterList 等支持尾随逗号 |
| HTTP 方法大小写 | 区分大小写（GET vs get） |
| endpoint block 可选 | endpoint 可选择是否包含 block |
| 注解可选 | parameter 支持零个或多个注解 |
| 内联具名实体 | `Identifier: { ... }` 语法 |
| 内联枚举 | `[A, B, C]` 可作为字段类型 |

---

## 下一步

- [ ] 实现 DSL 解析器（基于 ANTLR4）
- [ ] 定义 DSL 数据模型（Java POJO）
- [ ] 实现语法验证
- [ ] 完善错误提示信息
- [ ] 支持 IDE 语法高亮插件（IntelliJ/VS Code）

---

## 参考

- [04_Phase1_Task2_DSL设计_20260427.md](04_Phase1_Task2_DSL设计_20260427.md) - DSL 设计文档
- [05_Phase1_Task2_BNF规范_20260427.md](05_Phase1_Task2_BNF规范_20260427.md) - BNF 语法规范
- [FlowaidDSL.g4](../flowaid-core/dsl/src/main/antlr4/FlowaidDSL.g4) - ANTLR4 语法文件
