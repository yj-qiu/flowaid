# ADR-010: Web 主题系统

**日期**: 2026-05-17
**来源**: [Phase 3 Web 主题系统设计](../docs/superpowers/specs/2026-05-17-flowaid-web-theme-system-design.md)

**上下文**: flowaid-web 前端需要一套完整的主题系统，支持内置暗色/亮色切换，并兼容导入 VS Code 主题。现有组件已使用 `var(--)` CSS 变量。

**选项**:
  - A：CSS 变量 + data-theme + ThemeManager 单例
  - B：CSS-in-JS 方案（如 styled-components）
  - C：预编译多套 CSS 文件切换

**决策**: 选择方案 A

**理由**:
  1. 零新增依赖，纯 TypeScript + CSS 实现
  2. 现有组件零改动（已全部使用 `var(--)` 变量，只需改变量值）
  3. data-theme 属性切换性能最优（无 JS 运行时开销）

**被否决选项的原因**:
  - B：引入运行时 CSS-in-JS 增加 bundle 体积，且 Vue SFC scoped style 已解决了样式隔离问题
  - C：多套 CSS 文件切换需要预编译构建，无法支持后续的 VS Code 主题动态导入

**影响**:
  - 新增 `--bg-desktop` 变量（VS Code 颜色体系没有对应的"桌面色"，Jupyter Lab 风格需要）
  - ThemeManager 支持 `system` 模式，通过 `prefers-color-scheme` 媒体查询监听系统切换
  - `localStorage` 持久化，支持 `dark`/`light`/`system` 三种模式
  - VSCodeAdapter 将 13 个核心颜色键映射到 CSS 变量，缺失键回退默认值
