# Versioning 模块

**定义**: Versioning 是 flowaid-server 中所有文件内容读写的唯一守卫层，负责版本链管理、冲突检测和内容缓存。

**适用范围**: 任何需要读写 DSL 文件的模块（compiler、将来 Web Controller 等）都应通过 VersioningAppService，不直接访问 filesystem 的内容 IO。

---

## 架构

```
Compiler / Controller / 其他模块
           │
           ▼
┌──────────────────────────┐
│   VersioningAppService   │  ← 应用服务入口
└────────────┬─────────────┘
             │
┌────────────▼─────────────┐
│  CoreVersionGuardService │  ← 领域服务实现：版本检测 + 缓存 + 落盘
│  ┌────────────────────┐  │
│  │ VersionCacheManager│  │  ← LRU 缓存（1024 条目）
│  └────────────────────┘  │
│  ┌────────────────────┐  │
│  │ FileHead (聚合根)   │  │  ← 版本链
│  │ FileVersion (实体)  │  │
│  └────────────────────┘  │
└────────────┬─────────────┘
             │ 物理 IO
┌────────────▼─────────────┐
│   Filesystem Module      │  ← 物理文件 IO + 资源锁（ResourceLockManager）
└──────────────────────────┘
```

---

## 核心流程

### 读流程

```
read(path)
  ├─ 1. 查 VersionCacheManager 缓存
  ├─ 2. 命中 → 直接返回
  ├─ 3. 未命中 → filesystem 读取物理文件
  ├─ 4. 确保 FileHead 存在
  └─ 5. 写回缓存，返回内容
```

### 写流程

```
write(path, content, baseVersionId)
  ├─ 1. FileHead.createVersion()  ← 校验 baseVersionId == headVersionId
  ├─ 2. FileHead.advanceHead()    ← 推进版本指针
  ├─ 3. 事务写入：file_heads UPDATE + file_versions INSERT
  ├─ 4. VersionCacheManager.put() ← 更新缓存
  └─ 5. filesystem.write()        ← 物理落盘（ResourceLockManager 保障线程安全）
```

---

## 数据库表

```sql
-- 文件头（版本指针）
CREATE TABLE file_heads (
    path             TEXT    PRIMARY KEY,
    head_version_id  TEXT    NOT NULL,
    version_number   INTEGER NOT NULL,
    updated_at       INTEGER NOT NULL
);

-- 版本记录
CREATE TABLE file_versions (
    id              TEXT    PRIMARY KEY,
    path            TEXT    NOT NULL,
    version_number  INTEGER NOT NULL,
    parent_id       TEXT,
    content         BLOB,           -- 全量存储（MVP），后续改为 diff
    content_hash    TEXT    NOT NULL,
    is_snapshot     INTEGER DEFAULT 1,
    created_at      INTEGER NOT NULL,
    UNIQUE(path, version_number)
);
```

---

## REST API

| 方法 | 路径 | 说明 | 响应头 |
|------|------|------|--------|
| GET | `/versioning/files/{*path}/content` | 读取文件内容 | `X-Version-Id` |
| POST | `/versioning/files/{*path}/content` | 写入文件内容（Base64） | — |
| GET | `/versioning/files/{*path}/versions` | 版本历史（分页） | — |

写入请求体：`{ "content": "<base64>", "baseVersionId": "..." }`

---

## 关键设计决策

| 决策 | 内容 |
|------|------|
| 架构模式 | 守卫代理模式 — 所有读写必须经过 versioning |
| ORM | MyBatis-Plus 3.5.16 |
| 内容字段 | BLOB（byte[] 统一处理，零配置） |
| 锁策略 | MVP 不用悲观锁，依赖 filesystem 的 ResourceLockManager |
| 存储策略 | MVP 全量存储，未来引入 java-diff-utils unified diff |
| 缓存策略 | LRU 1024 条目，写入时同步更新 |

## 职责边界

| 模块 | 管的 | 不管的 |
|------|------|--------|
| Versioning | 文件内容读写、版本链、冲突检测、缓存 | 文件创建/删除/重命名、目录管理 |
| Filesystem | 文件元数据、物理文件 IO、锁 | 文件内容版本管理 |
| Compiler | DSL 编译、代码生成 | 不再直接访问文件内容 |

**相关参考**: [ADR-001](../adr/ADR-001-守卫代理模式.md), [ADR-002](../adr/ADR-002-BLOB文件内容字段类型.md), [ADR-003](../adr/ADR-003-MyBatis-Plus选型.md), [ADR-004](../adr/ADR-004-MVP不引入悲观锁.md), [Session 25](../sessions/25_Phase2_Task4_完成_20260516.md)
