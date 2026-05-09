package com.flowaid.core.engine.template;

import java.util.List;

import com.flowaid.core.engine.template.component.FieldData;
import com.flowaid.core.engine.template.component.TypeData;

public record MapperXmlData(
    String namespace,
    TypeData entityType,
    List<FieldData> fields
) {
}
