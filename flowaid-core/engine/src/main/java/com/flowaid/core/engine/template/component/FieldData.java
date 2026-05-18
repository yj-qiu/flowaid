package com.flowaid.core.engine.template.component;

public record FieldData(
        String name,
        TypeData type,
        String columnName,
        String description, // TODO: 语法待支持
        String defaultValue
) {
}
