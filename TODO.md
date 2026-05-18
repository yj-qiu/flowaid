# 跨 Session 待办追踪

## 按模块分组

### compiler
| 待办 | 来源 | 优先级 | 状态 |
|------|------|--------|------|
| 重构 core 模块的 ProvidedAdapter 和模板 | Session 30 | 高 | ⏳ |
| 端到端编译测试 | Session 30 | 高 | ⏳ 进行中：发现大量 Reference 未解析，需排查 LinkingPass |
| plan 路径解析（`resolveGenerationPath()` 返回空字符串） | Session 26 | 低 | ⏳ |
| CallReference 两段式提升 module 字段（修复 NPE） | Session 30 | 高 | ✅ |
| UnresolvedReferenceValidator 递归校验所有 Reference | Session 30 | 高 | ✅ |
| ProvidedAdapterTest 推倒重写 | Session 30 | 高 | ✅ |
| FreeMarkerCodeGeneratorE2ETest 新建 | Session 30 | 高 | ✅ |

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
| 重构 core 模块的 ProvidedAdapter 和模板 | compiler | 30 |
| 端到端编译测试 + Reference 未解析排查 | compiler | 30 |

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
