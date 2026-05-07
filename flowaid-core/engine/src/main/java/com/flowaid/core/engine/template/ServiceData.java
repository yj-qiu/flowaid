package com.flowaid.core.engine.template;

import com.flowaid.core.engine.template.shared.MethodData;
import com.flowaid.core.engine.template.shared.TypeData;
import java.util.List;

public record ServiceData(
    String packageName,
    String className,
    String description,
    TypeData extendsType,
    String entityTypeName,
    List<MethodData> methods,
    List<String> imports
) {
}