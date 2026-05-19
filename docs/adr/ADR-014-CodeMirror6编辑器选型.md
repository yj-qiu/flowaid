# ADR-014: CodeMirror 6 编辑器选型

**日期**: 2026-05-19
**来源**: [CodeMirror 6 集成设计](../docs/superpowers/specs/2026-05-19-codemirror-integration-design.md)

**上下文**: flowaid-web 需要替代原生 `<textarea>` 代码编辑器，支持 DSL 语法高亮。项目已有 CodeMirror 6 依赖。

**选项**:
  - A: **CodeMirror 6** — 轻量（200-400KB），通过 vue-codemirror 集成，依赖已装
  - B: **Monaco Editor** — VSCode 内核（2-3MB+），内置丰富语言支持
  - C: **自建扩展兼容 VSCode 扩展** — 通过 Theia 或 VSCode Web 嵌入

**决策**: 选择方案 A

**理由**:
  1. 编辑器定位为"图形化不方便时的备用工具"，不需要 Monaco 的完整 IDE 能力
  2. 依赖已安装（`vue-codemirror` + `@codemirror/*`），无需额外安装
  3. 轻量，加载快，符合项目当前阶段需求

**被否决选项的原因**:
  - B：包体积过大，编辑器非核心场景，属于过度设计
  - C：需要嵌入完整的 IDE 运行时（Theia 或 VSCode Web），严重过度设计

**影响**:
  - DSL 语法高亮通过 `HighlightStyle.define()` + `syntaxHighlighting()` 实现（非 `EditorView.theme()` + 语法 CSS 类名）
  - 语法颜色硬编码在 HighlightStyle 中，不能通过 CSS 变量动态切换（CodeMirror 6 的 HighlightStyle 不支持 CSS 变量）
  - 暗色/亮色通过 `flowaidTheme(isDark)` 切换两组 HighlightStyle
  - 背景/边框/gutter 等 UI 样式仍通过 `EditorView.theme()` 使用 CSS 变量
  - LSP 支持、自建扩展 API 留作未来 TODO
