package com.flowaid.core.engine.adapter;

import com.flowaid.core.dsl.model.component.Description;
import com.flowaid.core.dsl.model.definition.ServiceFile;
import com.flowaid.core.engine.template.ServiceImplData;
import com.flowaid.core.engine.template.component.DependencyData;
import com.flowaid.core.engine.template.component.MethodData;
import com.flowaid.core.engine.template.component.TypeData;
import com.flowaid.core.engine.adapter.component.MethodAdapter;
import com.flowaid.core.engine.util.DependencyCollector;
import com.flowaid.core.engine.util.ImportCollector;
import com.flowaid.core.engine.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

public class ServiceImplAdapter implements TemplateAdapter<ServiceFile, ServiceImplData> {

    private static final String SERVICE_IMPL_IMPORT = "com.baomidou.mybatisplus.extension.service.impl.ServiceImpl";

    private final AdapterRegistry registry;

    public ServiceImplAdapter(AdapterRegistry registry) {
        this.registry = registry;
    }

    @Override
    public ServiceImplData adapt(String moduleName, ServiceFile service) {
        String basePackage = registry.config().basePackage();

        String packageName = basePackage + "." + moduleName + ".service.impl";
        String serviceName = service.identifier();
        String baseName = StringUtils.removeSuffix(serviceName, "Service");
        String serviceNameImpl = baseName + "ServiceImpl";

        String description = service.description()
                .map(Description::unquotedValue)
                .orElse(null);

        String entityTypeName = baseName + "Entity";
        String entityImport = basePackage + "." + moduleName + ".model." + entityTypeName;
        String mapperTypeName = baseName + "Mapper";
        String mapperImport = basePackage + "." + moduleName + ".mapper." + mapperTypeName;

        String serviceImport = basePackage + "." + moduleName + ".service." + serviceName;

        TypeData extendsType = new TypeData(
                "ServiceImpl<" + mapperTypeName + ", " + entityTypeName + ">",
                SERVICE_IMPL_IMPORT
        );

        TypeData implementsType = new TypeData(
                serviceName,
                serviceImport
        );

        MethodAdapter methodAdapter = registry.get(MethodAdapter.class);
        List<MethodData> methods = service.methods().stream()
                .map(m -> methodAdapter.adapt(moduleName, m))
                .toList();

        List<DependencyData> dependencies = DependencyCollector.stream()
                .collectMethods(methods)
                .toList();

        List<String> imports = ImportCollector.stream()
                .collectMethods(methods)
                .collectDependencies(dependencies)
                .collectType(extendsType)
                .collectType(implementsType)
                .collect(entityImport, mapperImport)
                .toList();

        return new ServiceImplData(
                packageName,
                serviceName,
                serviceNameImpl,
                description,
                extendsType,
                implementsType,
                methods,
                imports,
                dependencies
        );
    }
}
