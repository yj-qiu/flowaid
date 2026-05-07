package com.flowaid.core.engine.template.shared;

import java.util.List;

public record EndpointData(
    String identifier,
    String httpMethod,
    String path,
    TypeData returnType,
    List<ParameterData> parameters,
    String description,
    String delegates
) {
}