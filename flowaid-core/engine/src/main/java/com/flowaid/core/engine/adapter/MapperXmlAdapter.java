package com.flowaid.core.engine.adapter;

import com.flowaid.core.dsl.model.definition.EntityFile;
import com.flowaid.core.engine.template.MapperXmlData;
import com.flowaid.core.engine.template.component.FieldData;
import com.flowaid.core.engine.template.component.TypeData;
import com.flowaid.core.engine.adapter.component.FieldAdapter;

import java.util.List;

public class MapperXmlAdapter implements TemplateAdapter<EntityFile, MapperXmlData> {

    private final AdapterRegistry registry;
    private final FieldAdapter fieldAdapter;

    public MapperXmlAdapter(AdapterRegistry registry) {
        this.registry = registry;
        this.fieldAdapter = registry.get(FieldAdapter.class);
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

        List<FieldData> fields = entity.entityBody().stream()
                .map(f -> fieldAdapter.adapt(moduleName, f))
                .toList();

        return new MapperXmlData(
                namespace,
                entityType,
                fields
        );
    }
}
