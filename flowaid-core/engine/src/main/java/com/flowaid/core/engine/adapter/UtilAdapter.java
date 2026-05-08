package com.flowaid.core.engine.adapter;

import com.flowaid.core.dsl.model.definition.UtilFile;
import com.flowaid.core.engine.template.UtilData;
import com.flowaid.core.engine.template.component.MethodData;
import com.flowaid.core.engine.adapter.component.MethodDataAdapter;
import com.flowaid.core.engine.util.ImportsCollector;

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
                .map(d -> d.unquotedValue())
                .orElse(null);

        MethodDataAdapter methodDataAdapter = registry.get(MethodDataAdapter.class);
        List<MethodData> methods = util.methods().stream()
                .map(m -> methodDataAdapter.adapt(moduleName, m))
                .toList();

        List<String> imports = ImportsCollector.stream()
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
