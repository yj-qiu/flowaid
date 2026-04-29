package com.flowaid.core.dsl.model;

import java.util.List;

public record ComponentFile(
        String identifier,
        String extends_,
        Description description,
        List<MethodDeclaration> methods
) implements FlowaidFile {
}
