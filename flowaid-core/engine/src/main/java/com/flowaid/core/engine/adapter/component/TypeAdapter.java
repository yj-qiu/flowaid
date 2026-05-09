package com.flowaid.core.engine.adapter.component;

import com.flowaid.core.dsl.model.type.*;
import com.flowaid.core.engine.FileType;
import com.flowaid.core.engine.adapter.AdapterRegistry;
import com.flowaid.core.engine.adapter.TemplateAdapter;
import com.flowaid.core.engine.template.component.TypeData;
import com.flowaid.core.engine.util.StringUtils;

public class TypeAdapter implements TemplateAdapter<Type, TypeData> {

    private final AdapterRegistry registry;

    public TypeAdapter(AdapterRegistry registry) {
        this.registry = registry;
    }

    @Override
    public TypeData adapt(String moduleName, Type type) {
        String basePackage = registry.config().basePackage();
        String typeName = type.getTypeName();
        String importPath = buildImportPath(type, basePackage, moduleName);
        return new TypeData(typeName, importPath);
    }

    private String buildImportPath(Type type, String basePackage, String moduleName) {
        if (type == null) {
            return null;
        }

        String typeName = type.getTypeName();

        if (type instanceof PrimitiveType || type instanceof VoidType || type instanceof WildcardType) {
            return null;
        }

        if (type instanceof ListSetType || type instanceof MapType) {
            return null;
        }

        if (type instanceof EnumType) {
            return basePackage + "." + moduleName + ".model.enums." + typeName;
        }

        if (type instanceof EntityType) {
            String subPackage = resolveEntitySubPackage(typeName);
            if (subPackage == null || subPackage.isEmpty()) {
                return basePackage + "." + moduleName + ".model." + typeName;
            }
            return basePackage + "." + moduleName + ".model." + subPackage + "." + typeName;
        }

        if (typeName.contains(".")) {
            return typeName;
        }

        return basePackage + "." + moduleName + ".model." + typeName;
    }

    private String resolveEntitySubPackage(String typeName) {
        FileType fileType = StringUtils.resolveFileType(typeName);
        if (fileType == null) {
            return "";
        }
        return switch (fileType) {
            case REQUEST -> "request";
            case RESPONSE -> "response";
            default -> "";
        };
    }
}
