package com.flowaid.core.engine.template;

import java.util.List;

public record ControllerData(
    String identifier,
    String packageName,
    String className,
    String basePath,
    String description,
    List<EndpointData> endpoints,
    List<String> imports,
    List<DependencyData> dependencies
) {
}