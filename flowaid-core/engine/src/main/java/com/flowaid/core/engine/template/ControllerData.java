package com.flowaid.core.engine.template;

import com.flowaid.core.engine.template.component.DependencyData;
import com.flowaid.core.engine.template.component.EndpointData;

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