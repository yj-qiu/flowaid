package com.flowaid.core.dsl.model.type;

public record MapType(
    Type keyType,
    Type valueType
) implements Type {
    @Override
    public String getTypeName() {
        return "Map<" + keyType.getTypeName() + ", " + valueType.getTypeName() + ">";
    }
}
