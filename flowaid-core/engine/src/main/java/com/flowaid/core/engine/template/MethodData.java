package com.flowaid.core.engine.template;

import java.util.List;

public record MethodData(
    String name,
    TypeData returnType,
    String description,
    String business,
    List<ParameterData> parameters
) {
}