package com.flowaid.core.engine.util;

import com.flowaid.core.engine.template.component.DependencyData;
import com.flowaid.core.engine.template.component.EndpointData;
import com.flowaid.core.engine.template.component.DelegatesData;
import com.flowaid.core.engine.template.component.MethodData;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.stream.Stream;

public final class DependencyCollector {

    private final List<DependencyData> dependencies;

    private DependencyCollector() {
        this.dependencies = new ArrayList<>();
    }

    public static DependencyCollector stream() {
        return new DependencyCollector();
    }

    public DependencyCollector collect(DependencyData... deps) {
        Arrays.stream(deps)
                .filter(Objects::nonNull)
                .filter(Predicate.not(dependencies::contains))
                .forEach(dependencies::add);
        return this;
    }

    public DependencyCollector collectEndpoints(List<EndpointData> endpoints) {
        if (endpoints != null) {
            endpoints.stream()
                    .filter(Objects::nonNull)
                    .map(EndpointData::delegates)
                    .forEach(this::collectDelegates);
        }
        return this;
    }

    public DependencyCollector collectDelegates(DelegatesData delegates) {
        if (delegates != null) {
            collect(delegates.dependency());
        }
        return this;
    }

    public DependencyCollector collectMethods(List<MethodData> methods) {
        if (methods != null) {
            methods.stream()
                    .filter(Objects::nonNull)
                    .map(MethodData::dependencies)
//                    .flatMap(deps -> deps != null ? deps.stream() : Stream.empty())
                    .flatMap(List::stream)
                    .filter(Objects::nonNull)
                    .forEach(this::collect);
        }
        return this;
    }

    public List<DependencyData> toList() {
        return List.copyOf(dependencies);
    }
}