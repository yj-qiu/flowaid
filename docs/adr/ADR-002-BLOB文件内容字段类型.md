# ADR-002: 文件版本内容使用 BLOB 而非 TEXT

**日期**: 2026-05-16
**来源**: [versioning-design.md](../superpowers/specs/2026-05-16-versioning-design.md#10-数据库表结构)
**已验证**: [schema.sql](../../flowaid-server/src/main/resources/schema.sql)

**上下文**: file_versions 表需要存储 DSL 文件内容。DSL 是 UTF-8 文本格式，但 Java 领域模型的 FileVersion 用 `byte[] content` 统一处理内容。

**选项**:
  - A：**BLOB（选中）** — SQLite BLOB 类型，Java `byte[]`，MyBatis-Plus 默认映射零配置
  - B：TEXT — SQLite TEXT 类型，Java `String`，需额外的字符集处理

**决策**: BLOB

**理由**:
  1. MyBatis-Plus 对 `byte[]` → BLOB 的映射是零配置内置行为，无需 TypeHandler
  2. 领域模型统一用 `byte[]` 处理内容，不区分文本/二进制，为未来支持非文本文件（如图片、配置文件）预留可能性
  3. 减少一层抽象（不必在领域层判断"内容是文本还是二进制"）

**被否决选项的原因**:
  - B (TEXT)：需显式声明字符编码（UTF-8），MyBatis-Plus 需要额外的 TypeHandler 或配置，未来如果要存储非文本文件需要重构字段类型

**影响**: 所有内容操作在领域层统一为 `byte[]`，应用层/接口层负责 Base64 编解码（REST API 传输时）。
