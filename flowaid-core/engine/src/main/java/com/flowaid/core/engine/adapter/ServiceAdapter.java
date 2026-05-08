package com.flowaid.core.engine.adapter;

import com.flowaid.core.dsl.model.definition.ServiceFile;
import com.flowaid.core.engine.template.ServiceData;
import com.flowaid.core.engine.template.component.MethodData;
import com.flowaid.core.engine.template.component.TypeData;
import com.flowaid.core.engine.adapter.component.MethodDataAdapter;
import com.flowaid.core.engine.util.ImportsCollector;
import com.flowaid.core.engine.util.StringUtils;

import java.util.List;

public class ServiceAdapter implements TemplateAdapter<ServiceFile, ServiceData> {

    private static final String ISERVICE_IMPORT = "com.baomidou.mybatisplus.extension.service.IService";

    private final AdapterRegistry registry;

    public ServiceAdapter(AdapterRegistry registry) {
        this.registry = registry;
    }

    @Override
    public ServiceData adapt(String moduleName, ServiceFile service) {
        String basePackage = registry.config().basePackage();

        String packageName = basePackage + "." + moduleName + ".service";
        String className = service.identifier();

        String description = service.description()
                .map(d -> d.unquotedValue())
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

        MethodDataAdapter methodDataAdapter = registry.get(MethodDataAdapter.class);
        List<MethodData> methods = service.methods().stream()
                .map(m -> methodDataAdapter.adapt(moduleName, m))
                .toList();

        List<String> imports = ImportsCollector.stream()
                .collectMethods(methods)
                .collect(ISERVICE_IMPORT, entityImport, mapperImport)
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
