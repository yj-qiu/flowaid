package com.flowaid.core.engine.adapter;

import com.flowaid.core.dsl.model.component.Description;
import com.flowaid.core.dsl.model.definition.ServiceFile;
import com.flowaid.core.engine.template.ServiceData;
import com.flowaid.core.engine.template.component.MethodData;
import com.flowaid.core.engine.template.component.TypeData;
import com.flowaid.core.engine.adapter.component.MethodAdapter;
import com.flowaid.core.engine.util.ImportCollector;
import com.flowaid.core.engine.util.StringUtils;

import java.util.List;

public class ServiceAdapter implements TemplateAdapter<ServiceFile, ServiceData> {

    private static final String ISERVICE_IMPORT = "com.baomidou.mybatisplus.extension.service.IService";

    private final AdapterRegistry registry;
    private final MethodAdapter methodAdapter;

    public ServiceAdapter(AdapterRegistry registry) {
        this.registry = registry;
        this.methodAdapter = registry.get(MethodAdapter.class);
    }

    @Override
    public ServiceData adapt(String moduleName, ServiceFile service) {
        String basePackage = registry.config().basePackage();
        String packageName = basePackage + "." + moduleName + ".service";
        String className = service.identifier();

        String description = service.description()
                .map(Description::unquotedValue)
                .orElse(null);

        String baseName = StringUtils.removeSuffix(service.identifier(), "Service");
        String entityTypeName = baseName + "Entity";
        String entityImport = basePackage + "." + moduleName + ".model." + entityTypeName;
        String mapperTypeName = baseName + "Mapper";
        String mapperImport = basePackage + "." + moduleName + ".mapper." + mapperTypeName;

        TypeData entityType = new TypeData(
                entityTypeName,
                entityImport
        );

        TypeData extendsType = new TypeData(
                "IService<" + entityTypeName + ">",
                ISERVICE_IMPORT
        );

        List<MethodData> methods = service.methods().stream()
                .map(m -> methodAdapter.adapt(moduleName, m))
                .toList();

        List<String> imports = ImportCollector.stream()
                .collectMethods(methods)
                .collectType(extendsType)
                .collectType(entityType)
                .collect(mapperImport)
                .toList();

        return new ServiceData(
                packageName,
                className,
                description,
                extendsType,
                entityType,
                methods,
                imports
        );
    }
}
