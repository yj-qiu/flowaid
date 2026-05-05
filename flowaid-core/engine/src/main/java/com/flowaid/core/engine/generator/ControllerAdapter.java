package com.flowaid.core.engine.generator;

import com.flowaid.core.dsl.model.component.*;
import com.flowaid.core.dsl.model.definition.ControllerFile;
import com.flowaid.core.dsl.model.type.*;
import com.flowaid.core.engine.template.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ControllerAdapter {

    private final String basePackage;
    private final String moduleName;

    public ControllerAdapter(String basePackage, String moduleName) {
        this.basePackage = basePackage;
        this.moduleName = moduleName;
    }

    public ControllerData adapt(ControllerFile controller) {
        var endpoints = controller.endpoints().stream().map(this::adaptEndpoint).toList();
        var dependencies = collectDependencies(controller);

        return new ControllerData(
            controller.identifier(),
            basePackage + "." + moduleName + ".controller",
            controller.identifier(),
            controller.basePath().toString(),
            controller.description().map(Description::unquotedValue).map(String::trim).orElse(null),
            endpoints,
            collectImports(endpoints, dependencies),
            dependencies
        );
    }

    private EndpointData adaptEndpoint(EndpointDeclaration endpoint) {
        String identifier = generateMethodName(endpoint.httpMethod(), adaptPath(endpoint.path()));
        String delegates = null;

        if (endpoint.delegates().isPresent()) {
            var d = endpoint.delegates().get();
            String serviceName = d.service().rawText();
            String methodName = d.method().rawText();
            String variableName = Character.toLowerCase(serviceName.charAt(0)) + serviceName.substring(1);

            StringBuilder sb = new StringBuilder();
            sb.append(variableName).append(".").append(methodName);
            sb.append("(");
            var params = endpoint.parameterList();
            for (int i = 0; i < params.size(); i++) {
                if (i > 0) sb.append(", ");
                sb.append(params.get(i).identifier());
            }
            sb.append(")");
            delegates = sb.toString();
        }

        return new EndpointData(
            identifier,
            capitalize(endpoint.httpMethod()),
            adaptPath(endpoint.path()),
            adaptType(endpoint.returnType()),
            endpoint.parameterList().stream().map(this::adaptParameter).toList(),
            endpoint.description().map(Description::unquotedValue).map(String::trim).orElse(null),
            delegates
        );
    }

    private PathData adaptPath(Path path) {
        List<PathData.PathSegmentData> segments = new ArrayList<>();
        for (PathSegment segment : path.segments()) {
            segments.add(new PathData.PathSegmentData(
                segment.value(),
                segment.isVariable()
            ));
        }
        return new PathData(path.toString(), segments);
    }

    private String generateMethodName(String httpMethod, PathData path) {
        List<String> pathVars = new ArrayList<>();
        for (PathData.PathSegmentData segment : path.segments()) {
            if (segment.variable()) {
                pathVars.add(toCamelCase(segment.value()));
            }
        }

        String resourceName = extractResourceName(path);

        String prefix = switch (httpMethod.toUpperCase()) {
            case "GET" -> pathVars.isEmpty() ? "get" : "get" + toPascalCase(resourceName) + "By";
            case "POST" -> "create" + toPascalCase(resourceName);
            case "PUT" -> "update" + toPascalCase(resourceName) + "By";
            case "DELETE" -> "delete" + toPascalCase(resourceName) + "By";
            case "PATCH" -> "patch" + toPascalCase(resourceName) + "By";
            default -> httpMethod.toLowerCase() + toPascalCase(resourceName) + "By";
        };

        return pathVars.isEmpty() ? prefix : prefix + String.join("And", pathVars);
    }

    private String extractResourceName(PathData path) {
        List<PathData.PathSegmentData> segments = path.segments();
        String lastSegment = segments.get(segments.size() - 1).value();
        if (segments.get(segments.size() - 1).variable() && segments.size() > 1) {
            lastSegment = segments.get(segments.size() - 2).value();
        }
        return lastSegment.replaceAll("[^a-zA-Z]", "");
    }

    private String toCamelCase(String str) {
        if (str == null || str.isEmpty()) return str;
        return Character.toLowerCase(str.charAt(0)) + str.substring(1);
    }

    private String capitalize(String str) {
        if (str == null || str.isEmpty()) return str;
        return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
    }

    private String toPascalCase(String str) {
        if (str == null || str.isEmpty()) return str;
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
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

    private List<DependencyData> collectDependencies(ControllerFile controller) {
        Set<String> calledServices = new HashSet<>();

        for (EndpointDeclaration endpoint : controller.endpoints()) {
            if (endpoint.delegates().isPresent()) {
                var d = endpoint.delegates().get();
                String serviceName = d.service().rawText();
                calledServices.add(serviceName);
            }
        }

        List<DependencyData> dependencies = new ArrayList<>();
        for (String serviceName : calledServices) {
            String importPath = basePackage + "." + moduleName + ".service." + serviceName;
            String variableName = Character.toLowerCase(serviceName.charAt(0)) + serviceName.substring(1);
            dependencies.add(new DependencyData(serviceName, variableName, importPath));
        }

        return dependencies;
    }

    private List<String> collectImports(List<EndpointData> endpoints, List<DependencyData> dependencies) {
        Set<String> imports = new HashSet<>();
        imports.add("org.springframework.web.bind.annotation.RestController");
        imports.add("org.springframework.web.bind.annotation.RequestMapping");
        imports.add("org.springframework.beans.factory.annotation.Autowired");
        imports.add(basePackage + ".common.entity.R");

        Set<String> usedMethods = new HashSet<>();
        for (EndpointData endpoint : endpoints) {
            usedMethods.add(endpoint.httpMethod().toUpperCase());
        }
        if (usedMethods.contains("GET")) {
            imports.add("org.springframework.web.bind.annotation.GetMapping");
        }
        if (usedMethods.contains("POST")) {
            imports.add("org.springframework.web.bind.annotation.PostMapping");
        }
        if (usedMethods.contains("PUT")) {
            imports.add("org.springframework.web.bind.annotation.PutMapping");
        }
        if (usedMethods.contains("DELETE")) {
            imports.add("org.springframework.web.bind.annotation.DeleteMapping");
        }
        if (usedMethods.contains("PATCH")) {
            imports.add("org.springframework.web.bind.annotation.PatchMapping");
        }

        for (EndpointData endpoint : endpoints) {
            collectImport(imports, endpoint.returnType());
            for (ParameterData param : endpoint.parameters()) {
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