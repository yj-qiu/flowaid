package com.flowaid.core.engine.adapter.component;

import com.flowaid.core.dsl.model.component.Business;
import com.flowaid.core.dsl.model.component.Description;
import com.flowaid.core.dsl.model.component.MethodDeclaration;
import com.flowaid.core.engine.adapter.AdapterRegistry;
import com.flowaid.core.engine.adapter.TemplateAdapter;
import com.flowaid.core.engine.template.component.DependencyData;
import com.flowaid.core.engine.template.component.MethodData;
import com.flowaid.core.engine.template.component.ParameterData;

import java.util.List;

public class MethodAdapter implements TemplateAdapter<MethodDeclaration, MethodData> {

    private final AdapterRegistry registry;
    private final ParameterAdapter parameterAdapter;
    private final TypeAdapter typeAdapter;
    private final CallReferenceDependencyAdapter callReferenceDependencyAdapter;

    public MethodAdapter(AdapterRegistry registry) {
        this.registry = registry;
        this.parameterAdapter = registry.get(ParameterAdapter.class);
        this.typeAdapter = registry.get(TypeAdapter.class);
        this.callReferenceDependencyAdapter = registry.get(CallReferenceDependencyAdapter.class);
    }

    @Override
    public MethodData adapt(String moduleName, MethodDeclaration method) {
        List<ParameterData> parameters = method.parameterList().stream()
                .map(p -> parameterAdapter.adapt(moduleName, p))
                .toList();

        String business = method.business()
                .map(Business::unquotedValue)
                .map(String::trim)
                .orElse(null);

        String description = method.description()
                .map(Description::unquotedValue)
                .map(String::trim)
                .orElse(null);

        List<DependencyData> dependencies = method.callReferenceList().stream()
                .map(c -> callReferenceDependencyAdapter.adapt(moduleName, c))
                .toList();

        return new MethodData(
                method.identifier(),
                description,
                typeAdapter.adapt(moduleName, method.returnType()),
                parameters,
                business,
                dependencies
        );
    }
}
