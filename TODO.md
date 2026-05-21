# 跨 Session 待办追踪

## 按模块分组

### compiler
| 待办 | 来源 | 优先级 | 状态 |
|------|------|--------|------|
| plan 路径解析（`resolveGenerationPath()` 返回空字符串） | Session 26 | 低 | ⏳ |

### server
| 待办 | 来源 | 优先级 | 状态 |
|------|------|--------|------|
| 启动初始化逻辑实现（扫描 .flowaid/ 建立 Resource 元数据和初始版本） | Session 33 | 高 | ⏳ |
| `.head` 文件格式和同步策略 | Session 33 | 中 | ⏳ |
| 外部修改检测和 merge 策略 | Session 33 | 中 | ⏳ |
| 大目录异步初始化 | Session 33 | 低 | ⏳ |
| 失败策略（skip vs abort） | Session 33 | 低 | ⏳ |
| 用户直接在 IDE 修改文件时是否保留修改 | Session 33 | 低 | ⏳ |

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
| 图形化建模前端完善（节点拖拽、编辑） | Session 35 | 中 | ⏳ |
| 提取视图Composables | 手动添加 | 中 | ⏳ |
| Web Interface Guidelines 合规检查 | Session 29 | 低 | ⏳ |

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
| 启动初始化逻辑实现 | server | 33 |

### 中
| 待办 | 模块 | 来源 |
|------|------|------|
| 三路合并算法 | versioning | 23/25 |
| `.head` 文件格式和同步策略 | server | 33 |
| 外部修改检测和 merge 策略 | server | 33 |
| LSP 支持 | ui | 32 |
| 提取视图Composables | ui | 手动添加 |
| 图形化建模前端完善（节点拖拽、编辑） | ui | 35 |

### 低
| 待办 | 模块 | 来源 |
|------|------|------|
| Client 层（REST API 封装） | cli | 27 |
| 悲观锁 | versioning | 23/25 |
| plan 路径解析 | compiler | 26 |
| 大目录异步初始化 | server | 33 |
| 失败策略 | server | 33 |
| 用户直接在 IDE 修改文件时是否保留修改 | server | 33 |
| ThemeManager 重构 | ui | 32 |
| 自建扩展 API | ui | 32 |
| 模块图跨模块联合展示 | ui | 35 |
| 用户认证系统 | auth | 23/25 |
| AI 能力嵌入 | ai | 02 |
| Web Interface Guidelines 合规检查 | ui | 29 |
