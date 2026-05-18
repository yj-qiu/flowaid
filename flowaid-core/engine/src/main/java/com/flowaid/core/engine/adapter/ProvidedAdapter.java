package com.flowaid.core.engine.adapter;

import com.flowaid.core.engine.template.ProvidedData;

public class ProvidedAdapter implements TemplateAdapter<String, ProvidedData> {

    private final AdapterRegistry registry;

    public ProvidedAdapter(AdapterRegistry registry) {
        this.registry = registry;
    }

    @Override
    public ProvidedData adapt(String moduleName, String templateName) {
        return new ProvidedData(templateName, registry.config().basePackage());
    }
}
