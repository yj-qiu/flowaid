package com.flowaid.core.dsl.model.type;

import com.flowaid.core.dsl.model.FieldDeclaration;

import java.util.List;

public record EntityType(
        String identifier,
        List<FieldDeclaration> fields
) implements Type {
    @Override
    public String getTypeName() {
        if (identifier == null) {
            return "anonymousEntity";
        }
        return identifier;
    }
}
