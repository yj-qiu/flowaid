# DDD 四层架构约定

**定义**: flowaid-server 的模块采用 DDD（Domain-Driven Design）四层架构——domain、application、infrastructure、interfaces。每层有严格的依赖方向和职责边界。

**适用范围**: flowaid-server 下所有新建模块（当前 `versioning/` 为完整实现，`compiler/` 待重构）。

---

## 层间依赖规则

```
interfaces → application → domain ← infrastructure
                              ↑
                           （domain 不依赖任何外部层）
```

- **domain**: 零外部依赖，只依赖 Java 标准库。包含聚合根、值对象、领域服务接口、仓储接口、领域异常
- **application**: 依赖 domain 层。编排领域服务，做领域模型 ↔ DTO 转换。不包含业务逻辑
- **infrastructure**: 依赖 domain 层。实现领域服务接口、仓储接口。包含 ORM 实体/Mapper/缓存等技术实现
- **interfaces**: 依赖 application 层。包含 Controller、DTO。不直接访问 domain 层

---

## 每层文件结构约定

以 `versioning/` 模块为例：

```
{module}/
├── domain/
│   ├── model/           # 聚合根（Aggregate Root）、实体（Entity）、值对象（Value Object）
│   ├── repository/      # 仓储接口（Interface）
│   ├── service/         # 领域服务接口（Interface）
│   └── package-info.java
├── application/
│   └── service/         # 应用服务（编排领域服务，含 DTO 转换）
│       └── package-info.java
├── infrastructure/
│   ├── cache/           # 缓存实现
│   ├── persistence/     # ORM 实体 + Mapper
│   ├── repository/      # 仓储实现（DataSource*Repository）
│   ├── service/         # 领域服务实现（Core*Service）
│   └── package-info.java
└── interfaces/
    ├── controller/      # REST Controller
    └── dto/             # 数据传输对象
        └── package-info.java
```

## 命名规范

| 层 | Java 类命名 | 说明 |
|----|------------|------|
| domain/model | `FileHead`, `FileVersion`, `FilePath`, `VersionId` | 聚合根/实体用名词，值对象用 record |
| domain/repository | `FileHeadRepository`, `FileVersionRepository` | 接口，按聚合根命名 |
| domain/service | `VersionGuardService` | 接口，动词 + Service |
| application/service | `VersioningAppService` | 动词 + AppService 后缀 |
| infrastructure/persistence | `FileHeadEntity`, `FileVersionEntity` | ORM 实体，区别于 domain model |
| infrastructure/persistence | `FileHeadMapper`, `FileVersionMapper` | MyBatis-Plus Mapper |
| infrastructure/repository | `DataSourceFileHeadRepository` | DataSource 前缀 |
| infrastructure/service | `CoreVersionGuardService` | Core 前缀 |
| infrastructure/cache | `VersionCacheManager` | CacheManager 后缀 |
| interfaces/controller | `VersioningController` | 模块名 + Controller |
| interfaces/dto | `WriteContentRequest`, `VersionChainDto` | Request/Dto 后缀 |

## 关键约束

1. **DTO 不依赖领域模型**：interfaces/dto 中的类不能引用 domain/model 中的类，转换逻辑在 application/service 中
2. **领域模型不依赖基础设施**：domain/model 中不能出现 `@TableName`、`@Mapper` 等 ORM 注解
3. **仓储接口在 domain 层**：定义在 domain/repository/，实现在 infrastructure/repository/
4. **领域服务接口在 domain 层**：定义在 domain/service/，实现在 infrastructure/service/
5. **每个子包都有 package-info.java**：虽不强制，但项目中遵循此惯例

## 额外约束

### 应用服务之间不得互相依赖

应用服务（Application Service）是编排层，不应依赖另一个应用服务。如果多个应用服务需要相同的领域操作，它们应共同依赖领域层的服务接口。

正确：
```
GraphAppService → CompilerService (domain)  ✅
CompilationAppService → CompilerService (domain)  ✅
```

错误：
```
GraphAppService → CompilationAppService  ❌
```

## 当前模块状态

| 模块 | DDD 状态 | 说明 |
|------|---------|------|
| versioning | ✅ 完整四层 | 47 个文件，严格遵循上述约定 |
| compiler | ✅ 完整四层 | Compilation 聚合根 + Graph 领域模型 + GraphicService 领域接口 + CoreDslCompiler 实现 + DslFileScanner 基础设施 |
| filesystem | — | 非 DDD 结构，作为底层基础设施 |

**相关参考**: [ADR-001](../adr/ADR-001-守卫代理模式.md), [ADR-008](../adr/ADR-008-Compilation聚合根状态机.md), [ADR-016](../adr/ADR-016-Graph作为Compilation聚合根衍生视图.md), [Session 20](../sessions/20_Phase2_开发计划_20260509.md), [Session 25](../sessions/25_Phase2_Task4_完成_20260516.md), [Session 35](../sessions/35_Phase4_Graph后端实现与DDD重构_20260521.md)
