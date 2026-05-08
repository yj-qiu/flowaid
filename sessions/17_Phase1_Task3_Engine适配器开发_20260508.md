# Session 17: Phase 1 Task 3 - Engine 适配器开发

**日期**: 2026-05-08
**主题**: Phase 1 Task 3 - 代码生成器 Engine 适配器开发

***

## 后端架构说明

### 调用流程

```
外部输入
├── moduleContext      → DSL 模型上下文（解析后的 AST）
├── templateProvider   → 模板提供者
└── config            → 配置

↓

Generation Plan（生成计划）
├── 需要生成哪些文件
└── 依赖关系

↓

调用者按需请求
├── adapter.adapt(dslObject) → Record
│   └── 内部缓存：同一对象只 adapt 一次
└── renderer.render(record) → String
```

### Adapter 职责

| 职责       | 说明                                                |
| -------- | ------------------------------------------------- |
| **接收依赖** | 持有 AdapterRegistry 引用，通过 `registry.config()` 获取配置 |
| **缓存**   | 同一对象只 adapt 一次（由 Registry 管理）                     |
| **组合**   | 内部调用其他 adapter                                    |
| **返回**   | Record 给 renderer                                 |

### AdapterRegistry 职责

| 职责       | 说明                            |
| -------- | ----------------------------- |
| **持有配置** | `config()` 返回 GeneratorConfig |
| **管理实例** | 缓存已创建的 Adapter 实例             |
| **依赖注入** | 创建 Adapter 时传入 Registry 引用    |

***

## 成果摘要

完成了 Engine 模块的适配器（Adapter）层设计与实现，建立了完整的 DSL → Data 转换链路。包括组件级适配器和顶级文件适配器，并设计了基于 Registry 的依赖注入机制。

## 详细结论

### 1. 包结构设计

```
engine/
├── adapter/                    # 适配器层
│   ├── component/              # 组件级适配器（供顶级适配器复用）
│   │   ├── FieldDataAdapter
│   │   ├── ParameterDataAdapter
│   │   ├── TypeDataAdapter
│   │   ├── MethodDataAdapter
│   │   ├── EndpointDataAdapter
│   │   ├── CallReferenceDependencyAdapter
│   │   └── DelegatesDependencyAdapter
│   ├── TemplateAdapter.java   # 适配器接口
│   ├── AdapterRegistry.java   # 适配器注册表（IoC 容器）
│   ├── EntityAdapter
│   ├── RequestAdapter
│   ├── ResponseAdapter
│   ├── EnumAdapter
│   ├── ServiceAdapter
│   ├── ServiceImplAdapter
│   ├── ControllerAdapter
│   ├── UtilAdapter
│   ├── ComponentAdapter
│   ├── MapperAdapter
│   └── MapperXmlAdapter
├── template/                  # Data 记录（模板数据）
│   └── component/
├── renderer/                  # 渲染器
├── util/                      # 工具类
│   ├── StringUtils.java
│   └── ImportsCollector.java
└── GeneratorConfig.java
```

### 2. AdapterRegistry 设计

- **无单例模式**，由 Registry 管理实例生命周期
- Adapter 构造器接收 `AdapterRegistry` 引用
- 通过 `registry.config()` 获取配置
- 缓存机制：同一 Adapter 类型返回同一实例

### 3. 命名策略（StringUtils）

- `toSnakeCase`: 驼峰转蛇形
- `toCamelCase`: 首字母小写
- `toTitleCase`: 首字母大写+其余小写
- `toPascalCase`: 首字母大写+其余不变
- `removeSuffix`: 去除后缀（用于提取 baseName）

### 4. 包路径规范

| 类型          | 包路径                                   |
| ----------- | ------------------------------------- |
| Entity      | basePackage.moduleName.model          |
| Request     | basePackage.moduleName.model.request  |
| Response    | basePackage.moduleName.model.response |
| Enum        | basePackage.moduleName.model.enums    |
| Service     | basePackage.moduleName.service        |
| ServiceImpl | basePackage.moduleName.service.impl   |
| Controller  | basePackage.moduleName.controller     |
| Mapper      | basePackage.moduleName.mapper         |
| Util        | basePackage.moduleName.util           |
| Component   | basePackage.moduleName.component      |

### 5. 后缀处理规则

- Service: `OrderService` → baseName=`Order`, `OrderServiceImpl`, `OrderEntity`, `OrderMapper`
- Controller: `OrderController` → 直接使用，不加后缀
- Entity: `User` → `UserEntity`
- Mapper: `User` → `UserMapper`

### 6. Import 收集

- 使用 `ImportsCollector.collectMethodParams()` 收集方法参数的 import
- Controller 单独收集 endpoints 的参数和返回值 import
- 依赖服务的 import 单独收集

### 7. Lombok 注解

- Entity: `@Data`, `@TableName`
- Request/Response: `@Data`

### 8. MyBatis-Plus 支持

- Service: `IService<EntityType>`
- ServiceImpl: `ServiceImpl<MapperType, EntityType>`
- Mapper: `BaseMapper<EntityType>`

## 下一步

### 未完成项

1. `DependencyData.type` 已改为 `TypeData` 类型，但使用方（CallReferenceDependencyAdapter、DelegatesDependencyAdapter、ControllerAdapter）尚未更新
2. Entity identifier 的命名问题待确认（`User` vs `UserEntity`）
3. Controller 中 `delegates` 字符串的构建逻辑待移到 EndpointDataAdapter

### 后续任务

1. 完成 `DependencyData` 的 TypeData 集成
2. 创建 GenerationPlan 相关设计
3. 实现 TemplateProvider 和 Renderer
4. 实现 GenerationEngine 协调器
5. 编写单元测试验证适配器逻辑

