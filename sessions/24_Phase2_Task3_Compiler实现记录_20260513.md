# Session 24: Phase 2 Task 3 Compiler 实现记录

**日期**: 2026-05-13
**主题**: Phase 2 Task 3 Compiler 模块实现总结

---

## 成果摘要

完成了 flowaid-server 的 Compiler 模块（DDD 架构），封装 flowaid-core 的 DSL 解析和代码生成能力，暴露 REST API 供前端调用。

---

## 模块结构

```
compiler/
├── domain/
│   ├── model/
│   │   ├── CompileResult.java         # 编译结果（success, moduleNames, diagnostics）
│   │   ├── GenerateResult.java        # 生成结果（success, files, diagnostics）
│   │   ├── GeneratedFile.java         # 生成文件（fileId, fileName, moduleName, type, content, relativePath）
│   │   ├── DiagnosticInfo.java        # 诊断信息（level, message, source, line, column）
│   │   └── GenerationPlanResult.java   # 生成计划（success, tasks, diagnostics）
│   └── service/
│       ├── CompilerService.java        # 领域服务接口（compile, plan, generate）
│       └── CodeGeneratorFactory.java  # 代码生成器工厂接口
├── application/
│   └── service/
│       └── CompilationAppService.java # 应用服务（编排流程，扫描文件，配置读取）
├── infrastructure/
│   ├── CompilerConfig.java             # 配置（basePackage, templatePath）
│   ├── CompilerConfiguration.java      # Spring 配置（模板加载，Bean 注册）
│   ├── CoreDslCompiler.java            # 核心实现（调用 FlowaidDslProcessor + CodeGenerator）
│   └── FreeMarkerCodeGeneratorFactory.java  # FreeMarker 代码生成器工厂
└── interfaces/
    └── controller/
        └── CompilerController.java      # REST API（compile, plan, generate, compile-and-generate）
```

---

## REST API

| 端点 | 方法 | 说明 |
|------|------|------|
| `/compiler/compile` | POST | 扫描 modules/ 目录，编译所有 DSL 文件 |
| `/compiler/plan` | POST | 编译 + 查看生成计划（不实际生成） |
| `/compiler/generate` | POST | 基于上次编译结果生成代码 |
| `/compiler/compile-and-generate` | POST | 一次性完成编译和生成 |

所有 API **无请求体**，完全由配置驱动。

---

## 配置项（application.yaml）

```yaml
flowaid:
  filesystem:
    root-path: ...
  compiler:
    base-package: com.example       # 代码生成根包名
    template-path: templates        # 模板目录，相对于 classpath
```

---

## 关键设计决策

### 1. 扫描流程

`CompilationAppService` 在 `compile()` 时：
1. 扫描 `modules/` 下所有 `.fld` 和 `.module` 文件
2. 按路径 `modules/{moduleName}/...` 确定模块名
3. 构建 `List<FileMeta>` 和 `Map<FileMeta, String>` 传给 core

**参考了 `ResolverTest.scanTestFiles()` 的标准写法**：
- `FileMeta(moduleName, fileName, relativePath)`
- `Map<FileMeta, String>` 用 FileMeta 对象做 key（而非 String path）

### 2. 模板加载

从 `flowaid-core-engine` 的 classpath 加载（`/templates/*.ftl`），路径通过 `template-path` 配置。

### 3. CodeGenerator 缓存

`CoreDslCompiler` 内部缓存 `CodeGenerator`，同一 `basePackage` 只创建一次：
- `compile()` 成功后缓存生效
- `compile()` 失败或 context 为空时清空缓存

### 4. 依赖注入

```
CompilerConfiguration
  ├── templateProvider() → FreeMarkerTemplateProvider
  ├── codeGeneratorFactory(templateProvider) → FreeMarkerCodeGeneratorFactory
  └── compilerService(codeGeneratorFactory) → CoreDslCompiler
```

`CoreDslCompiler` 只依赖 `CodeGeneratorFactory` 接口，不直接依赖 `FreeMarkerCodeGenerator`。

### 5. Spring Modulith 模块边界

在 `filesystem` 模块添加了 `package-info.java`，暴露 `application.service` 包供其他模块使用：

```java
@org.springframework.modulith.ApplicationModule(
    exposePackages = "com.flowaid.server.filesystem.application.service"
)
package com.flowaid.server.filesystem;
```

---

## 已知问题 / 待修复

1. **模板 FreeMarker 语法错误**：`serviceImpl.ftl` 存在未闭合的 `#list` 标签，已修复

2. **模板加载位置**：当前从 classpath 加载模板（flowaid-core-engine JAR 内部），需确认用户已将模板复制到 `flowaid-server/src/main/resources/templates/`

3. **编译错误诊断**：如果 `CompilationException.getDiagnostics()` 为空，无法给出详细错误信息

4. **扫描逻辑**：需确保和 `ResolverTest.scanTestFiles()` 完全一致（包括 `.module` 文件）

---

## 下一步

1. 手动重写编译链路，对齐 ResolverTest 的标准用法
2. Task 4：Versioning 模块（版本冲突检测）
3. 补充错误场景的单元测试
