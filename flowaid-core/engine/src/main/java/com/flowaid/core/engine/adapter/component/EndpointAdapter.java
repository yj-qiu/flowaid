package com.flowaid.core.engine.adapter.component;

import com.flowaid.core.dsl.model.component.Description;
import com.flowaid.core.dsl.model.component.EndpointDeclaration;
import com.flowaid.core.engine.adapter.AdapterRegistry;
import com.flowaid.core.engine.adapter.TemplateAdapter;
import com.flowaid.core.engine.template.component.DelegatesData;
import com.flowaid.core.engine.template.component.EndpointData;
import com.flowaid.core.engine.template.component.ParameterData;
import com.flowaid.core.engine.util.StringUtils;

import java.util.List;

public class EndpointAdapter implements TemplateAdapter<EndpointDeclaration, EndpointData> {

    private final AdapterRegistry registry;
    private final ParameterAdapter parameterAdapter;
    private final TypeAdapter typeAdapter;
    private final DelegatesAdapter delegatesAdapter;

    public EndpointAdapter(AdapterRegistry registry) {
        this.registry = registry;
        this.parameterAdapter = registry.get(ParameterAdapter.class);
        this.typeAdapter = registry.get(TypeAdapter.class);
        this.delegatesAdapter = registry.get(DelegatesAdapter.class);
    }

    @Override
    public EndpointData adapt(String moduleName, EndpointDeclaration endpoint) {
        List<ParameterData> parameters = endpoint.parameterList().stream()
                .map(p -> parameterAdapter.adapt(moduleName, p))
                .toList();

        String description = endpoint.description()
                .map(Description::unquotedValue)
                .map(String::trim)
                .orElse(null);

        DelegatesData delegates = endpoint.delegates()
                .map(d -> delegatesAdapter.adapt(moduleName, d))
                .orElse(null);

        return new EndpointData(
                endpoint.identifier(),
                StringUtils.toTitleCase(endpoint.httpMethod()),
                endpoint.path().toString(),
                typeAdapter.adapt(moduleName, endpoint.returnType()),
                parameters,
                description,
                delegates
        );
    }
}