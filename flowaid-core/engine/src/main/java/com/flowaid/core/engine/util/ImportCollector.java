package com.flowaid.core.engine.util;

import com.flowaid.core.engine.template.component.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

public final class ImportCollector {

    private final List<String> imports;

    private ImportCollector() {
        this.imports = new ArrayList<>();
    }

    public static ImportCollector stream() {
        return new ImportCollector();
    }

    public ImportCollector collect(String... paths) {
        Arrays.stream(paths)
                .filter(Objects::nonNull)
                .filter(Predicate.not(imports::contains))
                .forEach(imports::add);
        return this;
    }

    public ImportCollector collectType(TypeData type) {
        if (type != null) {
            collect(type.importPath());
        }
        return this;
    }

    public ImportCollector collectParameters(List<ParameterData> params) {
        params.stream()
                .filter(Objects::nonNull)
                .map(ParameterData::type)
                .forEach(this::collectType);
        return this;
    }

    public ImportCollector collectMethods(List<MethodData> methods) {
        methods.stream()
                .filter(Objects::nonNull)
                .forEach(m -> collectParameters(m.parameters()).collectType(m.returnType()));
        return this;
    }

    public ImportCollector collectEndpoints(List<EndpointData> endpoints) {
        endpoints.stream()
                .filter(Objects::nonNull)
                .forEach(e -> collectParameters(e.parameters()).collectType(e.returnType()));
        return this;
    }

    public ImportCollector collectDependencies(List<DependencyData> deps) {
        deps.stream()
                .filter(Objects::nonNull)
                .map(DependencyData::type)
                .forEach(this::collectType);
        return this;
    }

    public ImportCollector collectFields(List<FieldData> fields) {
        fields.stream()
                .filter(Objects::nonNull)
                .map(FieldData::type)
                .forEach(this::collectType);
        return this;
    }

    public List<String> toList() {
        return List.copyOf(imports);
    }
}