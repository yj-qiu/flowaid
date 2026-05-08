package com.flowaid.core.engine.template;

import java.util.List;

import com.flowaid.core.engine.template.component.FieldData;

public record EntityData(
    String packageName,
    String className,
    String tableName,
    String description,
    List<FieldData> fields,
    List<String> imports
) {
}