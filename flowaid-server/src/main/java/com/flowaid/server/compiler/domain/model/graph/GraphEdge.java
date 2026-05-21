package com.flowaid.server.compiler.domain.model.graph;

public class GraphEdge {
    private final String source;
    private final String target;
    private final String type;
    private final String label;

    public GraphEdge(String source, String target, String type) {
        this(source, target, type, null);
    }

    public GraphEdge(String source, String target, String type, String label) {
        this.source = source;
        this.target = target;
        this.type = type;
        this.label = label;
    }

    public String source() { return source; }
    public String target() { return target; }
    public String type() { return type; }
    public String label() { return label; }
}
