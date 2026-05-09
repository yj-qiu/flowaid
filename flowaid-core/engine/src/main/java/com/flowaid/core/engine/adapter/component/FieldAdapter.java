package com.flowaid.core.engine.adapter.component;

import com.flowaid.core.dsl.model.component.FieldDeclaration;
import com.flowaid.core.dsl.model.component.Literal;
import com.flowaid.core.engine.adapter.AdapterRegistry;
import com.flowaid.core.engine.adapter.TemplateAdapter;
import com.flowaid.core.engine.template.component.FieldData;
import com.flowaid.core.engine.util.StringUtils;

public class FieldAdapter implements TemplateAdapter<FieldDeclaration, FieldData> {

    private final AdapterRegistry registry;
    private final TypeAdapter typeAdapter;

    public FieldAdapter(AdapterRegistry registry) {
        this.registry = registry;
        this.typeAdapter = registry.get(TypeAdapter.class);
    }

    @Override
    public FieldData adapt(String moduleName, FieldDeclaration field) {
        String columnName = StringUtils.toSnakeCase(field.identifier());
        String defaultValue = field.defaultValue()
                .map(Literal::unquotedValue)
                .orElse(null);

        return new FieldData(
                field.identifier(),
                typeAdapter.adapt(moduleName, field.type()),
                columnName,
                null,
                defaultValue
        );
    }
}
