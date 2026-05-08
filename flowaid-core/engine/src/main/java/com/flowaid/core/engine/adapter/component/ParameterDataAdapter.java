package com.flowaid.core.engine.adapter.component;

import com.flowaid.core.dsl.model.component.Parameter;
import com.flowaid.core.engine.adapter.AdapterRegistry;
import com.flowaid.core.engine.adapter.TemplateAdapter;
import com.flowaid.core.engine.template.component.ParameterData;

public class ParameterDataAdapter implements TemplateAdapter<Parameter, ParameterData> {

    private final AdapterRegistry registry;
    private final TypeDataAdapter typeDataAdapter;

    public ParameterDataAdapter(AdapterRegistry registry) {
        this.registry = registry;
        this.typeDataAdapter = registry.get(TypeDataAdapter.class);
    }

    @Override
    public ParameterData adapt(String moduleName, Parameter param) {
        return new ParameterData(
                param.identifier(),
                typeDataAdapter.adapt(moduleName, param.parameterType()),
                null
        );
    }
}