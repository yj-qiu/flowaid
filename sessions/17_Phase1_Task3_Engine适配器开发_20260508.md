# Session 17: Phase 1 Task 3 - Engine 适配器开发

**日期**: 2026-05-08
**最后更新**: 2026-05-09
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

### 1. 包结构设计（已实现）

```
engine/
├── adapter/                    # 适配器层
│   ├── component/              # 组件级适配器（供顶级适配器复用）
│   │   ├── FieldAdapter.java
│   │   ├── ParameterAdapter.java
│   │   ├── TypeAdapter.java
│   │   ├── MethodAdapter.java
│   │   ├── EndpointAdapter.java
│   │   ├── DelegatesAdapter.java
│   │   ├── CallReferenceDependencyAdapter.java
│   │   └── DelegatesDependencyAdapter.java
│   ├── TemplateAdapter.java   # 适配器接口
│   ├── AdapterRegistry.java   # 适配器注册表（IoC 容器）
│   ├── EntityAdapter.java
│   ├── RequestAdapter.java
│   ├── ResponseAdapter.java
│   ├── EnumAdapter.java
│   ├── ServiceAdapter.java
│   ├── ServiceImplAdapter.java
│   ├── ControllerAdapter.java
│   ├── UtilAdapter.java
│   ├── ComponentAdapter.java
│   ├── MapperAdapter.java
│   └── MapperXmlAdapter.java
├── template/                  # Data 记录（模板数据）
│   ├── EntityData.java
│   ├── RequestData.java
│   ├── ResponseData.java
│   ├── EnumData.java
│   ├── ServiceData.java
│   ├── ServiceImplData.java
│   ├── ControllerData.java
│   ├── UtilData.java
│   ├── ComponentData.java
│   ├── MapperData.java
│   ├── MapperXmlData.java
│   └── component/
│       ├── FieldData.java
│       ├── ParameterData.java
│       ├── TypeData.java
│       ├── MethodData.java
│       ├── EndpointData.java
│       ├── DelegatesData.java
│       └── DependencyData.java
├── renderer/                  # 渲染器
│   ├── TemplateRenderer.java
│   ├── TemplateProvider.java
│   ├── FreeMarkerTemplateProvider.java
│   └── FreeMakerTemplateRenderer.java
├── util/                      # 工具类
│   ├── StringUtils.java
│   ├── ImportCollector.java
│   └── DependencyCollector.java
├── GeneratorConfig.java
└── CodeGenerationException.java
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

### 6. Import 收集（ImportCollector / DependencyCollector）

| 收集器 | 职责 |
| ----- | --- |
| ImportCollector | 收集 Java import 语句 |
| DependencyCollector | 收集依赖注入信息（DependencyData） |

**ImportCollector 方法**：
- `collect(String...)` - 收集导入路径
- `collectType(TypeData)` - 收集类型导入
- `collectParameters(List<ParameterData>)` - 收集参数类型导入
- `collectMethods(List<MethodData>)` - 收集方法参数和返回值导入
- `collectEndpoints(List<EndpointData>)` - 收集端点参数和返回值导入
- `collectDependencies(List<DependencyData>)` - 收集依赖类型导入
- `collectFields(List<FieldData>)` - 收集字段类型导入

**DependencyCollector 方法**：
- `collect(DependencyData...)` - 收集依赖
- `collectMethods(List<MethodData>)` - 从方法中收集 callReference 依赖
- `collectEndpoints(List<EndpointData>)` - 从端点中收集 delegates 依赖
- `collectDelegates(DelegatesData)` - 收集 delegates 依赖

### 7. Lombok 注解

- Entity: `@Data`, `@TableName`
- Request/Response: `@Data`

### 8. MyBatis-Plus 支持

- Service: `IService<EntityType>`
- ServiceImpl: `ServiceImpl<MapperType, EntityType>`
- Mapper: `BaseMapper<EntityType>`

### 9. BaseEntity 支持

- MapperXml 中硬编码 baseEntity 字段（id, created_at, updated_at, deleted）
- Entity 继承 BaseEntity

### 10. 模板文件

```
templates/
├── shared/
│   ├── header.ftl
│   ├── imports.ftl
│   ├── classJavadoc.ftl
│   └── fieldJavadoc.ftl
├── provided/
│   └── baseEntity.ftl
├── entity.ftl
├── dto.ftl (request.ftl, response.ftl)
├── enum.ftl
├── service.ftl
├── serviceImpl.ftl
├── controller.ftl
├── mapper.ftl
├── mapperXml.ftl
├── util.ftl
└── component.ftl
```

## 下一步

### 已完成项 ✅

1. ✅ 所有 Adapter 实现完成
2. ✅ DependencyData.type 已改为 TypeData 类型
3. ✅ DelegatesAdapter 参数顺序已修复
4. ✅ DependencyCollector 已创建
5. ✅ TemplateProvider 和 Renderer 已实现

### 后续任务

1. 创建 GenerationPlan 相关设计
2. 实现 GenerationEngine 协调器
3. 编写单元测试验证适配器逻辑
4. 端到端测试（DSL → 生成代码）

