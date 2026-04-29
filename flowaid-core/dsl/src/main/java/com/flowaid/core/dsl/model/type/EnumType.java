package com.flowaid.core.dsl.model;

import com.flowaid.core.dsl.model.type.Type;

import java.util.List;

public record EnumType(
        String identifier,
        List<String> values
) implements Type {
    @Override
    public String getTypeName() {
        if (identifier == null) {
            return "anonymousEnum";
        }
        return identifier;
    }
}
