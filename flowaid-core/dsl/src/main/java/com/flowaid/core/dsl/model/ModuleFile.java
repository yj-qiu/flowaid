package com.flowaid.core.dsl.model;

import java.util.List;

public record ModuleFile(
        String identifier,
        Description description,
        List<String> services,
        List<String> controllers,
        List<String> entities
) implements FlowaidFile {
}
