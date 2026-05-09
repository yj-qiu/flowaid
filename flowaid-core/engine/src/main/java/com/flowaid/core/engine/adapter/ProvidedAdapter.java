package com.flowaid.core.engine.adapter;

import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.engine.template.ProvidedData;

public class ProvidedAdapter implements TemplateAdapter<Node, ProvidedData> {

    private final AdapterRegistry registry;

    public ProvidedAdapter(AdapterRegistry registry) {
        this.registry = registry;
    }

    @Override
    public ProvidedData adapt(String moduleName, Node source) {
        return new ProvidedData(registry.config().basePackage());
    }
}
