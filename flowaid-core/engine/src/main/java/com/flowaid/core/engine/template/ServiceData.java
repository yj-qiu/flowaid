package com.flowaid.core.engine.template;

import com.flowaid.core.engine.template.component.MethodData;
import com.flowaid.core.engine.template.component.TypeData;

import java.util.List;

public record ServiceData(
        String packageName,
        String className,
        String description,
        TypeData extendsType,
        TypeData entityType,
        List<MethodData> methods,
        List<String> imports
) {
}