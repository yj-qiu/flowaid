package com.flowaid.core.dsl.model.type;

public record PrimitiveType(
        String typeName
) implements Type {
    @Override
    public String getTypeName() {
        return typeName;
    }
}
