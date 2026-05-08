package com.flowaid.core.engine.adapter.component;

import com.flowaid.core.dsl.model.component.Description;
import com.flowaid.core.dsl.model.component.EndpointDeclaration;
import com.flowaid.core.engine.adapter.AdapterRegistry;
import com.flowaid.core.engine.adapter.TemplateAdapter;
import com.flowaid.core.engine.template.component.DelegatesData;
import com.flowaid.core.engine.template.component.EndpointData;
import com.flowaid.core.engine.template.component.ParameterData;
import com.flowaid.core.engine.template.component.TypeData;
import com.flowaid.core.engine.util.StringUtils;

import java.util.List;

public class EndpointDataAdapter implements TemplateAdapter<EndpointDeclaration, EndpointData> {

    private final AdapterRegistry registry;
    private final ParameterDataAdapter parameterDataAdapter;
    private final TypeDataAdapter typeDataAdapter;
    private final DelegatesDataAdapter delegatesDataAdapter;

    public EndpointDataAdapter(AdapterRegistry registry) {
        this.registry = registry;
        this.parameterDataAdapter = registry.get(ParameterDataAdapter.class);
        this.typeDataAdapter = registry.get(TypeDataAdapter.class);
        this.delegatesDataAdapter = registry.get(DelegatesDataAdapter.class);
    }

    @Override
    public EndpointData adapt(String moduleName, EndpointDeclaration endpoint) {
        List<ParameterData> parameters = endpoint.parameterList().stream()
                .map(p -> parameterDataAdapter.adapt(moduleName, p))
                .toList();

        String description = endpoint.description()
                .map(Description::unquotedValue)
                .map(String::trim)
                .orElse(null);

        DelegatesData delegates = endpoint.delegates()
                .map(d -> delegatesDataAdapter.adapt(moduleName, d))
                .orElse(null);

        return new EndpointData(
                endpoint.identifier(),
                StringUtils.toTitleCase(endpoint.httpMethod()),
                endpoint.path().toString(),
                typeDataAdapter.adapt(moduleName, endpoint.returnType()),
                parameters,
                description,
                delegates
        );
    }
}