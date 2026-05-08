package com.flowaid.core.engine.util;

import com.flowaid.core.engine.template.component.*;

import java.util.ArrayList;
import java.util.List;

public final class ImportsCollector {

    private final List<String> imports;

    private ImportsCollector() {
        this.imports = new ArrayList<>();
    }

    public static ImportsCollector stream() {
        return new ImportsCollector();
    }

    public ImportsCollector collect(String... paths) {
        for (String path : paths) {
            if (path != null && !imports.contains(path)) {
                imports.add(path);
            }
        }
        return this;
    }

    public ImportsCollector collectType(TypeData type) {
        if (type != null) {
            String importPath = type.importPath();
            if (importPath != null && !imports.contains(importPath)) {
                imports.add(importPath);
            }
        }
        return this;
    }

    public ImportsCollector collectParameters(List<ParameterData> params) {
        for (ParameterData param : params) {
            collectType(param.type());
        }
        return this;
    }

    public ImportsCollector collectMethods(List<MethodData> methods) {
        for (MethodData method : methods) {
            collectParameters(method.parameters());
            collectType(method.returnType());
        }
        return this;
    }

    public ImportsCollector collectDependencies(List<DependencyData> deps) {
        for (DependencyData dep : deps) {
            collectType(dep.type());
        }
        return this;
    }

    public List<String> toList() {
        return List.copyOf(imports);
    }
}