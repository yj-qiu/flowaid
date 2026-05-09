package com.flowaid.core.engine.adapter.component;

import com.flowaid.core.dsl.model.component.Delegates;
import com.flowaid.core.engine.adapter.AdapterRegistry;
import com.flowaid.core.engine.adapter.TemplateAdapter;
import com.flowaid.core.engine.template.component.DelegatesData;
import com.flowaid.core.engine.template.component.DependencyData;

public class DelegatesAdapter implements TemplateAdapter<Delegates, DelegatesData> {

    private final AdapterRegistry registry;
    private final DelegatesDependencyAdapter dependencyAdapter;

    public DelegatesAdapter(AdapterRegistry registry) {
        this.registry = registry;
        this.dependencyAdapter = registry.get(DelegatesDependencyAdapter.class);
    }

    @Override
    public DelegatesData adapt(String moduleName, Delegates delegates) {
        DependencyData dependency = dependencyAdapter.adapt(moduleName, delegates);

        String serviceName = delegates.service().rawText();
        String methodName = delegates.method().rawText();

        return new DelegatesData(methodName, serviceName, dependency);
    }
}