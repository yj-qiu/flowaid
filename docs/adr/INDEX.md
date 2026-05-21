# 架构决策记录（ADR）索引

## 关于 ADR

架构决策记录（Architecture Decision Record）用于记录项目中**有选项对比的关键设计决策**，回答"为什么选 A 不选 B"。

每条 ADR 对应一个具体的决策点，包含上下文、选项、决策理由和被否决选项的原因。

## ADR 列表

| 编号 | 决策 | 来源 | 日期 |
|------|------|------|------|
| [ADR-001](./ADR-001-守卫代理模式.md) | Versioning 采用守卫代理模式 | Session 25 | 2026-05-16 |
| [ADR-002](./ADR-002-BLOB文件内容字段类型.md) | 文件版本内容使用 BLOB | Session 25 | 2026-05-16 |
| [ADR-003](./ADR-003-MyBatis-Plus选型.md) | Versioning 持久化使用 MyBatis-Plus | Session 25 | 2026-05-16 |
| [ADR-004](./ADR-004-MVP不引入悲观锁.md) | MVP 不引入悲观锁 | Session 23/25 | 2026-05-16 |
| [ADR-005](./ADR-005-4Pass-Pipeline.md) | DSL 编译采用 4-Pass Pipeline | Session 12 | 2026-04-29 |
| [ADR-006](./ADR-006-CLI分层架构.md) | CLI 采用 Manager + Client 两层架构 | Session 27 | 2026-05-16 |
| [ADR-007](./ADR-007-三层配置体系.md) | CLI/Server 三层配置体系 | Session 27 | 2026-05-16 |
| [ADR-008](./ADR-008-Compilation聚合根状态机.md) | Compiler 引入 Compilation 聚合根状态机 | Session 26 | 2026-05-16 |
| [ADR-009](./ADR-009-Server三层测试策略.md) | Server 模块三层测试策略 | Session 28 | 2026-05-17 |
| [ADR-011](./ADR-011-编辑器悬浮卡片布局.md) | 编辑器悬浮卡片布局 | Session 29 | 2026-05-17 |
| [ADR-012](./ADR-012-PROVIDED模板生成策略.md) | PROVIDED 模板仅在 common 模块生成一次 | Session 30 | 2026-05-18 |
| [ADR-013](./ADR-013-CallReference两段式自动提升.md) | CallReference 两段式引用自动提升为三段式 | Session 30 | 2026-05-18 |
| [ADR-014](./ADR-014-CodeMirror6编辑器选型.md) | CodeMirror 6 编辑器选型 | Session 32 | 2026-05-19 |
| [ADR-015](./ADR-015-工程文件与服务器实例分离模型.md) | 工程文件与服务器实例分离模型 | Session 33 | 2026-05-20 |
| [ADR-016](./ADR-016-Graph作为Compilation聚合根衍生视图.md) | Graph 作为 Compilation 聚合根衍生视图 | Session 35 | 2026-05-21 |

## 按模块分类

### CLI
| 编号 | 决策 |
|------|------|
| ADR-006 | Manager + Client 两层架构 |
| ADR-007 | 三层配置体系 |

### Server
| 编号 | 决策 |
|------|------|
| ADR-015 | 工程文件与服务器实例分离模型 |

### Versioning
| 编号 | 决策 |
|------|------|
| ADR-001 | 守卫代理模式 |
| ADR-002 | BLOB 字段类型 |
| ADR-003 | MyBatis-Plus 选型 |
| ADR-004 | MVP 不用悲观锁 |

### Compiler
| 编号 | 决策 |
|------|------|
| ADR-008 | Compilation 聚合根状态机 |
| ADR-016 | Graph 作为 Compilation 聚合根衍生视图 |

### 测试
| 编号 | 决策 |
|------|------|
| ADR-009 | 三层测试策略 |

### Web UI
| 编号 | 决策 |
|------|------|
| ADR-010 | Web 主题系统 |
| ADR-011 | 编辑器悬浮卡片布局 |
| ADR-014 | CodeMirror 6 编辑器选型 |

### DSL / Core
| 编号 | 决策 |
|------|------|
| ADR-005 | 4-Pass Pipeline |
