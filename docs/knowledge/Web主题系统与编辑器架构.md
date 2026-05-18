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
