package com.flowaid.core.engine.adapter;

import com.flowaid.core.dsl.model.component.Description;
import com.flowaid.core.dsl.model.definition.ControllerFile;
import com.flowaid.core.engine.template.ControllerData;
import com.flowaid.core.engine.template.component.DependencyData;
import com.flowaid.core.engine.template.component.EndpointData;
import com.flowaid.core.engine.adapter.component.EndpointAdapter;
import com.flowaid.core.engine.util.DependencyCollector;
import com.flowaid.core.engine.util.ImportCollector;

import java.util.List;

public class ControllerAdapter implements TemplateAdapter<ControllerFile, ControllerData> {

    private final AdapterRegistry registry;
    private final EndpointAdapter endpointAdapter;

    public ControllerAdapter(AdapterRegistry registry) {
        this.registry = registry;
        this.endpointAdapter = new EndpointAdapter(registry);
    }

    @Override
    public ControllerData adapt(String moduleName, ControllerFile controller) {
        String basePackage = registry.config().basePackage();
        String className = controller.identifier();
        String packageName = basePackage + "." + moduleName + ".controller";

        String basePath = controller.basePath().toString();

        String description = controller.description()
                .map(Description::unquotedValue)
                .orElse(null);

        List<EndpointData> endpoints = controller.endpoints().stream()
                .map(e -> endpointAdapter.adapt(moduleName, e))
                .toList();

        List<DependencyData> dependencies = DependencyCollector.stream()
                .collectEndpoints(endpoints)
                .toList();

        List<String> imports = ImportCollector.stream()
                .collectEndpoints(endpoints)
                .collectDependencies(dependencies)
                .collect(basePackage + ".common.util.R")
                .toList();

        return new ControllerData(
                className,
                packageName,
                className,
                basePath,
                description,
                endpoints,
                imports,
                dependencies
        );
    }
}