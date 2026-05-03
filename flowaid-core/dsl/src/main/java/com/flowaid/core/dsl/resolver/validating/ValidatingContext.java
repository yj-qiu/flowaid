package com.flowaid.core.dsl.resolver.validating;

import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.core.Diagnostic;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * 校验上下文。
 *
 * <h2>职责</h2>
 * <ul>
 *   <li>持有 ModuleContext 引用</li>
 *   <li>收集诊断信息</li>
 *   <li>提供跨校验器数据共享</li>
 * </ul>
 *
 * <h2>使用示例</h2>
 * <pre>
 *     context.addError("error message", range, filename);
 *     context.addWarning("warning message", range, filename);
 * </pre>
 */
public class ValidatingContext {

    private final ModuleContext moduleContext;
    private final java.util.List<Diagnostic> diagnostics = new ArrayList<>();
    private final java.util.Map<String, Object> sharedData = new HashMap<>();
    private Node currentNode;
    private String currentModule;

    public ValidatingContext(ModuleContext moduleContext) {
        this.moduleContext = moduleContext;
    }

    public ModuleContext moduleContext() {
        return moduleContext;
    }

    public void setCurrentNode(Node node) {
        this.currentNode = node;
    }

    public Node currentNode() {
        return currentNode;
    }

    public void setCurrentModule(String moduleName) {
        this.currentModule = moduleName;
    }

    public String currentModule() {
        return currentModule;
    }

    /**
     * 添加错误信息
     */
    public void addError(String message, Range range, String filename) {
        diagnostics.add(Diagnostic.error(message, range, filename));
    }

    /**
     * 添加警告信息
     */
    public void addWarning(String message, Range range, String filename) {
        diagnostics.add(Diagnostic.warning(message, range, filename));
    }

    /**
     * 获取所有诊断信息
     */
    public java.util.List<Diagnostic> diagnostics() {
        return diagnostics;
    }

    /**
     * 获取共享数据
     */
    @SuppressWarnings("unchecked")
    public <T> T getSharedData(String key) {
        return (T) sharedData.get(key);
    }

    /**
     * 获取共享数据，如果不存在则返回默认值
     */
    @SuppressWarnings("unchecked")
    public <T> T getSharedDataOrDefault(String key, T defaultValue) {
        return sharedData.containsKey(key) ? (T) sharedData.get(key) : defaultValue;
    }

    /**
     * 存储共享数据
     */
    public void putSharedData(String key, Object value) {
        sharedData.put(key, value);
    }

    /**
     * 获取文件名
     */
    public String getFilename(java.nio.file.Path filePath) {
        return filePath != null ? filePath.getFileName().toString() : "unknown";
    }
}