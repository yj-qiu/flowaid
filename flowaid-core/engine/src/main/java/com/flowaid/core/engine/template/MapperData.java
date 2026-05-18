package com.flowaid.core.engine.template;

import com.flowaid.core.engine.template.component.FieldData;
import com.flowaid.core.engine.template.component.TypeData;

import java.util.List;

public record MapperData(
        String packageName,
        String className,
        String namespace,
        TypeData entityType,
        List<FieldData> fields,
        List<String> imports
) {
}