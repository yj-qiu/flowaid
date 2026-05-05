package com.flowaid.core.engine.template;

public record DependencyData(
    String typeName,
    String variableName,
    String importPath
) {
}