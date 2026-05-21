package com.flowaid.server.compiler.domain.model.graph;

import java.util.ArrayList;
import java.util.List;

public class ModuleGraph {
    private final List<ModuleNode> nodes = new ArrayList<>();
    private final List<GraphEdge> edges = new ArrayList<>();

    public void addNode(ModuleNode node) {
        nodes.add(node);
    }

    public void addEdge(GraphEdge edge) {
        if (edges.stream().noneMatch(e ->
                e.source().equals(edge.source()) &&
                e.target().equals(edge.target()) &&
                e.type().equals(edge.type()))) {
            edges.add(edge);
        }
    }

    public List<ModuleNode> nodes() { return List.copyOf(nodes); }
    public List<GraphEdge> edges() { return List.copyOf(edges); }

    public static class ModuleNode extends GraphNode {
        public ModuleNode(String id, String name) {
            super(id, id, name);
        }
    }
}
