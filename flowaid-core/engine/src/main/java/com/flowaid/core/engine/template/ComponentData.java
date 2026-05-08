package com.flowaid.core.engine.template;

import java.util.List;

import com.flowaid.core.engine.template.component.DependencyData;
import com.flowaid.core.engine.template.component.MethodData;

public record ComponentData(
    String packageName,
    String className,
    String description,
    List<MethodData> methods,
    List<DependencyData> dependencies,
    List<String> imports
) {
}