package com.flowaid.core.dsl.model;

public record CallReference(
        String module,
        String file,
        String method
) {
}
