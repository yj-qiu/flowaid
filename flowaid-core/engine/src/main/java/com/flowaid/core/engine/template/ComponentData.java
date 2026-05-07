package com.flowaid.core.engine.template;

import com.flowaid.core.engine.template.shared.MethodData;
import com.flowaid.core.engine.template.shared.DependencyData;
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