package com.flowaid.core.engine.adapter.component;

import com.flowaid.core.dsl.model.component.Parameter;
import com.flowaid.core.engine.adapter.AdapterRegistry;
import com.flowaid.core.engine.adapter.TemplateAdapter;
import com.flowaid.core.engine.template.component.ParameterData;

public class ParameterAdapter implements TemplateAdapter<Parameter, ParameterData> {

    private final AdapterRegistry registry;
    private final TypeAdapter typeAdapter;

    public ParameterAdapter(AdapterRegistry registry) {
        this.registry = registry;
        this.typeAdapter = registry.get(TypeAdapter.class);
    }

    @Override
    public ParameterData adapt(String moduleName, Parameter param) {
        return new ParameterData(
                param.identifier(),
                typeAdapter.adapt(moduleName, param.parameterType()),
                null
        );
    }
}