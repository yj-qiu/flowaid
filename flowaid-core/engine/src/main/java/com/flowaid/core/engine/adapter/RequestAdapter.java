package com.flowaid.core.engine.adapter;

import com.flowaid.core.dsl.model.definition.EntityFile;
import com.flowaid.core.engine.template.RequestData;
import com.flowaid.core.engine.template.component.FieldData;
import com.flowaid.core.engine.adapter.component.FieldDataAdapter;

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

        FieldDataAdapter fieldDataAdapter = registry.get(FieldDataAdapter.class);
        List<FieldData> fields = entity.entityBody().stream()
                .map(f -> fieldDataAdapter.adapt(moduleName, f))
                .toList();

        List<String> imports = collectImports(fields);

        return new RequestData(
                packageName,
                className,
                null,
                fields,
                imports
        );
    }

    private List<String> collectImports(List<FieldData> fields) {
        List<String> imports = new ArrayList<>();
        imports.add("lombok.Data");
        for (FieldData field : fields) {
            String importPath = field.type().importPath();
            if (importPath != null && !imports.contains(importPath)) {
                imports.add(importPath);
            }
        }
        return imports;
    }
}
