# Session 29: Phase 3 Web 端主题系统与编辑器重构

**日期**: 2026-05-17
**关键决策**: [ADR-010](./docs/adr/ADR-010-Web主题系统.md), [ADR-011](./docs/adr/ADR-011-编辑器悬浮卡片布局.md)
**阶段**: Phase 3 Web 端

---

## 成果摘要

1. **主题系统** — 完整的 CSS 变量主题系统（暗色/亮色/跟随系统），支持 VS Code 主题导入
2. **Jupyter Lab 风格菜单栏** — 文件/编辑/视图/编译/设置/帮助，hover 自动展开，lucide 图标
3. **多 Tab 编辑器** — 支持同时打开多个文件，Tab 栏切换
4. **Card-on-Desk 布局** — 编辑器卡片悬浮在深色桌面背景之上
5. **行号** — 编辑器左侧添加行号，滚动同步
6. **CLI `--debug` 选项** — server 日志同时输出到控制台

## 详细结论

### 主题系统

新建 `src/theme/` 目录，4 个文件：

- `types.ts` — `ThemeName`、`ThemeMode`、`ThemeDefinition` 类型
- `themes.ts` — 内置暗色/亮色主题定义，11 个 CSS 变量
- `ThemeManager.ts` — 单例管理器，处理切换/持久化/导入
- `vscode-adapter.ts` — VS Code 主题 JSON 映射器，13 个核心键

### 菜单栏（Toolbar.vue）

完全重写为 Jupyter Lab 风格：

- 6 个菜单组：文件/编辑/视图/编译/设置/帮助
- 选中菜单后 hover 自动展开同级
- 右键提示框阴影，子菜单右侧飞出
- 设置 → 主题 → Flowaid Dark / Flowaid Light / 跟随系统（分割线分隔）
- 编译/编译并生成按钮保留在右侧

### 编辑器 Tab 栏

`editor.ts` store 重构为多 Tab 模型：

- `tabs: EditorTab[]` 数组替代单文件模型
- `openFile()` 已存在则切换，不存在则新建加载
- `closeTab()` 关闭并切换到相邻 Tab
- `isDirty` / `content` / `currentFile` computed 从活跃 tab 派生

### Card-on-Desk 样式

tab 栏三层结构处理透视关系：

1. `--bg-desktop`（最底层，暗色 `#000000`，亮色 `#b2b2b2`）
2. `.code-editor`（无背景无边框）
3. `.code-editor__content`（`--bg-surface` + border 全框）

选中 tab 带 U 型边框（上/左/右），覆盖 content 顶边框。

### 后端协作

- 修复了 `CompilerConfiguration.java` 的模板递归加载（`PathMatchingResourcePatternResolver`）
- `FreeMarkerTemplateProvider` 添加 `containsKey()` 方法（后删除，不修改 core 模块）
- 最终方案：server 端 `loadTemplates()` 纯文件名注册 + 本地 Set 去重 + 内联 `provided` 模板兜底
- 用户自行梳理 core 模块的 ProvidedAdapter

## 产生的待办

| 待办 | 模块 | 优先级 |
|------|------|--------|
| 用户自行重构 core 模块的 ProvidedAdapter 和模板 | flowaid-core | high |
| 端到端编译测试（等待 core 模块修改完成） | flowaid-core | high |
| CodeMirror 6 集成替代 textarea | flowaid-web | medium |
| Web Interface Guidelines 合规检查 | flowaid-web | medium |
| 文件树 + 编辑器的端到端 CRUD 测试覆盖 | flowaid-web | low |

## 交叉引用

- ADR: [ADR-010](./docs/adr/ADR-010-Web主题系统.md), [ADR-011](./docs/adr/ADR-011-编辑器悬浮卡片布局.md)
- Spec: [Phase 3 主题系统设计](./docs/superpowers/specs/2026-05-17-flowaid-web-theme-system-design.md)
- Plan: [Phase 3 主题系统实现](./docs/superpowers/plans/2026-05-17-flowaid-web-theme-system-implementation.md)
- 知识库: [Web 主题系统与编辑器架构](./docs/knowledge/Web主题系统与编辑器架构.md)
