package com.flowaid.core.dsl.model.core;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * DSL 模型层所有节点的抽象基类。
 *
 * <h2>设计原则</h2>
 * <ol>
 *   <li>每个节点包含位置信息（Range, filePath）用于错误定位</li>
 *   <li>每个节点包含诊断信息列表（Diagnostic），支持非中断式错误收集</li>
 *   <li>每个节点需要实现 children() 方法以支持树遍历</li>
 * </ol>
 *
 * <h2>核心概念</h2>
 * <ul>
 *   <li>解析态（Resolution Phase）：节点刚被创建，引用（Reference）尚未解析</li>
 *   <li>消解态（Resolved Phase）：Linking Pass 后，引用已绑定到目标节点</li>
 * </ul>
 */
public abstract class Node {

    private final Range range;
    private final Path filePath;
    private final List<Diagnostic> diagnostics = new ArrayList<>();

    protected Node(Range range, Path filePath) {
        this.range = range;
        this.filePath = filePath;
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
     * 获取节点所属文件的路径
     */
    public Path filePath() {
        return filePath;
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
        diagnostics.add(Diagnostic.error(message, range, filePath.getFileName().toString()));
    }

    /**
     * 添加警告信息
     *
     * @param message 警告消息
     */
    public void addWarning(String message) {
        diagnostics.add(Diagnostic.warning(message, range, filePath.getFileName().toString()));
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