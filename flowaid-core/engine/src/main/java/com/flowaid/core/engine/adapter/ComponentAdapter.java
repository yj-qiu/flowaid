package com.flowaid.core.engine.adapter;

import com.flowaid.core.dsl.model.definition.ComponentFile;
import com.flowaid.core.engine.adapter.component.CallReferenceDependencyDataAdapter;
import com.flowaid.core.engine.adapter.component.MethodDataAdapter;
import com.flowaid.core.engine.template.ComponentData;
import com.flowaid.core.engine.template.component.DependencyData;
import com.flowaid.core.engine.template.component.MethodData;
import com.flowaid.core.engine.util.ImportsCollector;

import java.util.ArrayList;
import java.util.List;

public class ComponentAdapter implements TemplateAdapter<ComponentFile, ComponentData> {

    private final AdapterRegistry registry;

    public ComponentAdapter(AdapterRegistry registry) {
        this.registry = registry;
    }

    @Override
    public ComponentData adapt(String moduleName, ComponentFile component) {
        String basePackage = registry.config().basePackage();

        String packageName = basePackage + "." + moduleName + ".component";
        String className = component.identifier();

        String description = component.description()
                .map(d -> d.unquotedValue())
                .orElse(null);

        MethodDataAdapter methodDataAdapter = registry.get(MethodDataAdapter.class);
        List<MethodData> methods = component.methods().stream()
                .map(m -> methodDataAdapter.adapt(moduleName, m))
                .toList();

        List<DependencyData> dependencies = collectDependencies(moduleName, component);
        List<String> imports = ImportsCollector.stream()
                .collectMethods(methods)
                .collectDependencies(dependencies)
                .toList();

        return new ComponentData(
                packageName,
                className,
                description,
                methods,
                dependencies,
                imports
        );
    }

    private List<DependencyData> collectDependencies(String moduleName, ComponentFile component) {
        List<DependencyData> dependencies = new ArrayList<>();
        CallReferenceDependencyDataAdapter dependencyAdapter = registry.get(CallReferenceDependencyDataAdapter.class);
        for (var dep : component.dependencies()) {
            DependencyData dependency = dependencyAdapter.adapt(moduleName, dep);
            if (!dependencies.contains(dependency)) {
                dependencies.add(dependency);
            }
        }
        return dependencies;
    }
}
