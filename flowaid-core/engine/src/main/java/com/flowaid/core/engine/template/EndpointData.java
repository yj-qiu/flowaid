package com.flowaid.core.engine.template;

import java.util.List;

public record EndpointData(
    String identifier,
    String httpMethod,
    PathData path,
    TypeData returnType,
    List<ParameterData> parameters,
    String description,
    String delegates
) {
}