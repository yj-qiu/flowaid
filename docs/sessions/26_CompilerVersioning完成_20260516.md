# Session 26: Compiler 注入 VersioningAppService + Compilation 聚合根

**日期**: 2026-05-16
**关键决策**: [ADR-006](../adr/ADR-006-Compilation聚合根.md)

---

## 成果摘要

完成两个高优待办：(1) `CoreDslCompiler.compile()` 通过 `VersioningAppService` 读取 DSL 文件内容，替换直接读文件的 TODO；(2) 引入 `Compilation` 聚合根，将状态管理从 infrastructure 层提升到 domain 层。

---

## 详细结论

### 1. 代码恢复（意外发现）

commit `960eca8`（完成Phase2 Task4）在合并 versioning 的 feature 分支时，因该分支基于旧状态，导致 compiler 模块（19 个文件）和 filesystem 模块（25 个文件）被误删。

从 commit `1163e09` 恢复全部丢失文件后 commit `2c86031`。

### 2. Compilation 聚合根

新增 `Compilation`（实体）和 `CompilationStatus`（枚举），状态机：

```
PENDING → COMPILED → PLANNED → GENERATED / FAILED
```

每个 `mark*()` 方法验证前序状态，不匹配抛出 `IllegalStateException`。

### 3. 无状态 CompilerService

接口由携带隐式状态改为纯函数式：

```java
// 旧：隐式状态
CompileResult compile();
GenerationPlanResult plan();
GenerateResult generate();

// 新：纯函数式
Compilation compile(Collection<FileMeta> files, Map<FileMeta, String> fileContents);
Compilation plan(Compilation compilation);
Compilation generate(Compilation compilation);
```

`CoreDslCompiler` 添加 `@Service`，去掉 `FileSystemService` 依赖和全部 4 个隐式状态字段。

### 4. VersioningAppService 注入

`CompilationAppService` 现在注入 `FileSystemService`（扫描目录）+ `VersioningAppService`（读取内容）+ `CompilerService`（编译），完成了 TODO 的替换：

```java
// compileInternal() 核心改动
.forEach(meta -> {
    allFiles.add(meta);
    byte[] content = versioningAppService.readContent(meta.relativePath());
    fileContentsMap.put(meta, new String(content, StandardCharsets.UTF_8));
});
```

---

## 经验教训

1. **feature 分支合并时状态必须最新** — `960eca8` 的 versioning 分支基于旧 master，合并时覆盖了 compiler/filesystem 的全部文件。之后在 feature 分支上改完应切回 master 再合并，或确保 feature 分支已 rebase 到最新 master。
2. **PowerShell 不支持 `&&`** — 需要分号 `;` 或分两步执行。

---

## 产生的待办

| 待办 | 模块 | 优先级 |
|------|------|--------|
| plan 路径解析（`resolveGenerationPath()` 返回空字符串） | compiler | 低 |
| 三路合并算法 | versioning | 中 |
| 悲观锁（lockHolder，依赖用户认证系统） | versioning | 低 |
| CLI 框架（Phase 2 Task 5） | cli | 中 |

---

## 交叉引用

- ADR: [ADR-006](./docs/adr/ADR-006-Compilation聚合根.md)
- 设计文档: [spec](./docs/superpowers/specs/2026-05-16-compiler-versioning-design.md)
- 知识库: [DDD架构约定](../knowledge/DDD架构约定.md)
