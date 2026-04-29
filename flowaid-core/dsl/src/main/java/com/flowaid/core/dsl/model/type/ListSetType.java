package com.flowaid.core.dsl.model.type;

public record ListSetType(
    String rawType,
    Type elementType
) implements Type {
    @Override
    public String getTypeName() {
        return rawType + "<" + elementType.getTypeName() + ">";
    }
}
