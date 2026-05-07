package com.flowaid.core.engine.template;

import com.flowaid.core.engine.template.shared.FieldData;
import java.util.List;

public record DtoData(
    String packageName,
    String className,
    String description,
    List<FieldData> fields,
    List<String> imports
) {
}