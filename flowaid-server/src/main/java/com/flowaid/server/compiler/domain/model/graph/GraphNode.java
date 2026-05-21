package com.flowaid.server.compiler.domain.model.graph;

public abstract class GraphNode {
    private final String id;
    private final String module;
    private final String name;

    protected GraphNode(String id, String module, String name) {
        this.id = id;
        this.module = module;
        this.name = name;
    }

    public String id() { return id; }
    public String module() { return module; }
    public String name() { return name; }
}
