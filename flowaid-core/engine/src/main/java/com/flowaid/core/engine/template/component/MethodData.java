package com.flowaid.core.engine.template.component;

import java.util.List;

public record MethodData(
        String name,
        String description,
        TypeData returnType,
        List<ParameterData> parameters,
        String business,
        List<DependencyData> dependencies
) {
}