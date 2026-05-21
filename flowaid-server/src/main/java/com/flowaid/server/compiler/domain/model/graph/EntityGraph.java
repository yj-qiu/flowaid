package com.flowaid.server.compiler.domain.model.graph;

import java.util.ArrayList;
import java.util.List;

public class EntityGraph {
    private final List<EntityNode> nodes = new ArrayList<>();
    private final List<GraphEdge> edges = new ArrayList<>();

    public void addNode(EntityNode node) {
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

    public List<EntityNode> nodes() { return List.copyOf(nodes); }
    public List<GraphEdge> edges() { return List.copyOf(edges); }

    public static class EntityNode extends GraphNode {
        private final String extends_;
        private final List<Field> fields = new ArrayList<>();

        public EntityNode(String id, String module, String name, String extends_) {
            super(id, module, name);
            this.extends_ = extends_;
        }

        public void addField(String name, String type, boolean optional) {
            fields.add(new Field(name, type, optional));
        }

        public String extends_() { return extends_; }
        public List<Field> fields() { return List.copyOf(fields); }

        public static class Field {
            private final String name;
            private final String type;
            private final boolean optional;

            public Field(String name, String type, boolean optional) {
                this.name = name;
                this.type = type;
                this.optional = optional;
            }

            public String name() { return name; }
            public String type() { return type; }
            public boolean optional() { return optional; }
        }
    }
}
