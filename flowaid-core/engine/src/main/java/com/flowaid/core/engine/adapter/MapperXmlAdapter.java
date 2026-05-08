package com.flowaid.core.engine.adapter;

import com.flowaid.core.dsl.model.definition.EntityFile;
import com.flowaid.core.engine.template.MapperXmlData;
import com.flowaid.core.engine.template.component.FieldData;
import com.flowaid.core.engine.template.component.TypeData;
import com.flowaid.core.engine.adapter.component.FieldDataAdapter;
import com.flowaid.core.engine.util.StringUtils;

import java.util.List;

public class MapperXmlAdapter implements TemplateAdapter<EntityFile, MapperXmlData> {

    private final AdapterRegistry registry;

    public MapperXmlAdapter(AdapterRegistry registry) {
        this.registry = registry;
    }

    @Override
    public MapperXmlData adapt(String moduleName, EntityFile entity) {
        String basePackage = registry.config().basePackage();

        String baseName = entity.identifier();
        String entityTypeName = baseName + "Entity";
        String className = baseName + "Mapper";

        String namespace = basePackage + "." + moduleName + ".mapper." + className;

        TypeData entityType = new TypeData(
                entityTypeName,
                basePackage + "." + moduleName + ".model." + entityTypeName
        );

        String idColumn = entity.entityBody().isEmpty() ? null
                : StringUtils.toSnakeCase(entity.entityBody().get(0).identifier());

        FieldDataAdapter fieldDataAdapter = registry.get(FieldDataAdapter.class);
        List<FieldData> fields = entity.entityBody().stream()
                .map(f -> fieldDataAdapter.adapt(moduleName, f))
                .toList();

        return new MapperXmlData(
                namespace,
                entityType,
                idColumn,
                fields
        );
    }
}
