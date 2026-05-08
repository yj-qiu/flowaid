package com.flowaid.core.engine.template;

import java.util.List;

import com.flowaid.core.engine.template.component.MethodData;

public record UtilData(
    String packageName,
    String className,
    String description,
    List<MethodData> methods,
    List<String> imports
) {
}