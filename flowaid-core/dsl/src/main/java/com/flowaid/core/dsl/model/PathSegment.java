package com.flowaid.core.dsl.model;

public record PathSegment(
        String value,
        boolean isVariable
) {
}
