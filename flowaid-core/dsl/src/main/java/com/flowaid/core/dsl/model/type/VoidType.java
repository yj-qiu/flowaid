package com.flowaid.core.dsl.model.type;

public record VoidType() implements Type {
    @Override
    public String getTypeName() {
        return "void";
    }
}
