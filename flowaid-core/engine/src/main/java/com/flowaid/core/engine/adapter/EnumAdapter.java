package com.flowaid.core.engine.adapter;

import com.flowaid.core.dsl.model.definition.EnumFile;
import com.flowaid.core.engine.template.EnumData;

import java.util.Collections;
import java.util.List;

public class EnumAdapter implements TemplateAdapter<EnumFile, EnumData> {

    private final AdapterRegistry registry;

    public EnumAdapter(AdapterRegistry registry) {
        this.registry = registry;
    }

    @Override
    public EnumData adapt(String moduleName, EnumFile enumFile) {
        // TODO: 如果 enumFile.identifier() 是匿名内联提升后的 hash，
        //       需要根据 EnumFile 中记录的 promotedFrom 字段重新生成语义化名称
        String basePackage = registry.config().basePackage();

        String packageName = basePackage + "." + moduleName + ".model.enums";
        String className = enumFile.identifier();

        List<String> values = enumFile.enumBody();

        return new EnumData(
                packageName,
                className,
                null,
                values,
                Collections.emptyList()
        );
    }
}
