# Flowaid 会话索引

## 给 AI 的指南

### 如何继续工作

1. **阅读本文档**，了解项目当前状态和会话记录
2. **根据任务需要**，查看对应的会话记录
3. **完成工作后**，在 `docs/sessions/` 目录创建会话记录

### 文档产出规范

每次会话结束后，在 `docs/sessions/` 创建记录文档：

```markdown
# Session XX: {本次主题}

**日期**: YYYY-MM-DD
**关键决策**: [ADR-XXX, ADR-YYY]
**阶段**: {阶段/任务编号}

---

## 成果摘要

{一段话描述本次成果}

## 详细结论

{完成的工作、关键代码片段、实现细节}

## 经验教训

{工作流问题、工具链体验、踩坑记录等非代码知识}

## 产生的待办

| 待办 | 模块 | 优先级 |
|------|------|--------|

## 交叉引用

- ADR: [ADR-XXX](./docs/adr/ADR-XXX-xxx.md)
- 设计文档: [spec 文件名](./docs/superpowers/specs/xxx.md)
```

### 文档命名规范

```
docs/sessions/{序号}_{主题}_{日期}.md
```

---

## 按类型分类

### design（设计决策、方案对比）
| 会话 | 主题 | 日期 |
| --- | --- | --- |
| [04_Phase1_Task2_DSL设计_20260427.md](./04_Phase1_Task2_DSL设计_20260427.md) | DSL 语言设计与规范 | 2026-04-27 |
| [05_Phase1_Task2_BNF规范_20260427.md](./05_Phase1_Task2_BNF规范_20260427.md) | BNF 语法规范 | 2026-04-27 |
| [06_Phase1_Task2_ANTLR4语法文件_20260428.md](./06_Phase1_Task2_ANTLR4语法文件_20260428.md) | ANTLR4 语法文件 | 2026-04-28 |
| [08_Phase1_Task2_Model设计_20260429.md](./08_Phase1_Task2_Model设计_20260429.md) | DSL Model 数据模型设计 | 2026-04-29 |
| [11_Phase1_Task2_Model层重构_20260501.md](./11_Phase1_Task2_Model层重构_20260501.md) | Model 层重构与类型消解设计 | 2026-05-01 |
| [12_Phase1_Task2_4Pass设计_20260501.md](./12_Phase1_Task2_4Pass设计_20260501.md) | 4-Pass Pipeline 与代码生成 | 2026-05-01 |
| [23_Phase2_Task3_版本冲突设计_20260512.md](./23_Phase2_Task3_版本冲突设计_20260512.md) | 版本冲突与 Compiler 设计 | 2026-05-12 |

### plan（任务分解、里程碑）
| 会话 | 主题 | 日期 |
| --- | --- | --- |
| [01_项目整体设计_20260426.md](./01_项目整体设计_20260426.md) | 项目愿景与整体架构设计 | 2026-04-26 |
| [02_Phase1_开发计划_20260426.md](./02_Phase1_开发计划_20260426.md) | Phase 1 核心引擎开发计划 | 2026-04-26 |
| [20_Phase2_开发计划_20260509.md](./20_Phase2_开发计划_20260509.md) | Phase 2 Server 服务开发计划 | 2026-05-09 |

### implement（实现细节、模块结构）
| 会话 | 主题 | 日期 |
| --- | --- | --- |
| [03_Phase1_Task1_完成_20260426.md](./03_Phase1_Task1_完成_20260426.md) | Phase 1 Task 1 - 项目初始化 | 2026-04-26 |
| [07_Phase1_Task2_语法测试覆盖_20260428.md](./07_Phase1_Task2_语法测试覆盖_20260428.md) | Phase 1 Task 2 - DSL 语法测试覆盖 | 2026-04-28 |
| [09_Phase1_Task2_Visitor实现_20260430.md](./09_Phase1_Task2_Visitor实现_20260430.md) | Visitor 实现与 Parser 封装 | 2026-04-30 |
| [10_Phase1_Task2_测试覆盖_20260501.md](./10_Phase1_Task2_测试覆盖_20260501.md) | Phase 1 Task 2 - 测试覆盖与问题修复 | 2026-05-01 |
| [13_Phase1_Task2_完成_20260502.md](./13_Phase1_Task2_完成_20260502.md) | Phase 1 Task 2 - DSL 解析器完成 | 2026-05-02 |
| [14_Phase1_Task3_语义校验器_20260503.md](./14_Phase1_Task3_语义校验器_20260503.md) | Phase 1 Task 3 - 语义校验器 | 2026-05-03 |
| [15_Phase1_Task3_跑通generator核心流程_20260505.md](./15_Phase1_Task3_跑通generator核心流程_20260505.md) | Phase 1 Task 3 - 跑通 Generator 核心流程 | 2026-05-05 |
| [16_Phase1_Task3_模板与模板数据规约_20260507.md](./16_Phase1_Task3_模板与模板数据规约_20260507.md) | Phase 1 Task 3 - 模板与模板数据规约 | 2026-05-07 |
| [17_Phase1_Task3_Engine适配器开发_20260508.md](./17_Phase1_Task3_Engine适配器开发_20260508.md) | Phase 1 Task 3 - Engine 适配器开发 | 2026-05-08 |
| [18_Phase1_Task3_CodeGenerator设计_20260509.md](./18_Phase1_Task3_CodeGenerator设计_20260509.md) | Phase 1 Task 3 - CodeGenerator 接口设计 | 2026-05-09 |
| [19_Phase1_Task3_完成_20260509.md](./19_Phase1_Task3_完成_20260509.md) | Phase 1 Task 3 - Engine 模块完成总结 | 2026-05-09 |
| [21_Phase2_Task1_完成_20260510.md](./21_Phase2_Task1_完成_20260510.md) | Phase 2 Task 1 - 项目初始化完成 | 2026-05-10 |
| [22_Phase2_Task2_完成_20260511.md](./22_Phase2_Task2_完成_20260511.md) | Phase 2 Task 2 - 文件管理层完成 | 2026-05-11 |
| [24_Phase2_Task3_完成_20260516.md](./24_Phase2_Task3_完成_20260516.md) | Phase 2 Task 3 - Server Compiler 模块完成 | 2026-05-16 |
| [25_Phase2_Task4_完成_20260516.md](./25_Phase2_Task4_完成_20260516.md) | Phase 2 Task 4 - Versioning 模块实现 | 2026-05-16 |
| [28_Server模块测试覆盖完成_20260517.md](./28_Server模块测试覆盖完成_20260517.md) | 恢复误删文件 + Resource.id 类型修复 | 2026-05-17 |
| [29_B_Phase3_Web端主题系统与编辑器重构_20260517.md](./Session-029-B-Phase3-Web端主题系统与编辑器重构.md) | Web 端主题系统与编辑器悬浮卡片重构 | 2026-05-17 |
| [30_Core模块ProvidedAdapter与Reference解析修复_20260518.md](./30_Core模块ProvidedAdapter与Reference解析修复_20260518.md) | Provided 模板修复 + CallReference NPE 修复 + E2E 测试 | 2026-05-18 |
| [31_DSL_LinkingPass修复与作用域机制完善_20260519.md](./31_DSL_LinkingPass修复与作用域机制完善_20260519.md) | DSL LinkingPass 修复与作用域机制完善 | 2026-05-19 |
| [32_CodeMirror6集成完成_20260519.md](./32_CodeMirror6集成完成_20260519.md) | CodeMirror 6 集成替代 textarea | 2026-05-19 |
| [33_FileSystem模块架构重构_20260520.md](./33_FileSystem模块架构重构_20260520.md) | FileSystem 模块架构重构 | 2026-05-20 |
| [34_Phase3完成收尾_20260520.md](./34_Phase3完成收尾_20260520.md) | Phase 3 Web 端完成收尾 | 2026-05-20 |
| [35_Phase4_Graph后端实现与DDD重构_20260521.md](./35_Phase4_Graph后端实现与DDD重构_20260521.md) | Phase 4 Graph 后端实现与 DDD 重构 | 2026-05-21 |

### review（代码审查、重构建议）
（当前无此类型 session）

---

## 项目概述

Flowaid 是一款面向中小型公司的**业务逻辑建模与代码生成工具**。

**核心理念**：清晰大于复用，可读优于简洁；确定的事程序做，模糊的事AI做

---

## Phase 进度

### Phase 1: 核心引擎 ✅ 完成

| Task | 内容 | 状态 |
| --- | --- | --- |
| Task 1 | 项目初始化 | ✅ 完成 |
| Task 2 | DSL 解析器 | ✅ 完成 |
| Task 3 | 代码生成器 | ✅ 完成 |

### Phase 2: Server 服务 ✅ 完成

| Task | 内容 | 状态 |
| --- | --- | --- |
| Task 1 | 项目初始化 | ✅ 完成 |
| Task 2 | 文件管理层 | ✅ 完成 |
| Task 3 | 建模服务层（Editor + Compiler） | ✅ 完成 |
| Task 4 | Versioning 模块 | ✅ 完成 |
| Task 5 | CLI 框架 | ✅ 完成 |

### Phase 3: Web 端 ✅ 完成

| Task | 内容 | 状态 |
| --- | --- | --- |
| Task 1 | 主题系统与菜单栏 | ✅ 完成 |
| Task 2 | 编辑器重构 | ✅ 完成 |
| Task 3 | CodeMirror 6 集成 | ✅ 完成 |

---

## 项目状态

当前处于 **Phase 4 进行中**

Phase 4 目标是 Web 端图形化 DSL 建模。后端 Graph API 已完成，前端可展示模块图/实体图/服务图。详见 [Session 35](./35_Phase4_Graph后端实现与DDD重构_20260521.md)

核心原则：flowaid-core 是纯库，被 server 依赖，不独立运行。

详细进度见 [20_Phase2开发计划_20260509.md](./20_Phase2开发计划_20260509.md)

核心设计决策见 [01_项目整体设计_20260426.md](./01_项目整体设计_20260426.md)

Task 3 实现见 [24_Phase2_Task3_完成_20260516.md](./24_Phase2_Task3_完成_20260516.md)

Task 4 实现见 [25_Phase2_Task4_完成_20260516.md](./25_Phase2_Task4_完成_20260516.md)

Task 5 实现见 [27_Phase2_Task5_CLI框架完成_20260516.md](./27_Phase2_Task5_CLI框架完成_20260516.md)
