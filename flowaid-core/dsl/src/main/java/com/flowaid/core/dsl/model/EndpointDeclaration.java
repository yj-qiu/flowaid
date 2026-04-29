package com.flowaid.core.dsl.model;

import com.flowaid.core.dsl.model.type.Type;

import java.util.List;

public record EndpointDeclaration(
        String httpMethod,
        Path path,
        List<Parameter> parameterList,
        Type returnType,
        Description description,
        String service,
        String method
) {
}
