package com.flowaid.core.engine.adapter;

import com.flowaid.core.dsl.model.definition.EntityFile;
import com.flowaid.core.engine.template.MapperData;
import com.flowaid.core.engine.template.component.FieldData;
import com.flowaid.core.engine.template.component.TypeData;
import com.flowaid.core.engine.util.ImportCollector;
import com.flowaid.core.engine.adapter.component.FieldAdapter;

import java.util.List;

public class MapperAdapter implements TemplateAdapter<EntityFile, MapperData> {

    private final AdapterRegistry registry;
    private final FieldAdapter fieldAdapter;

    public MapperAdapter(AdapterRegistry registry) {
        this.registry = registry;
        this.fieldAdapter = registry.get(FieldAdapter.class);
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

        List<FieldData> fields = entity.entityBody().stream()
                .map(f -> fieldAdapter.adapt(moduleName, f))
                .toList();

        List<String> imports = ImportCollector.stream()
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
