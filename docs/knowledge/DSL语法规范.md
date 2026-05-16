# Flowaid DSL 语法规范

**定义**: Flowaid DSL 是类 Java 声明式语法，用于定义业务模块的结构——实体、服务、控制器、组件和工具类，然后通过代码生成引擎生成 Spring Boot 项目骨架。

**适用范围**: 所有 `.fld` 文件和 `.module` 文件的编写和解析。

---

## 文件类型

| 文件扩展名 | 用途 | 对应生成 |
|-----------|------|---------|
| `.fld` | 类型定义（entity/service/controller/component/util） | Java 类 |
| `.module` | 模块声明 | 模块组织 |
| `.intention` | 自然语言到 API 的映射 | 元数据 |
| `config.yaml` | 项目全局配置（package、output path） | 包结构 |

---

## 模块声明（.module）

```java
module order {
    description: "订单模块";
    services: [OrderService, OrderQueryService,];
    controllers: [OrderController,];
    entities: [Order, RefundRequest, RefundResponse,];
    utils: [OrderUtil, DateUtils,];
    components: [CouponCalculator, InventoryChecker,];
}
```

字段为逗号分隔的引用列表，末尾可选逗号。

---

## 实体定义（entity）

```java
// 简单实体
entity Order {
    id: Long;
    orderNo: String;
    status: OrderStatus;
    amount: BigDecimal = 0.00;
    items: List<OrderItem>;
    createdAt: LocalDateTime;
}

// 继承
entity Order extends BaseEntity {
    orderNo: String;
}

// 具名内联实体
entity OrderItem Item {
    id: Long;
    name: String;
    quantity: Integer;
}
```

---

## 枚举定义（enum）

```java
// 单行
enum OrderStatus [PENDING, PAID, SHIPPED, COMPLETED]

// 多行
enum OrderStatus [
    PENDING,
    PAID,
    SHIPPED,
    COMPLETED
]

// 内联枚举作为字段类型
entity Order {
    status: [PENDING, PAID, SHIPPED];
}
```

---

## 服务定义（service）

```java
service OrderService {
    description: "订单核心服务";

    method create(request: CreateOrderRequest): Order {
        description: "创建新订单";
        business: "验证订单数据，创建订单记录";
    }

    method findById(orderId: Long): Order;

    method refund(request: RefundRequest): RefundResponse {
        description: "退款处理";
        business: "
            验证订单状态，如果已发货则需退货处理
            |更新库存|
            ||发送通知给用户||
        ";
    }
}

// 继承
service UserService extends BaseService {
    method findByRole(role: String): List<User>;
}
```

**business 字段**中使用 `|意图|`（内部方法）和 `||意图||`（外部方法）标记自然语言意图，由 AI 解析并映射到具体方法。

---

## 控制器定义（controller）

```java
controller OrderController {
    basePath: "/api/orders";

    endpoint POST /{orderId}/refund(
        @PathVariable orderId: Long,
        @RequestBody request: RefundRequest
    ): RefundResponse {
        description: "退款接口";
        delegates: OrderService.refund;
    }

    endpoint GET /{orderId}(@PathVariable orderId: Long): Order {
        delegates: OrderService.findById;
    }

    endpoint GET /list(
        @RequestParam status: String = "PENDING",
        @RequestParam page: Integer = 1,
        @RequestParam size: Integer = 10
    ): List<Order> {
        delegates: OrderService.findByStatus;
    }
}
```

**HTTP 方法**: GET, POST, PUT, DELETE, PATCH
**参数注解**: `@PathVariable`, `@RequestParam`, `@RequestBody`, `@RequestHeader`
**delegates**: 指向 service.method，生成的 Controller 会调用对应的 Service 方法

---

## 类型系统

| 类型 | 示例 | 说明 |
|------|------|------|
| 原生类型 | `String`, `Long`, `Integer`, `Boolean`, `BigDecimal`, `LocalDateTime` | 直接写类型名 |
| 实体引用 | `Order`, `RefundRequest` | 引用 entities/ 中定义的类型 |
| 内联实体 | `OrderItem { id: Long; name: String; }` | 带标识符的内联定义 |
| 匿名内联 | `{ id: Long; name: String; }` | 无标识符的内联定义 |
| 枚举引用 | `OrderStatus` | 引用已定义枚举 |
| 内联枚举 | `Status [PENDING, PAID]` | 带标识符的内联枚举 |
| 匿名内联枚举 | `[HIGH, MEDIUM, LOW]` | 无标识符的内联枚举 |
| List | `List<Order>` | Java 泛型 |
| Set | `Set<String>` | Java 泛型 |
| Map | `Map<String, Order>` | Java 泛型 |
| 通配符 | `? extends T` | Java 通配符 |

---

## 语法约定

| 项目 | 规范 |
|------|------|
| 代码块 | 花括号 `{ }` 表示层级 |
| 注释 | Java风格：`//` 单行、`/* */` 多行 |
| 继承 | `extends` 关键字（entity/service/util/component 均支持） |
| 默认值 | `字段: 类型 = 值` |
| 包管理 | 不需 package/import，解析器自动处理 |
| 文件组织 | 模块 = 文件夹，内部按类型分目录（entities/services/controllers 等） |

---

## 文件组织规范

```
.flowaid/
├── config.yaml
├── modules/
│   ├── .intention              # 全局自然语言-API映射
│   └── {模块名}/
│       ├── {模块名}.module     # 模块声明
│       ├── .intention           # 模块级意图映射
│       ├── entities/
│       │   ├── {实体}.fld
│       │   ├── requests/
│       │   ├── responses/
│       │   └── enum/
│       ├── services/
│       │   └── {服务}.fld
│       ├── controllers/
│       │   └── {控制器}.fld
│       ├── components/
│       │   └── {组件}.fld
│       └── utils/
│           └── {工具}.fld
```

**相关参考**: [Session 04](../sessions/04_Phase1_Task2_DSL设计_20260427.md), [Session 05](../sessions/05_Phase1_Task2_BNF规范_20260427.md)
