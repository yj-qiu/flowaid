# Session 18: Phase 1 Task 3 - CodeGenerator 接口设计

**日期**: 2026-05-09
**主题**: Phase 1 Task 3 - CodeGenerator 接口与 GenerationPlan 设计

***

## 成果摘要

完成了 CodeGenerator 接口设计，建立了"后端生成内容、宿主负责路径和 IO"的清晰职责划分。GenerationPlan 采用扁平化工单结构天然支持并行执行。

***

## 详细结论

### 1. CodeGenerator 接口

```java
public interface CodeGenerator {
    GenerationPlan plan();
    byte[] generate(String fileId);
}
```

**职责划分**：
- **后端（CodeGenerator）**：负责生成内容，不关心路径和 IO
- **宿主**：负责路径映射、并行 IO、文件写入

### 2. GenerationPlan 结构

```java
public record GenerationPlan(
    List<FileTask> tasks
) {
    public record FileTask(
        String fileId,       // 唯一标识，用于调用 generate(fileId)
        String fileName,     // 建议文件名，如 "OrderServiceImpl.java"
        String moduleName,   // 模块名，如 "order"
        FileType type        // 语义标签
    ) {}

    public enum FileType {
        ENTITY,
        MAPPER_JAVA,
        MAPPER_XML,
        SERVICE_INTERFACE,
        SERVICE_IMPLEMENTATION,
        CONTROLLER,
        ENUM,
        DTO_REQUEST,
        DTO_RESPONSE,
        UTIL
    }
}
```

### 3. 运作流程

```
宿主调用
    │
    ▼
plan() ──→ GenerationPlan (扁平任务列表)
    │         ├── fileId, fileName, moduleName, type
    │         ├── fileId, fileName, moduleName, type
    │         └── ...
    │
    ▼
generate(fileId) × N (并行)
    │
    ├── AdapterRegistry.get(EntityAdapter.class) ──→ 单例
    ├── adapter.adapt(moduleName, entity) ──→ 新 Record
    ├── TemplateProvider.get(template) ──→ 模板
    └── renderer.render(record, template) ──→ byte[]
```

### 4. 宿主使用示例

```java
CodeGenerator generator = new FreeMakerCodeGenerator(moduleContext, provider, config);
GenerationPlan plan = generator.plan();

// 并行生成所有文件
plan.tasks().parallelStream().forEach(task -> {
    byte[] content = generator.generate(task.fileId());
    Path path = resolvePath(task.moduleName(), task.type(), task.fileName());
    Files.write(path, content);
});

// 或按类型分组
plan.groupByType().forEach((type, tasks) -> {
    // 按类型处理
});

// 或按模块分组
plan.groupByModule().forEach((module, tasks) -> {
    // 按模块处理
});
```

### 5. 设计亮点

| 方面 | 设计 | 效果 |
|------|------|------|
| **解耦** | 后端只生成内容，宿主负责路径和 IO | 职责清晰，互不依赖 |
| **轻量** | GenerationPlan 是扁平的 List<基础类型> | 易于序列化，可存入数据库 |
| **并行** | FileTask 之间无依赖，可并行执行 | 榨干硬件性能 |
| **复用** | AdapterRegistry 单例缓存 | 节省内存，保证线程安全 |
| **幂等** | `adapt()` 是纯函数 | 并行执行无副作用 |

### 6. Adapter 线程安全性

- **AdapterRegistry**：使用 `ConcurrentHashMap` 缓存实例，线程安全
- **Adapter 实例**：无可变状态，每次 `adapt()` 生成新 Record
- **并行保证**：同一类型的 adapter 只有首次调用时创建，之后复用

### 7. 新增文件

| 文件 | 说明 |
|------|------|
| `CodeGenerator.java` | 接口定义 |
| `FreeMakerCodeGenerator.java` | FreeMarker 实现（待完成） |
| `GenerationPlan.java` | 生成计划（含 FileTask、FileType、groupBy 方法） |

***

## 下一步

1. 实现 FreeMakerCodeGenerator
2. 完成 TemplateProvider 和 TemplateRenderer 的集成
3. 端到端测试

***

## 更新日志

| 日期 | 更新内容 |
|------|---------|
| 2026-05-09 | 初始版本：CodeGenerator 接口设计、GenerationPlan 结构 |
