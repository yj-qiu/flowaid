package com.flowaid.core.engine.template;

import java.util.List;

public record EnumData(
        String packageName,
        String className,
        String description,
        List<String> values,
        List<String> imports
) {
}