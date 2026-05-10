package com.flowaid.core.dsl.validating;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.core.Diagnostic;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;

import java.util.ArrayList;
import java.util.HashMap;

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

    public void addError(String message, Range range, FileMeta fileMeta) {
        diagnostics.add(Diagnostic.error(message, range, fileMeta));
    }

    public void addWarning(String message, Range range, FileMeta fileMeta) {
        diagnostics.add(Diagnostic.warning(message, range, fileMeta));
    }

    public java.util.List<Diagnostic> diagnostics() {
        return diagnostics;
    }

    @SuppressWarnings("unchecked")
    public <T> T getSharedData(String key) {
        return (T) sharedData.get(key);
    }

    @SuppressWarnings("unchecked")
    public <T> T getSharedDataOrDefault(String key, T defaultValue) {
        return sharedData.containsKey(key) ? (T) sharedData.get(key) : defaultValue;
    }

    public void putSharedData(String key, Object value) {
        sharedData.put(key, value);
    }

    public String getFilename(FileMeta fileMeta) {
        return fileMeta != null ? fileMeta.fileName() : "unknown";
    }
}