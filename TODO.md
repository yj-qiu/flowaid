# 跨 Session 待办追踪

## 按模块分组

### compiler
| 待办 | 来源 | 优先级 | 状态 |
|------|------|--------|------|
| plan 路径解析（`resolveGenerationPath()` 返回空字符串） | Session 26 | 低 | ⏳ |
| 重构 core 模块的 ProvidedAdapter 和模板 | Session 29 | 高 | ⏳ |
| 端到端编译测试（等待 core 模块修改完成） | Session 29 | 高 | ⏳ |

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
| ✅ 主题系统（暗色/亮色/跟随系统） | Session 29 | 高 | ✅ |
| ✅ 菜单栏（Jupyter Lab 风格） | Session 29 | 高 | ✅ |
| ✅ 多 Tab 编辑器 | Session 29 | 高 | ✅ |
| ✅ Card-on-Desk 布局 | Session 29 | 高 | ✅ |
| ✅ 行号 | Session 29 | 高 | ✅ |
| ✅ CLI --debug 选项 | Session 29 | 高 | ✅ |
| CodeMirror 6 集成替代 textarea | Session 29 | 中 | ⏳ |
| 文件树 + 编辑器端到端 CRUD 测试 | Session 29 | 低 | ⏳ |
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
| 重构 core 模块的 ProvidedAdapter 和模板 | compiler | 29 |
| 端到端编译测试 | compiler | 29 |

### 中
| 待办 | 模块 | 来源 |
|------|------|------|
| 三路合并算法 | versioning | 23/25 |
| CodeMirror 6 集成 | ui | 29 |
| Web Interface Guidelines 合规检查 | ui | 29 |

### 低
| 待办 | 模块 | 来源 |
|------|------|------|
| Client 层（REST API 封装） | cli | 27 |
| 悲观锁 | versioning | 23/25 |
| plan 路径解析 | compiler | 26 |
| 文件树 + 编辑器端到端 CRUD 测试 | ui | 29 |
| 用户认证系统 | auth | 23/25 |
| 图形化建模 + 三端实现 | ui | 02 |
| AI 能力嵌入 | ai | 02 |
