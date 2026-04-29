package com.flowaid.core.dsl.model;

import java.util.List;

public record ControllerFile(
        String identifier,
        Description description,
        Path basePath,
        List<EndpointDeclaration> endpoints
) implements FlowaidFile {
}
