package com.flowaid.core.dsl.model;

import com.flowaid.core.dsl.model.type.Type;

public record Parameter(
        String parameterAnnotation,
        String identifier,
        Type parameterType,
        Literal defaultValue
) {
}
