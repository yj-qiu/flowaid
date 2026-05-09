package com.flowaid.core.engine.adapter;

import com.flowaid.core.dsl.model.component.Description;
import com.flowaid.core.dsl.model.definition.ComponentFile;
import com.flowaid.core.engine.adapter.component.MethodAdapter;
import com.flowaid.core.engine.template.ComponentData;
import com.flowaid.core.engine.template.component.DependencyData;
import com.flowaid.core.engine.template.component.MethodData;
import com.flowaid.core.engine.util.DependencyCollector;
import com.flowaid.core.engine.util.ImportCollector;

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
                .map(Description::unquotedValue)
                .orElse(null);

        MethodAdapter methodAdapter = registry.get(MethodAdapter.class);
        List<MethodData> methods = component.methods().stream()
                .map(m -> methodAdapter.adapt(moduleName, m))
                .toList();

        List<DependencyData> dependencies = DependencyCollector.stream()
                .collectMethods(methods)
                .toList();

        List<String> imports = ImportCollector.stream()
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
}
