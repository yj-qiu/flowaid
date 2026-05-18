package com.flowaid.core.engine.template;

import com.flowaid.core.engine.template.component.FieldData;

import java.util.List;

public record EntityData(
        String packageName,
        String className,
        String tableName,
        String description,
        List<FieldData> fields,
        List<String> imports
) {
}