# Web 主题系统与编辑器架构

**定义**: flowaid-web 前端的主题系统和多 Tab 编辑器架构。

**适用范围**: flowaid-web 模块

---

## 主题系统

### 架构

```
ThemeManager（单例）
  ├── themes.ts（内置暗色/亮色定义）
  ├── vscode-adapter.ts（VS Code JSON → CSS 变量）
  └── style.css（[data-theme="dark"/"light"] 规则集）
```

### CSS 变量集

| 变量 | 用途 |
|------|------|
| `--bg-desktop` | 最底层桌面背景（JS Lab 风格，VS Code 无对应） |
| `--bg-primary` | 主背景/侧栏桌面 |
| `--bg-sidebar` | 侧栏背景/未选中 Tab |
| `--bg-surface` | 面板/弹窗/选中 Tab/编辑器内容 |
| `--bg-hover` | 悬停状态 |
| `--border` | 所有边框 |
| `--accent` | 主色调/焦点色 |
| `--text-primary` | 主文字 |
| `--text-muted` | 次要文字 |

### 规则

- 所有组件使用 `var(--)` 引用 CSS 变量，不硬编码颜色值
- 主题切换通过 `document.documentElement.dataset.theme = name` 切换
- `color-scheme` 同步更新（影响浏览器原生控件颜色）
- 三种模式：`dark` / `light` / `system`
- `system` 模式监听 `prefers-color-scheme` 媒体查询

---

## 多 Tab 编辑器

### 状态模型（Pinia Store）

```
useEditorStore
  ├── tabs: EditorTab[]          // 已打开的 Tab 列表
  ├── activeTabPath: string|null // 当前激活 Tab
  ├── openFile(path)             // 打开/切换到文件
  ├── closeTab(path)             // 关闭 Tab
  ├── content (computed)         // 当前 Tab 内容
  └── isDirty (computed)         // 是否未保存
```

- 每次 `openFile()` 先检查 tabs 中是否已存在，存在则直接切换
- 关闭 Tab 时自动切换到相邻 Tab
- `closeFile()` 已废弃，替换为 `closeTab()`

### 布局层次

```
card-on-desk 模式：
  ┌── .app-layout__desk (--bg-desktop) ──────────────┐
  │  ┌── .code-editor ──────────────────────────────┐ │
  │  │  ┌── .code-editor__tabs (transparent) ───┐  │ │
  │  │  │ [tab] [tab(active)] [+]               │  │ │
  │  │  └───────────────────────────────────────┘  │ │
  │  │  ┌── .code-editor__content (border) ──┐    │ │
  │  │  │  path ──────────────────────────   │    │ │
  │  │  │  行号│ 内容 ...                     │    │ │
  │  │  │  2  │                               │    │ │
  │  │  └─────────────────────────────────────┘    │ │
  │  └─────────────────────────────────────────────┘ │
  └──────────────────────────────────────────────────┘
```

### Tab 栏样式规则

- 选中 Tab：`border: 1px solid; border-bottom: none`（U 型框，和内容区左/右边框连续）
- 未选中 Tab：无边框，`--bg-sidebar` 背景
- `+` 按钮：`--bg-sidebar` 背景，右侧无边框
- Tab 之间及右侧空隙：透明，透出 `--bg-desktop`

### 相关参考

- [ADR-010](../docs/adr/ADR-010-Web主题系统.md)
- [ADR-011](../docs/adr/ADR-011-编辑器悬浮卡片布局.md)
- [ADR-014](../docs/adr/ADR-014-CodeMirror6编辑器选型.md)

---

## CodeMirror 6 集成

### 架构

```
editor/
├── index.ts                   # 统一导出
├── languages/flowaid.ts       # DSL 语法高亮（StreamLanguage）
└── themes/flowaidTheme.ts     # CodeMirror 主题 + 语法高亮（HighlightStyle）
```

### 关键规则

1. **语法高亮使用 `HighlightStyle.define()`**，不是 `EditorView.theme({'.cm-keyword': ...})`
   - `HighlightStyle` 将 StreamLanguage 的 token 类型映射到 lezer tag，再决定颜色
   - `EditorView.theme()` 对 `.cm-keyword` 这类语法 CSS 类不一定生效

2. **语法颜色硬编码在 HighlightStyle 配置中**，不能通过 CSS 变量动态切换
   - CodeMirror 6 的 HighlightStyle 不支持 CSS `var()` 引用
   - 暗色/亮色通过 `flowaidTheme(isDark)` 切换两组 HighlightStyle

3. **UI 样式（背景/边框/gutter）仍使用 `EditorView.theme()` + CSS 变量**
   - 这些样式不涉及语法 token，可以通过 CSS 变量实现主题切换

4. **暗色主题配色参考 IntelliJ IDEA Darcula**
   - Keyword: `#e2b0ff` (亮紫) → code: `tags.keyword`
   - Type: `#ffe484` (亮黄) → code: `tags.typeName`
   - String: `#d4f0b0` (亮绿) → code: `tags.string`
   - Number: `#ffe484` (亮黄) → code: `tags.number`
   - Comment: `#a3b8d6` (亮灰蓝) → code: `tags.comment`, fontStyle italic

### 行号对齐规则

- `.cm-gutters` 不设 padding，因为 padding 会对每一行生效
- `.cm-content` 的 `padding: 12px 0px` 只对第一行生效
- `.cm-lineNumbers .cm-gutterElement` 只保留水平 padding，不设垂直 padding
- `.cm-gutters` 使用 `paddingTop: '12px'` 匹配 content 顶部 padding
