package com.flowaid.core.engine.template.shared;

import java.util.List;

public record MethodData(
    String name,
    String description,
    TypeData returnType,
    List<ParameterData> parameters,
    String business
) {
}