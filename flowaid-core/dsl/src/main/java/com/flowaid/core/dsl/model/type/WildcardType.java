package com.flowaid.core.dsl.model.type;

public record WildcardType(
        String kind,    // null = 无边界, "extends", "super"
        Type boundType  // 边界类型
) implements Type {
    @Override
    public String getTypeName() {
        if (kind == null) return "?";
        return "? " + kind + " " + boundType.getTypeName();
    }
}
