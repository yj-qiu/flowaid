package com.flowaid.core.engine.adapter;

import com.flowaid.core.dsl.model.definition.EntityFile;
import com.flowaid.core.engine.template.RequestData;
import com.flowaid.core.engine.template.component.FieldData;
import com.flowaid.core.engine.adapter.component.FieldAdapter;
import com.flowaid.core.engine.util.ImportCollector;

import java.util.ArrayList;
import java.util.List;

public class RequestAdapter implements TemplateAdapter<EntityFile, RequestData> {

    private final AdapterRegistry registry;

    public RequestAdapter(AdapterRegistry registry) {
        this.registry = registry;
    }

    @Override
    public RequestData adapt(String moduleName, EntityFile entity) {
        String basePackage = registry.config().basePackage();

        String packageName = basePackage + "." + moduleName + ".model.request";
        String className = entity.identifier();

        FieldAdapter fieldAdapter = registry.get(FieldAdapter.class);
        List<FieldData> fields = entity.entityBody().stream()
                .map(f -> fieldAdapter.adapt(moduleName, f))
                .toList();

        List<String> imports = ImportCollector.stream()
                .collectFields(fields)
                .toList();

        return new RequestData(
                packageName,
                className,
                null,
                fields,
                imports
        );
    }
}
