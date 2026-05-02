package com.flowaid.core.dsl.model.definition;

import com.flowaid.core.dsl.model.component.Description;
import com.flowaid.core.dsl.model.core.Node;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.core.Reference;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ModuleFile extends FlowaidFile {

    private final String identifier;
    private final Description description;
    private final List<Reference<ServiceFile>> services;
    private final List<Reference<ControllerFile>> controllers;
    private final List<Reference<EntityFile>> entities;
    private final List<Reference<EnumFile>> enums;
    private final List<Reference<UtilFile>> utils;
    private final List<Reference<ComponentFile>> components;

    public ModuleFile(String identifier, Description description,
                     List<Reference<ServiceFile>> services,
                     List<Reference<ControllerFile>> controllers,
                     List<Reference<EntityFile>> entities,
                     List<Reference<EnumFile>> enums,
                     List<Reference<UtilFile>> utils,
                     List<Reference<ComponentFile>> components,
                     Range range, Path filePath) {
        super(range, filePath);
        this.identifier = identifier;
        this.description = description;
        this.services = List.copyOf(services);
        this.controllers = List.copyOf(controllers);
        this.entities = List.copyOf(entities);
        this.enums = List.copyOf(enums);
        this.utils = List.copyOf(utils);
        this.components = List.copyOf(components);
    }

    @Override
    public List<Node> children() {
        List<Node> children = new ArrayList<>();
        if (description != null) children.add(description);
        children.addAll(services);
        children.addAll(controllers);
        children.addAll(entities);
        children.addAll(enums);
        children.addAll(utils);
        children.addAll(components);
        return children;
    }

    public String identifier() {
        return identifier;
    }

    public Description description() {
        return description;
    }

    public List<Reference<ServiceFile>> services() {
        return services;
    }

    public List<Reference<ControllerFile>> controllers() {
        return controllers;
    }

    public List<Reference<EntityFile>> entities() {
        return entities;
    }

    public List<Reference<EnumFile>> enums() {
        return enums;
    }

    public List<Reference<UtilFile>> utils() {
        return utils;
    }

    public List<Reference<ComponentFile>> components() {
        return components;
    }
}