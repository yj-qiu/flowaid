package com.flowaid.core.engine.template.component;

public record DelegatesData(
    DependencyData dependency,
    String serviceName,
    String methodName
) {
    public String toInvokeExpression() {
        return serviceName + "." + methodName + "()";
    }
}