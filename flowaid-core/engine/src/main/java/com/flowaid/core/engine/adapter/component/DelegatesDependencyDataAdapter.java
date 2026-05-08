package com.flowaid.core.engine.adapter.component;

import com.flowaid.core.dsl.model.component.Delegates;
import com.flowaid.core.engine.adapter.AdapterRegistry;
import com.flowaid.core.engine.adapter.TemplateAdapter;
import com.flowaid.core.engine.template.component.DependencyData;
import com.flowaid.core.engine.template.component.TypeData;
import com.flowaid.core.engine.util.StringUtils;

public class DelegatesDependencyDataAdapter implements TemplateAdapter<Delegates, DependencyData> {

    private final AdapterRegistry registry;

    public DelegatesDependencyDataAdapter(AdapterRegistry registry) {
        this.registry = registry;
    }

    @Override
    public DependencyData adapt(String moduleName, Delegates delegates) {
        String serviceName = delegates.service().rawText();

        String basePackage = registry.config().basePackage();
        String importPath = basePackage + "." + moduleName + ".service." + serviceName;

        TypeData typeData = new TypeData(serviceName, importPath);
        String variableName = StringUtils.toCamelCase(serviceName);
        return new DependencyData(typeData, variableName);
    }
}
