package com.flowaid.core.engine.template.shared;

public record FieldData(
    String name,
    String typeName,
    String columnName,
    String description, // TODO: 语法待支持
    String defaultValue
) {
}