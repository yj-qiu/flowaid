package com.flowaid.core.engine.template.component;

import java.util.List;
import java.util.stream.Collectors;

public record DelegatesData(
        String serviceName,
        String methodName,
        DependencyData dependency
) {
    public String toInvokeExpression() {
        return serviceName + "." + methodName + "()";
    }

    public String toInvokeExpression(List<ParameterData> params) {
        if (params == null || params.isEmpty()) {
            return toInvokeExpression();
        }
        String paramNames = params.stream()
                .map(ParameterData::name)
                .collect(Collectors.joining(", "));
        return serviceName + "." + methodName + "(" + paramNames + ")";
    }
}