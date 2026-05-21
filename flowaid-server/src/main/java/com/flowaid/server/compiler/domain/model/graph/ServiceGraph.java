package com.flowaid.server.compiler.domain.model.graph;

import java.util.ArrayList;
import java.util.List;

public class ServiceGraph {
    private final List<ServiceNode> nodes = new ArrayList<>();
    private final List<GraphEdge> edges = new ArrayList<>();

    public void addNode(ServiceNode node) {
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

    public List<ServiceNode> nodes() { return List.copyOf(nodes); }
    public List<GraphEdge> edges() { return List.copyOf(edges); }

    public static class ServiceNode extends GraphNode {
        private final List<Method> methods = new ArrayList<>();

        public ServiceNode(String id, String module, String name) {
            super(id, module, name);
        }

        public void addMethod(Method method) {
            methods.add(method);
        }

        public List<Method> methods() { return List.copyOf(methods); }

        public static class Method {
            private final String name;
            private final String returnType;
            private final List<Param> params = new ArrayList<>();
            private final List<CallRef> calls = new ArrayList<>();

            public Method(String name, String returnType) {
                this.name = name;
                this.returnType = returnType;
            }

            public void addParam(Param param) { params.add(param); }
            public void addCall(CallRef call) { calls.add(call); }

            public String name() { return name; }
            public String returnType() { return returnType; }
            public List<Param> params() { return List.copyOf(params); }
            public List<CallRef> calls() { return List.copyOf(calls); }

            public static class Param {
                private final String name;
                private final String type;
                private final boolean optional;

                public Param(String name, String type, boolean optional) {
                    this.name = name;
                    this.type = type;
                    this.optional = optional;
                }

                public String name() { return name; }
                public String type() { return type; }
                public boolean optional() { return optional; }
            }

            public static class CallRef {
                private final String module;
                private final String service;
                private final String method;
                private final String fullId;

                public CallRef(String module, String service, String method) {
                    this.module = module;
                    this.service = service;
                    this.method = method;
                    this.fullId = module + "." + service + "." + method;
                }

                public String module() { return module; }
                public String service() { return service; }
                public String method() { return method; }
                public String fullId() { return fullId; }
            }
        }
    }
}
