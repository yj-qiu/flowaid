# Flowaid 会话索引

## 给 AI 的指南

### 如何继续工作

1. **阅读本文档**，了解项目当前状态和会话记录
2. **根据任务需要**，查看对应的会话记录
3. **完成工作后**，在 `sessions/` 目录创建会话记录

### 文档产出规范

每次会话结束后，在 `sessions/` 创建记录文档：

```markdown
# Session XX: {本次主题}

**日期**: YYYY-MM-DD
**主题**: {本次讨论的主题}

---

## 成果摘要

{一段话描述本次成果}

## 详细结论

{具体的设计决策或完成的工作}

## 下一步

{如果任务未完成，后续应该做什么}
```

### 文档命名规范

```
sessions/{序号}_{主题}_{日期}.md
```

---

## 会话记录

| 会话 | 主题 | 日期 |
| --- | --- | --- |
| [01_项目整体设计_20260426.md](01_项目整体设计_20260426.md) | 项目愿景与整体架构设计 | 2026-04-26 |
| [02_Phase1开发计划_20260426.md](02_Phase1开发计划_20260426.md) | Phase 1 核心引擎开发计划 | 2026-04-26 |
| [03_Phase1_Task1完成_20260426.md](03_Phase1_Task1_完成_20260426.md) | Phase 1 核心引擎 - 项目初始化 | 2026-04-26 |
| [04_Phase1_Task2_DSL设计_20260427.md](04_Phase1_Task2_DSL设计_20260427.md) | Phase 1 Task 2 - DSL 语言设计与规范 | 2026-04-27 |
| [05_Phase1_Task2_BNF规范_20260427.md](05_Phase1_Task2_BNF规范_20260427.md) | Phase 1 Task 2 - BNF 语法规范 | 2026-04-27 |
| [06_Phase1_Task2_ANTLR4语法文件_20260428.md](06_Phase1_Task2_ANTLR4语法文件_20260428.md) | Phase 1 Task 2 - ANTLR4 语法文件 | 2026-04-28 |
| [07_Phase1_Task2_语法测试覆盖_20260428.md](07_Phase1_Task2_语法测试覆盖_20260428.md) | Phase 1 Task 2 - DSL 语法测试覆盖 | 2026-04-28 |
| [08_Phase1_Task2_Model设计_20260429.md](08_Phase1_Task2_Model设计_20260429.md) | Phase 1 Task 2 - DSL Model 数据模型设计 | 2026-04-29 |
| [09_Phase1_Task2_Visitor实现_20260430.md](09_Phase1_Task2_Visitor实现_20260430.md) | Phase 1 Task 2 - Visitor 实现与 Parser 封装 | 2026-04-30 |
| [10_Phase1_Task2_测试覆盖_20260501.md](10_Phase1_Task2_测试覆盖_20260501.md) | Phase 1 Task 2 - 测试覆盖与问题修复 | 2026-05-01 |
| [11_Phase1_Task2_Model层重构_20260501.md](11_Phase1_Task2_Model层重构_20260501.md) | Phase 1 Task 2 - Model 层重构与类型消解设计 | 2026-05-01 |
| [12_Phase1_Task2_4Pass设计_20260501.md](12_Phase1_Task2_4Pass设计_20260501.md) | Phase 1 Task 2 - 4-Pass Pipeline 与代码生成 | 2026-05-01 |
| [13_Phase1_Task2_完成_20260502.md](13_Phase1_Task2_完成_20260502.md) | Phase 1 Task 2 - 完成总结与优化 | 2026-05-02 |
| [14_Phase1_Task3_语义校验器_20260503.md](14_Phase1_Task3_语义校验器_20260503.md) | Phase 1 Task 3 - 语义校验器（Validation Pass） | 2026-05-03 |

---

## 项目概述

Flowaid 是一款面向中小型公司的**业务逻辑建模与代码生成工具**。

**核心理念**：清晰大于复用，可读优于简洁

当前处于 **Phase 1: 核心引擎** 开发（即将启动）

详细设计决策见 [01_项目整体设计_20260426.md](01_项目整体设计_20260426.md)

Phase 1 开发计划见 [02_Phase1开发计划_20260426.md](02_Phase1开发计划_20260426.md)
