package com.flowaid.core.engine.template;

import com.flowaid.core.engine.template.component.DependencyData;
import com.flowaid.core.engine.template.component.MethodData;

import java.util.List;

public record ComponentData(
        String packageName,
        String className,
        String description,
        List<MethodData> methods,
        List<DependencyData> dependencies,
        List<String> imports
) {
}