package com.flowaid.core.engine.template;

import com.flowaid.core.engine.template.shared.FieldData;
import java.util.List;

public record MapperData(
    String packageName,
    String className,
    String namespace,
    String entityType,
    String entityTypeName,
    String idColumn,
    List<FieldData> fields,
    List<String> imports
) {
}