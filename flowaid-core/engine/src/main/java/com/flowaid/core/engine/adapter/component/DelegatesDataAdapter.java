package com.flowaid.core.engine.adapter.component;

import com.flowaid.core.dsl.model.component.Delegates;
import com.flowaid.core.engine.adapter.AdapterRegistry;
import com.flowaid.core.engine.adapter.TemplateAdapter;
import com.flowaid.core.engine.template.component.DelegatesData;

public class DelegatesDataAdapter implements TemplateAdapter<Delegates, DelegatesData> {

    private final AdapterRegistry registry;
    private final DelegatesDependencyAdapter dependencyAdapter;

    public DelegatesDataAdapter(AdapterRegistry registry) {
        this.registry = registry;
        this.dependencyAdapter = registry.get(DelegatesDependencyAdapter.class);
    }

    @Override
    public DelegatesData adapt(String moduleName, Delegates delegates) {
        var dependency = dependencyAdapter.adapt(moduleName, delegates);

        String serviceName = delegates.service().rawText();
        String methodName = delegates.method().rawText();

        return new DelegatesData(dependency, serviceName, methodName);
    }
}