package com.flowaid.core.engine.adapter;

import com.flowaid.core.dsl.model.component.Description;
import com.flowaid.core.dsl.model.definition.UtilFile;
import com.flowaid.core.engine.template.UtilData;
import com.flowaid.core.engine.template.component.MethodData;
import com.flowaid.core.engine.adapter.component.MethodAdapter;
import com.flowaid.core.engine.util.ImportCollector;

import java.util.List;

public class UtilAdapter implements TemplateAdapter<UtilFile, UtilData> {

    private final AdapterRegistry registry;

    public UtilAdapter(AdapterRegistry registry) {
        this.registry = registry;
    }

    @Override
    public UtilData adapt(String moduleName, UtilFile util) {
        String basePackage = registry.config().basePackage();

        String packageName = basePackage + "." + moduleName + ".util";
        String className = util.identifier();

        String description = util.description()
                .map(Description::unquotedValue)
                .orElse(null);

        MethodAdapter methodAdapter = registry.get(MethodAdapter.class);
        List<MethodData> methods = util.methods().stream()
                .map(m -> methodAdapter.adapt(moduleName, m))
                .toList();

        List<String> imports = ImportCollector.stream()
                .collectMethods(methods)
                .toList();

        return new UtilData(
                packageName,
                className,
                description,
                methods,
                imports
        );
    }
}
