package com.flowaid.core.dsl.model;

import java.util.List;

import com.flowaid.core.dsl.model.type.Type;

public record MethodDeclaration(
        String identifier,
        List<Parameter> parameterList,
        Type returnType,
        Description description,
        Business business,
        List<CallReference> callReferenceList
) {
}
