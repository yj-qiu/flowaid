# CLI 架构与配置约定

**定义**: flowaid-cli 是 Node.js 实现的命令行工具，负责启动/管理 flowaid-server 进程和项目初始化，后续作为 REST 客户端与 Server 通信。

**适用范围**: flowaid-cli/ 目录下的所有代码。

---

## 两层架构

```
flowaid-cli/
├── src/
│   ├── cli.js                  # 入口（命令路由，commander）
│   ├── manager/                # Manager 层：CLI 自有 IO（JS + JSDoc）
│   │   ├── config-loader.js    #   配置发现/加载
│   │   ├── server-manager.js   #   Server 进程管理
│   │   ├── project-initializer.js # 项目初始化
│   │   └── errors.js           #   自定义错误类
│   └── client/                 # Client 层：REST API 封装（TS，Phase 3+）
```

**Manager 层** — CLI 自有 IO，零外部 npm 依赖（仅 `commander`），生命周期早于 Server。
**Client 层** — REST 客户端封装，TS 实现，Phase 3+ 开发。

---

## 三层配置体系

| 配置 | 位置 | 管理方 | 用途 |
|------|------|--------|------|
| `flowaid.json` | 系统级路径，支持 `--config` 覆盖 | CLI 读写 | 启动凭据：JAR 路径、端口 |
| `.flowaid/config.yaml` | 项目 `.flowaid/` 目录 | Server 生成/管理 | 业务配置：basePackage、compiler 选项 |
| `application.yaml` | Server 内嵌资源 | Server 内置 | Server 元配置：数据源、端口等 |

## 跨平台路径

| 用途 | Windows | Linux/macOS |
|------|---------|-------------|
| 默认配置目录 | `%APPDATA%/flowaid/` | `~/.config/flowaid/` |
| 状态目录（PID + 日志） | `%LOCALAPPDATA%/flowaid/` | `~/.local/state/flowaid/` |

## 配置发现优先级

```
1. 命令行指定 --config <path>
2. 当前目录 ./flowaid.json
3. 系统默认目录（跨平台）
```

## CLI 命令

```bash
flowaid init <name>                # 创建项目
flowaid server start [--config]    # 启动 Server
flowaid server stop                # 停止 Server
flowaid server status              # 查询 Server 状态
```

## Server 进程管理

- PID + 端口存储在 `server.json`（状态目录）
- 启动前检查端口是否被占用
- 启动后轮询 `http://127.0.0.1:{port}/api/swagger-ui/index.html` 做健康检查（超时 30s）
- 停止时 Windows 用 `taskkill`，Unix 用 `SIGTERM` → `SIGKILL`
- Server 日志重定向到 `{状态目录}/logs/server.log` 和 `server-error.log`

---

## 相关参考

- [ADR-006](../adr/ADR-006-CLI分层架构.md)
- [ADR-007](../adr/ADR-007-三层配置体系.md)
- [Session 27](../sessions/27_Phase2_Task5_CLI框架完成_20260516.md)
