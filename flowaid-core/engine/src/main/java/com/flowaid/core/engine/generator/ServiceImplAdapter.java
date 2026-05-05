package com.flowaid.core.engine.generator;

import com.flowaid.core.dsl.model.component.*;
import com.flowaid.core.dsl.model.definition.ServiceFile;
import com.flowaid.core.dsl.model.type.*;
import com.flowaid.core.engine.template.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ServiceImplAdapter {

    private final String basePackage;
    private final String moduleName;

    public ServiceImplAdapter(String basePackage, String moduleName) {
        this.basePackage = basePackage;
        this.moduleName = moduleName;
    }

    public ServiceImplData adapt(ServiceFile service) {
        var methods = service.methods().stream().map(this::adaptMethod).toList();
        var dependencies = collectDependencies(service);

        return new ServiceImplData(
            basePackage + "." + moduleName + ".service",
            service.identifier(),
            service.identifier() + "Impl",
            service.description().map(Description::unquotedValue).map(String::trim).orElse(null),
            methods,
            collectImports(methods, dependencies),
            dependencies
        );
    }

    private MethodData adaptMethod(MethodDeclaration method) {
        return new MethodData(
            method.identifier(),
            adaptType(method.returnType()),
            method.description().map(Description::unquotedValue).map(String::trim).orElse(null),
            method.business().map(Business::unquotedValue).map(String::trim).orElse(null),
            method.parameterList().stream().map(this::adaptParameter).toList()
        );
    }

    private ParameterData adaptParameter(Parameter param) {
        return new ParameterData(
            param.identifier(),
            adaptType(param.parameterType())
        );
    }

    private TypeData adaptType(Type type) {
        String typeName = type.getTypeName();
        String importPath = buildImportPath(type);
        return new TypeData(typeName, importPath);
    }

    private List<DependencyData> collectDependencies(ServiceFile service) {
        Set<String> calledServices = new HashSet<>();

        for (MethodDeclaration method : service.methods()) {
            for (CallReference call : method.callReferenceList()) {
                String serviceName = call.file().rawText();
                String targetModule = moduleName;
                if (call.module() != null && call.module().isResolved()) {
                    targetModule = call.module().rawText();
                }
                calledServices.add(targetModule + "." + serviceName);
            }
        }

        List<DependencyData> dependencies = new ArrayList<>();
        for (String serviceRef : calledServices) {
            String[] parts = serviceRef.split("\\.");
            String svcModule = parts[0];
            String svcName = parts[1];
            String importPath = basePackage + "." + svcModule + ".service." + svcName;
            String variableName = Character.toLowerCase(svcName.charAt(0)) + svcName.substring(1);
            dependencies.add(new DependencyData(svcName, variableName, importPath));
        }

        return dependencies;
    }

    private String getEntityPackageSuffix(String typeName) {
        if (typeName.endsWith("Request")) {
            return ".entity.request";
        }
        if (typeName.endsWith("Response")) {
            return ".entity.response";
        }
        return ".entity";
    }

    private String buildImportPath(Type type) {
        if (type == null) {
            return null;
        }

        String typeName = type.getTypeName();

        if (type instanceof EntityType entityType) {
            return basePackage + "." + moduleName + getEntityPackageSuffix(typeName) + "." + typeName;
        }

        if (type instanceof EnumType enumType) {
            return basePackage + "." + moduleName + getEntityPackageSuffix(typeName) + "." + typeName;
        }

        if (type instanceof ListSetType) {
            return null;
        }

        if (type instanceof MapType) {
            return null;
        }

        if (isPrimitiveType(typeName)) {
            return null;
        }

        if (typeName.contains(".")) {
            return typeName;
        }

        return basePackage + "." + moduleName + getEntityPackageSuffix(typeName) + "." + typeName;
    }

    private List<String> collectImports(List<MethodData> methods, List<DependencyData> dependencies) {
        Set<String> imports = new HashSet<>();
        imports.add("org.springframework.stereotype.Service");
        imports.add("org.springframework.beans.factory.annotation.Autowired");

        for (MethodData method : methods) {
            collectImport(imports, method.returnType());
            for (ParameterData param : method.parameters()) {
                collectImport(imports, param.type());
            }
        }

        for (DependencyData dep : dependencies) {
            if (dep.importPath() != null) {
                imports.add(dep.importPath());
            }
        }

        List<String> sortedImports = new ArrayList<>(imports);
        sortedImports.sort(Comparator.naturalOrder());
        return sortedImports;
    }

    private void collectImport(Set<String> imports, TypeData typeData) {
        if (typeData == null) {
            return;
        }

        String typeName = typeData.typeName();

        if (typeName.contains("List<")) {
            imports.add("java.util.List");
        }
        if (typeName.contains("Set<")) {
            imports.add("java.util.Set");
        }
        if (typeName.contains("Map<")) {
            imports.add("java.util.Map");
        }

        String importPath = typeData.importPath();
        if (importPath != null && !importPath.startsWith("java.")) {
            imports.add(importPath);
        }
    }

    private boolean isPrimitiveType(String typeName) {
        return switch (typeName) {
            case "String", "Integer", "Long", "Boolean", "Double", "Float",
                 "Byte", "Short", "Character", "void", "Object" -> true;
            default -> typeName.startsWith("java.");
        };
    }
}