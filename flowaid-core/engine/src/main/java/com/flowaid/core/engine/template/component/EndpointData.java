package com.flowaid.core.engine.template.component;

import java.util.List;

public record EndpointData(
        String identifier,
        String httpMethod,
        String path,
        TypeData returnType,
        List<ParameterData> parameters,
        String description,
        DelegatesData delegates
) {
}