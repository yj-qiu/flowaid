package com.flowaid.core.engine.adapter;

import com.flowaid.core.dsl.model.definition.EntityFile;
import com.flowaid.core.engine.template.EntityData;
import com.flowaid.core.engine.template.component.FieldData;
import com.flowaid.core.engine.adapter.component.FieldDataAdapter;
import com.flowaid.core.engine.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

public class EntityAdapter implements TemplateAdapter<EntityFile, EntityData> {

    private final AdapterRegistry registry;

    public EntityAdapter(AdapterRegistry registry) {
        this.registry = registry;
    }

    @Override
    public EntityData adapt(String moduleName, EntityFile entity) {
        String basePackage = registry.config().basePackage();

        String packageName = basePackage + "." + moduleName + ".model";
        String className = entity.identifier();
        String tableName = StringUtils.toSnakeCase(entity.identifier());

        FieldDataAdapter fieldDataAdapter = registry.get(FieldDataAdapter.class);
        List<FieldData> fields = entity.entityBody().stream()
                .map(f -> fieldDataAdapter.adapt(moduleName, f))
                .toList();

        List<String> imports = collectImports(fields);

        return new EntityData(
                packageName,
                className,
                tableName,
                null,
                fields,
                imports
        );
    }

    private List<String> collectImports(List<FieldData> fields) {
        List<String> imports = new ArrayList<>();
        imports.add("lombok.Data");
        imports.add("java.time.LocalDateTime");
        for (FieldData field : fields) {
            String importPath = field.type().importPath();
            if (importPath != null && !imports.contains(importPath)) {
                imports.add(importPath);
            }
        }
        return imports;
    }
}
