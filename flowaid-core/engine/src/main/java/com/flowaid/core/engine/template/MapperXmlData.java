package com.flowaid.core.engine.template;

import com.flowaid.core.engine.template.shared.FieldData;
import java.util.List;

public record MapperXmlData(
    String namespace,
    String entityType,
    String idColumn,
    List<FieldData> fields
) {
}
