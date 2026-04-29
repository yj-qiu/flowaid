package com.flowaid.core.dsl.model;

import java.util.List;

public record EntityFile(
        String identifier,
        String extends_,
        List<FieldDeclaration> entityBody
) implements FlowaidFile {
}
