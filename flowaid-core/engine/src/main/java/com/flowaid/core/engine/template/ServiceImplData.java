package com.flowaid.core.engine.template;

import java.util.List;

public record ServiceImplData(
    String packageName,
    String serviceName,
    String serviceNameImpl,
    String description,
    List<MethodData> methods,
    List<String> imports,
    List<DependencyData> dependencies
) {
}