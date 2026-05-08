package com.flowaid.core.engine.adapter;

import com.flowaid.core.dsl.model.definition.ControllerFile;
import com.flowaid.core.engine.template.ControllerData;
import com.flowaid.core.engine.template.component.DelegatesData;
import com.flowaid.core.engine.template.component.DependencyData;
import com.flowaid.core.engine.template.component.EndpointData;
import com.flowaid.core.engine.template.component.ParameterData;
import com.flowaid.core.engine.adapter.component.EndpointDataAdapter;
import com.flowaid.core.engine.util.ImportsCollector;

import java.util.ArrayList;
import java.util.List;

public class ControllerAdapter implements TemplateAdapter<ControllerFile, ControllerData> {

    private final AdapterRegistry registry;

    public ControllerAdapter(AdapterRegistry registry) {
        this.registry = registry;
    }

    @Override
    public ControllerData adapt(String moduleName, ControllerFile controller) {
        String basePackage = registry.config().basePackage();

        String identifier = controller.identifier();
        String className = identifier;
        String packageName = basePackage + "." + moduleName + ".controller";
        String basePath = controller.basePath().toString();

        String description = controller.description()
                .map(d -> d.unquotedValue())
                .orElse(null);

        EndpointDataAdapter endpointDataAdapter = registry.get(EndpointDataAdapter.class);
        List<EndpointData> endpoints = controller.endpoints().stream()
                .map(e -> endpointDataAdapter.adapt(moduleName, e))
                .toList();

        List<DependencyData> dependencies = collectDependencies(endpoints);

        List<String> imports = ImportsCollector.stream()
                .collectDependencies(dependencies)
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

    private List<DependencyData> collectDependencies(List<EndpointData> endpoints) {
        List<DependencyData> dependencies = new ArrayList<>();
        for (EndpointData endpoint : endpoints) {
            DelegatesData delegates = endpoint.delegates();
            if (delegates != null) {
                DependencyData dependency = delegates.dependency();
                if (!dependencies.contains(dependency)) {
                    dependencies.add(dependency);
                }
            }
        }
        return dependencies;
    }
}