package com.flowaid.core.engine.adapter;

import com.flowaid.core.dsl.model.definition.ServiceFile;
import com.flowaid.core.engine.template.ServiceImplData;
import com.flowaid.core.engine.template.component.DependencyData;
import com.flowaid.core.engine.template.component.MethodData;
import com.flowaid.core.engine.template.component.TypeData;
import com.flowaid.core.engine.adapter.component.MethodDataAdapter;
import com.flowaid.core.engine.util.ImportsCollector;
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
                .map(d -> d.unquotedValue())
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

        MethodDataAdapter methodDataAdapter = registry.get(MethodDataAdapter.class);
        List<MethodData> methods = service.methods().stream()
                .map(m -> methodDataAdapter.adapt(moduleName, m))
                .toList();

        List<String> imports = ImportsCollector.stream()
                .collectMethods(methods)
                .collect(SERVICE_IMPL_IMPORT, entityImport, mapperImport, serviceImport)
                .toList();

        List<DependencyData> dependencies = new ArrayList<>();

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
