package com.flowaid.core.engine.adapter.component;

import com.flowaid.core.dsl.model.component.Business;
import com.flowaid.core.dsl.model.component.MethodDeclaration;
import com.flowaid.core.engine.adapter.AdapterRegistry;
import com.flowaid.core.engine.adapter.TemplateAdapter;
import com.flowaid.core.engine.template.component.MethodData;
import com.flowaid.core.engine.template.component.ParameterData;

import java.util.List;

public class MethodDataAdapter implements TemplateAdapter<MethodDeclaration, MethodData> {

    private final AdapterRegistry registry;

    public MethodDataAdapter(AdapterRegistry registry) {
        this.registry = registry;
    }

    @Override
    public MethodData adapt(String moduleName, MethodDeclaration method) {
        ParameterDataAdapter parameterDataAdapter = registry.get(ParameterDataAdapter.class);
        TypeDataAdapter typeDataAdapter = registry.get(TypeDataAdapter.class);

        List<ParameterData> parameters = method.parameterList().stream()
                .map(p -> parameterDataAdapter.adapt(moduleName, p))
                .toList();

        String business = method.business()
                .map(Business::unquotedValue)
                .map(String::trim)
                .orElse(null);

        String description = method.description()
                .map(d -> d.unquotedValue())
                .map(String::trim)
                .orElse(null);

        return new MethodData(
                method.identifier(),
                description,
                typeDataAdapter.adapt(moduleName, method.returnType()),
                parameters,
                business
        );
    }
}
