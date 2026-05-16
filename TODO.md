# 跨 Session 待办追踪

## 按模块分组

### compiler
| 待办 | 来源 | 优先级 | 状态 |
|------|------|--------|------|
| Compiler 注入 VersioningAppService 替换直接读文件 | Session 23/25 | **高** | ⏳ |
| Compiler 引入 Compilation 聚合根 | Session 23/25 | 中 | ⏳ |

### versioning
| 待办 | 来源 | 优先级 | 状态 |
|------|------|--------|------|
| 三路合并算法 | Session 23/25 | 中 | ⏳ |
| 悲观锁（lockHolder，依赖用户认证系统） | Session 23/25 | 低 | ⏳ |

### cli
| 待办 | 来源 | 优先级 | 状态 |
|------|------|--------|------|
| CLI 框架（Phase 2 Task 5） | Session 20/25 | 中 | ✅ |
| Client 层（REST API 封装，Phase 3+） | Session 27 | 低 | ⏳ |

### ui
| 待办 | 来源 | 优先级 | 状态 |
|------|------|--------|------|
| Web 端（文件目录 + 编辑器，Phase 3） | Session 02/25 | 低 | ⏳ |
| 图形化建模 + 三端实现（Phase 4） | Session 02 | 低 | ⏳ |

### auth
| 待办 | 来源 | 优先级 | 状态 |
|------|------|--------|------|
| 用户认证系统 | Session 23/25 | 低 | ⏳ |

### ai
| 待办 | 来源 | 优先级 | 状态 |
|------|------|--------|------|
| AI 能力嵌入（Phase 5） | Session 02 | 低 | ⏳ |

## 按优先级

### 高
| 待办 | 模块 | 来源 |
|------|------|------|
| Compiler 注入 VersioningAppService | compiler | 23/25 |

### 中
| 待办 | 模块 | 来源 |
|------|------|------|
| Compiler 引入 Compilation 聚合根 | compiler | 23/25 |
| 三路合并算法 | versioning | 23/25 |

### 低
| 待办 | 模块 | 来源 |
|------|------|------|
| Client 层（REST API 封装） | cli | 27 |
| 悲观锁 | versioning | 23/25 |
| Web 端 | ui | 02/25 |
| 用户认证系统 | auth | 23/25 |
| 图形化建模 + 三端实现 | ui | 02 |
| AI 能力嵌入 | ai | 02 |
