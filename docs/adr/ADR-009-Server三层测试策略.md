# ADR-009: Server 模块三层测试策略

**日期**: 2026-05-17
**来源**: 覆盖测试server模块（恢复误删文件后的测试补全）

**上下文**: flowaid-server 包含 FileSystem、Versioning、Compiler 三个核心模块，需要建立可持续的测试体系。单纯的 Mockito 测试无法验证基础设施层（SQLite/文件系统）的正确性，全量 SpringBootTest 集成测试又太慢且依赖太重。

**选项**:
  - A：纯 Mockito 单元测试，不启动 Spring 上下文
  - B：全量 SpringBootTest 集成测试，所有测试都启动完整 Spring 上下文
  - C：三层分层测试——应用层 Mockito 单元测试 + 基础设施层 SpringBootTest 集成测试 + 端到端冒烟测试

**决策**: 三层分层测试策略（选项 C）

**理由**:
  1. 测试速度与覆盖的平衡——应用层 17 个 Mockito 测试秒级完成，基础设施层和冒烟测试共 10 个 SpringBootTest 测试也在合理时间内
  2. 各层测试各司其职——应用层验证业务逻辑编排，基础设施层验证 SQLite/MyBatis-Plus 实际读写，冒烟测试验证 HTTP 端点可达性
  3. 测试隔离——集成测试和冒烟测试使用 `@DirtiesContext` + 动态属性（随机 SQLite 文件、随机文件系统根目录），互不干扰
  4. 测试类按层分包——`application/`、`infrastructure/`、`interfaces/`、`smoke/`，清晰的目录结构

**被否决选项的原因**:
  - A：无法验证 SQLite + MyBatis-Plus 持久化行为的正确性，且无法覆盖 HTTP 控制器端点
  - B：全量集成测试启动慢，且对纯逻辑的 AppService 层来说过于重量级（不需要数据库和完整上下文就能验证）

**影响**:
  1. 新增 17 个单元测试文件、10 个 SpringBootTest 文件
  2. 集成测试和冒烟测试统一使用 `@ActiveProfiles("test")` + `@DynamicPropertySource` 配置独立 SQLite 文件和文件系统根目录
  3. 所有测试可并行/顺序执行，互不影响
  4. `schema.sql` 在集成测试中自动初始化

**测试文件分布**:
  - `application/`: 3 个 AppService 单元测试
  - `infrastructure/`: 4 个集成测试（FileRepository/LockManager/CoreDslCompiler/VersionGuardService）
  - `interfaces/`: 3 个 Controller 测试
  - `smoke/`: 3 个端到端冒烟测试（Compiler + FileSystem + Versioning）