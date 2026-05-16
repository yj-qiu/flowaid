# Server 测试策略

**定义**: flowaid-server 模块的三层分层测试策略，平衡测试速度与覆盖范围。

**适用范围**: flowaid-server 模块的所有测试编写

## 分层结构

| 层 | 测试框架 | 启动上下文 | 测试内容 | 数量 |
|---|---------|-----------|---------|------|
| 应用层 (application/) | Mockito + JUnit 5 | 不启动 Spring | AppService 业务编排逻辑 | 3 |
| 基础设施层 (infrastructure/) | SpringBootTest | 完整 Spring 上下文 | SQLite + MyBatis-Plus 持久化、文件系统 IO | 4 |
| 接口层 (interfaces/) | SpringBootTest + TestRestTemplate | 完整 Spring + RANDOM_PORT | HTTP 控制器端点 | 3 |
| 冒烟层 (smoke/) | SpringBootTest + TestRestTemplate | 完整 Spring + RANDOM_PORT | 端到端主流程 | 3 |

## 约定

1. **测试隔离**: 集成测试和冒烟测试使用 `@DirtiesContext(classMode = BEFORE_CLASS)` + `@DynamicPropertySource` 配置独立的 SQLite 文件和文件系统根目录
2. **统一 Profile**: 所有 SpringBootTest 使用 `@ActiveProfiles("test")`
3. **动态属性**: 使用 `UUID.randomUUID().toString().substring(0, 8)` 生成测试 ID，确保并行执行不冲突
4. **目录结构**: 测试类按被测层分包，与主代码包结构对齐

## 示例

**应用层 Mockito 测试**:
```java
@ExtendWith(MockitoExtension.class)
class FileSystemServiceTest {
    @Mock private FileRepository fileRepository;
    @Mock private FolderRepository folderRepository;
    @InjectMocks private FileSystemService fileSystemService;
    // ...
}
```

**基础设施层集成测试**:
```java
@SpringBootTest
@ActiveProfiles("test")
@DirtiesContext(classMode = BEFORE_CLASS)
class CoreDslCompilerIntegrationTest {
    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("flowaid.filesystem.root-path", () -> ROOT_PATH);
        registry.add("spring.datasource.url", () -> "jdbc:sqlite:file:flowaid-test-" + TEST_ID);
    }
    // ...
}
```

## 相关参考

- [ADR-009](../adr/ADR-009-Server三层测试策略.md)
- [Session 28](../sessions/28_Server模块测试覆盖完成_20260517.md)