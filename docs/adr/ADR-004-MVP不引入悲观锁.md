# ADR-004: MVP 不引入悲观锁

**日期**: 2026-05-16
**来源**: [versioning-design.md](../superpowers/specs/2026-05-16-versioning-design.md#53-落盘策略mvp同步落盘)
**已验证**: [FileHead.java](../../flowaid-server/src/main/java/com/flowaid/server/versioning/domain/model/FileHead.java)、[schema.sql](../../flowaid-server/src/main/resources/schema.sql)

**上下文**: Session 23 设计稿中为 FileHead 设计了悲观锁机制（lockHolder + lockExpiresAt），用于元数据操作的并发控制。但在实现阶段（Session 25）需要决定是否引入。

**选项**:
  - A：**MVP 不用悲观锁（选中）** — 去掉 FileHead 的 lockHolder 字段，依赖 filesystem 模块已有的 ResourceLockManager 线程安全锁
  - B：实现悲观锁 — 按 Session 23 设计，FileHead 含 lockHolder/lockExpiresAt，操作前检查锁

**决策**: A — MVP 不引入悲观锁

**理由**:
  1. 无用户认证系统，无法确定"谁可以持有锁"——lockHolder 在没有认证的情况下没有实际意义
  2. filesystem 模块的 `ResourceLockManager` 已提供 exclusiveLock（线程安全锁），保障同一 JVM 内写操作互斥
  3. FileHead 的表结构精简为 4 个字段（path/headVersionId/versionNumber/updatedAt），减少不必要的列

**被否决选项的原因**:
  - B (实现悲观锁)：需要设计用户认证机制才能确定 lockHolder 的授权；lockExpiresAt 的超时策略复杂（更新操作可能很长）；增加了每次写入的锁检测开销；表结构更复杂

**影响**: FileHead 领域模型只有 3 个字段（path, headVersionId, versionNumber），无锁相关字段。file_heads 表不含 lockHolder/lockExpiresAt 列。未来用户认证系统上线时，可按需恢复悲观锁方案。此决策已反映在 Session 23 的过时标记中。
