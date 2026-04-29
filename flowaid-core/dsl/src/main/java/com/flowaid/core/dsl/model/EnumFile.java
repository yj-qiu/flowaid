package com.flowaid.core.dsl.model;

import java.util.List;

public record EnumFile(
        String identifier,
        List<String> enumBody
) implements FlowaidFile {
}
