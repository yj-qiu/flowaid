# ADR-003: Versioning 持久化使用 MyBatis-Plus

**日期**: 2026-05-16
**来源**: [versioning-design.md](../superpowers/specs/2026-05-16-versioning-design.md#5-基础设施层)
**已验证**: [pom.xml](../../flowaid-server/pom.xml)

**上下文**: Versioning 模块需要选择 ORM 框架操作 SQLite 数据库（file_heads/file_versions 表），flowaid-server 现有代码已使用 MyBatis-Plus。

**选项**:
  - A：**MyBatis-Plus（选中）** — 与 flowaid-server 现有代码一致的 ORM，`BaseMapper<T>` 提供内置 CRUD
  - B：Spring JDBC Template + 简单封装 — Session 23 设计稿中的方案，手写 SQL + RowMapper

**决策**: A — MyBatis-Plus 3.5.16

**理由**:
  1. 与 flowaid-server 现有代码一致（已有 mybatis-plus-spring-boot3-starter 依赖），避免引入额外的抽象层
  2. `BaseMapper<T>` 提供内置 CRUD，减少手写 SQL 样板代码
  3. MyBatis-Plus `byte[]` → BLOB 零配置映射（参见 ADR-002）
  4. `@TableName`、`@TableId` 等注解与 DDD 基础设施层的 ORM 实体隔离模式自然配合

**被否决选项的原因**:
  - B (Spring JDBC Template)：需要手写所有 SQL 语句和 RowMapper，增加了 repository 实现类的样板代码量；与现有代码库不一致，引入新的维护负担

**影响**: 项目统一使用 MyBatis-Plus。pom.xml 已包含 `mybatis-plus-spring-boot3-starter:3.5.16` 和 `sqlite-jdbc`。基础设施层的 Mapper 文件继承 `BaseMapper`，实体类使用 `@TableName`/`@TableId` 注解。
