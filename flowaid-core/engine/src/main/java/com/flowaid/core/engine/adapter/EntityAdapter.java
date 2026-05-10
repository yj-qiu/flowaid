package com.flowaid.core.engine.adapter;

import com.flowaid.core.dsl.model.definition.EntityFile;
import com.flowaid.core.engine.template.EntityData;
import com.flowaid.core.engine.template.component.FieldData;
import com.flowaid.core.engine.adapter.component.FieldAdapter;
import com.flowaid.core.engine.util.ImportCollector;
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
        // TODO: 如果 entity.identifier() 是匿名内联提升后的 hash（如 order$12345），
        //       需要根据 EntityFile 中记录的 promotedFrom 字段重新生成语义化名称
        String basePackage = registry.config().basePackage();
        String packageName = basePackage + "." + moduleName + ".model";
        String className = entity.identifier();
        String tableName = StringUtils.toSnakeCase(entity.identifier());

        FieldAdapter fieldAdapter = registry.get(FieldAdapter.class);
        List<FieldData> fields = entity.entityBody().stream()
                .map(f -> fieldAdapter.adapt(moduleName, f))
                .toList();

        String baseEntityImport = basePackage + ".common.model.BaseEntity";
        List<String> imports = ImportCollector.stream()
                .collectFields(fields)
                .collect(baseEntityImport)
                .toList();

        return new EntityData(
                packageName,
                className,
                tableName,
                null,
                fields,
                imports
        );
    }
}
