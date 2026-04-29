package com.flowaid.core.dsl.model;

import com.flowaid.core.dsl.model.type.Type;

public record FieldDeclaration(
        String identifier,
        Type type,
        Literal defaultValue
) {
}
