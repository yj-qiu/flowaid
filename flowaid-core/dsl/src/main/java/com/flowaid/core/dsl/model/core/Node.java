package com.flowaid.core.dsl.model.core;

import com.flowaid.core.dsl.FileMeta;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Node {

    private final Range range;
    private final FileMeta fileMeta;
    private final List<Diagnostic> diagnostics = new ArrayList<>();

    protected Node(Range range, FileMeta fileMeta) {
        this.range = range;
        this.fileMeta = fileMeta;
    }

    /**
     * 返回当前节点的所有子节点。
     * <br>
     * 用于 3-Pass Pipeline 中的树遍历：
     * <ol>
     *   <li>Discovering Pass - Visitor 创建节点</li>
     *   <li>Indexing Pass - 注册到符号表</li>
     *   <li>Linking Pass - 解析 Reference，建立连接</li>
     * </ol>
     *
     * @return 子节点列表
     */
    public abstract List<Node> children();

    /**
     * 获取节点在源代码中的位置
     */
    public Range range() {
        return range;
    }

    /**
     * 获取节点所属文件的元信息
     */
    public FileMeta fileMeta() {
        return fileMeta;
    }

    /**
     * 获取当前节点的所有诊断信息
     */
    public List<Diagnostic> diagnostics() {
        return Collections.unmodifiableList(diagnostics);
    }

    /**
     * 添加错误信息
     *
     * @param message 错误消息
     */
    public void addError(String message) {
        diagnostics.add(Diagnostic.error(message, range, fileMeta));
    }

    /**
     * 添加警告信息
     *
     * @param message 警告消息
     */
    public void addWarning(String message) {
        diagnostics.add(Diagnostic.warning(message, range, fileMeta));
    }

    /**
     * 检查是否存在错误
     */
    public boolean hasErrors() {
        return diagnostics.stream().anyMatch(Diagnostic::isError);
    }

    /**
     * 检查是否存在任何诊断信息
     */
    public boolean hasDiagnostics() {
        return !diagnostics.isEmpty();
    }

    /**
     * 获取所有错误信息
     */
    public List<Diagnostic> getAllErrors() {
        return diagnostics.stream()
                .filter(Diagnostic::isError)
                .toList();
    }
}