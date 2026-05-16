# Engine 代码生成架构

**定义**: flowaid-core 的 Engine 模块负责将 DSL ModuleContext 转换为 Java 代码，采用 Adapter → Template Data → FreeMarker Renderer 三层架构。

**适用范围**: 理解代码生成流程、新增文件类型、修改模板数据。

---

## 架构总览

```
ModuleContext（Pipeline 输出）
       │
       ▼
┌──────────────────┐
│   Adapter 层      │  DSL model → Template Data 转换
│   (每类文件一个)   │
└────────┬─────────┘
         │
┌────────▼─────────┐
│  Template Data    │  POJO，供 FreeMarker 模板使用
│  (每类文件一个)   │
└────────┬─────────┘
         │
┌────────▼─────────┐
│  Renderer 层      │  FreeMarker 模板渲染
│  (FreeMarker)    │
└────────┬─────────┘
         │
         ▼
  生成的 Java 代码
```

---

## 核心类

| 类 | 职责 |
|----|------|
| `FlowaidDslProcessor` | Pipeline 入口，输出 ModuleContext |
| `FreeMarkerCodeGenerator` | 代码生成器入口，遍历 ModuleContext，调度各类型 Adapter |
| `GenerationPlan` | 生成计划，包含 FileTask 列表（文件类型 + 输出路径 + 分组） |
| `AdapterRegistry` | Adapter 注册中心，按 FileType 查找对应 Adapter |
| `FreeMarkerTemplateProvider` | 模板加载器，从 classpath:templates/ 加载 .ftl 文件 |
| `FreeMarkerTemplateRenderer` | 模板渲染器，将 Template Data + .ftl 渲染为字符串 |

---

## Adapter 列表

| Adapter | 输入 | 输出 Data | 生成文件 |
|---------|------|-----------|---------|
| EntityAdapter | EntityFile | EntityData | model/entity/{Name}.java |
| RequestAdapter | EntityFile（request） | RequestData | model/request/{Name}.java |
| ResponseAdapter | EntityFile（response） | ResponseData | model/response/{Name}.java |
| EnumAdapter | EnumFile | EnumData | model/enums/{Name}.java |
| ServiceAdapter | ServiceFile | ServiceData | service/{Name}.java |
| ServiceImplAdapter | ServiceFile | ServiceImplData | service/impl/{Name}Impl.java |
| ControllerAdapter | ControllerFile | ControllerData | controller/{Name}.java |
| UtilAdapter | UtilFile | UtilData | util/{Name}.java |
| ComponentAdapter | ComponentFile | ComponentData | component/{Name}.java |
| MapperAdapter | EntityFile | MapperData | mapper/{Name}Mapper.java |
| MapperXmlAdapter | EntityFile | MapperXmlData | resources/mapper/{Name}Mapper.xml |
| ProvidedAdapter | （内置基础类） | ProvidedData | 预置基类 |

---

## Template Data 类型

每类 Data 包含该类型所需的所有渲染信息：

| Data 类 | 包含字段 |
|---------|---------|
| EntityData | packageName, className, fields, imports, annotations, javadoc |
| ServiceData | packageName, className, methods, imports |
| ControllerData | basePath, endpoints, delegates |
| EnumData | className, values, javadoc |
| RequestData/ResponseData | 类似 EntityData |
| MethodData | methodName, parameters, returnType, business |
| FieldData | fieldName, fieldType, defaultValue, annotations |

---

## FreeMarker 模板位置

模板文件位于 `flowaid-core/engine/src/main/resources/templates/`：

```
templates/
├── entity.ftl          # 实体类
├── request.ftl         # 请求 DTO
├── response.ftl        # 响应 DTO
├── enum.ftl            # 枚举类
├── service.ftl         # Service 接口
├── serviceImpl.ftl     # Service 实现
├── controller.ftl      # Controller
├── util.ftl            # 工具类
├── component.ftl       # 组件类
├── mapper.ftl          # Mapper 接口
├── mapperXml.ftl       # Mapper XML
├── shared/             # 共享模板片段（header, imports 等）
└── provided/           # 预置模板（baseEntity.ftl 等）
```

---

## 生成范围

**生成的骨架代码**：
- Entity 实体类（字段、getter/setter）
- DTO（请求/响应对象）
- Controller REST API 端点
- Service 接口定义
- Mapper 接口 + XML

**不生成**：
- Service 实现类的业务逻辑
- 业务规则的实现代码
- 公用方法（Utility）的实现

**相关参考**: [Session 16](../sessions/16_Phase1_Task3_模板与模板数据规约_20260507.md), [Session 18](../sessions/18_Phase1_Task3_CodeGenerator设计_20260509.md)
