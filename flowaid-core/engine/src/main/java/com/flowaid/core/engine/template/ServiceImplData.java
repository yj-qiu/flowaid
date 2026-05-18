package com.flowaid.core.engine.template;

import com.flowaid.core.engine.template.component.DependencyData;
import com.flowaid.core.engine.template.component.MethodData;
import com.flowaid.core.engine.template.component.TypeData;

import java.util.List;

public record ServiceImplData(
        String packageName,
        String serviceName,
        String serviceNameImpl,
        String description,
        TypeData extendsType,
        TypeData implementsType,
        List<MethodData> methods,
        List<String> imports,
        List<DependencyData> dependencies
) {
}
