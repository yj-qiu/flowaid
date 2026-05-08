package com.flowaid.core.engine.adapter;

import com.flowaid.core.dsl.model.definition.EntityFile;
import com.flowaid.core.engine.template.MapperData;
import com.flowaid.core.engine.template.component.FieldData;
import com.flowaid.core.engine.template.component.TypeData;
import com.flowaid.core.engine.util.ImportsCollector;
import com.flowaid.core.engine.adapter.component.FieldDataAdapter;

import java.util.List;

public class MapperAdapter implements TemplateAdapter<EntityFile, MapperData> {

    private final AdapterRegistry registry;

    public MapperAdapter(AdapterRegistry registry) {
        this.registry = registry;
    }

    @Override
    public MapperData adapt(String moduleName, EntityFile entity) {
        String basePackage = registry.config().basePackage();

        String baseName = entity.identifier();
        String entityTypeName = baseName + "Entity";
        String className = baseName + "Mapper";

        String packageName = basePackage + "." + moduleName + ".mapper";
        String namespace = packageName + "." + className;

        TypeData entityType = new TypeData(
                entityTypeName,
                basePackage + "." + moduleName + ".model." + entityTypeName
        );

        FieldDataAdapter fieldDataAdapter = registry.get(FieldDataAdapter.class);
        List<FieldData> fields = entity.entityBody().stream()
                .map(f -> fieldDataAdapter.adapt(moduleName, f))
                .toList();

        List<String> imports = ImportsCollector.stream()
                .collectType(entityType)
                .toList();

        return new MapperData(
                packageName,
                className,
                namespace,
                entityType,
                fields,
                imports
        );
    }
}
