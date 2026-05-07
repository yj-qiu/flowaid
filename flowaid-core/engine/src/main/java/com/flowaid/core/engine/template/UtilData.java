package com.flowaid.core.engine.template;

import com.flowaid.core.engine.template.shared.MethodData;
import java.util.List;

public record UtilData(
    String packageName,
    String className,
    String description,
    List<MethodData> methods,
    List<String> imports
) {
}