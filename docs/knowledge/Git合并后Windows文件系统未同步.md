# Git 合并后 Windows 文件系统未同步

**定义**: 在 Windows 环境下执行 `git merge`（尤其 Fast-forward）后，git 已更新 HEAD 引用，但文件系统未实际写出工作区文件，导致 `git status` 报大量 "deleted" 的假阳性。

**适用范围**: Windows 开发环境，特别是 sandbox/容器化终端中大量文件变更的场景。

---

## 现象

合并成功后，`git status` 出现大量（百级以上）非预期的 `deleted:` 记录：

```
On branch master
Changes not staged for commit:
    deleted:    docs/adr/ADR-001-守卫代理模式.md
    deleted:    docs/adr/ADR-002-BLOB文件内容字段类型.md
    deleted:    flowaid-server/src/main/java/.../*.java
    ... (189 files)
```

但 `git ls-tree HEAD` 确认这些文件在 git 仓库中实际存在。

## 原因

- Fast-forward 合并只是移动 HEAD 指针，不在 git 内部创建新对象
- Windows 文件系统在大量并发文件写出时可能出现延迟，工作树未被实际写入磁盘
- 常见于 sandbox/虚拟化终端环境（如 Trae、Cursor 的内置终端）

## 验证方法

```bash
# 方法 1：抽查关键目录的文件是否存在
Get-ChildItem -Path docs/adr/ | Select-Object Name

# 方法 2：对比 git 仓库中的文件列表
git ls-tree -r HEAD -- docs/adr/
```

## 修复方法

```bash
# 退回合并前
git reset --hard ORIG_HEAD

# 或退回指定 commit
git reset --hard <合并前的commit-hash>

# 重新合并时用 --no-ff
git merge --no-ff feature/xxx
git status   # 验证
```

## 预防

| 措施 | 说明 |
|------|------|
| 合并后先 `git status` 验证 | 最直接，有问题立刻退回 |
| 改用 `--no-ff` 合并 | 避免 Fast-forward，强制创建 merge commit，文件写出更保守 |
| 合并后执行 `git read-tree -u HEAD` | 强制刷新工作区文件到磁盘 |

## 相关参考

- [Session 26](../sessions/26_CompilerVersioning完成_20260516.md)
