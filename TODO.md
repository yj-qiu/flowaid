# 跨 Session 待办追踪

## 按模块分组

### compiler
| 待办 | 来源 | 优先级 | 状态 |
|------|------|--------|------|
| plan 路径解析（`resolveGenerationPath()` 返回空字符串） | Session 26 | 低 | ⏳ |

### versioning
| 待办 | 来源 | 优先级 | 状态 |
|------|------|--------|------|
| 三路合并算法 | Session 23/25 | 中 | ⏳ |
| 悲观锁（lockHolder，依赖用户认证系统） | Session 23/25 | 低 | ⏳ |

### cli
| 待办 | 来源 | 优先级 | 状态 |
|------|------|--------|------|
| Client 层（REST API 封装，Phase 3+） | Session 27 | 低 | ⏳ |

### ui (Web)
| 待办 | 来源 | 优先级 | 状态 |
|------|------|--------|------|
| LSP 支持（Language Server Protocol） | Session 32 | 中 | ⏳ |
| ThemeManager 重构为观察者模式 | Session 32 | 低 | ⏳ |
| 自建扩展 API（参考 VSCode 风格） | Session 32 | 低 | ⏳ |
| 图形化建模 + 三端实现（Phase 4） | Session 02 | 低 | ⏳ |
| 提取视图Composables | 手动添加 | 中 | ⏳ |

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

### 中
| 待办 | 模块 | 来源 |
|------|------|------|
| 三路合并算法 | versioning | 23/25 |
| LSP 支持 | ui | 32 |
| 提取视图Composables | ui | 手动添加 |

### 低
| 待办 | 模块 | 来源 |
|------|------|------|
| Client 层（REST API 封装） | cli | 27 |
| 悲观锁 | versioning | 23/25 |
| plan 路径解析 | compiler | 26 |
| ThemeManager 重构 | ui | 32 |
| 自建扩展 API | ui | 32 |
| 用户认证系统 | auth | 23/25 |
| 图形化建模 + 三端实现 | ui | 02 |
| AI 能力嵌入 | ai | 02 |
