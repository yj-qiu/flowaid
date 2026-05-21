package com.flowaid.server.compiler.domain.model;

import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.definition.*;
import com.flowaid.core.dsl.model.component.*;
import com.flowaid.core.dsl.model.type.EntityType;
import com.flowaid.core.dsl.model.type.ListSetType;
import com.flowaid.core.dsl.model.type.Type;
import com.flowaid.server.compiler.domain.model.graph.*;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class Compilation {

    private final String id;
    private final Instant createdAt;
    private CompilationStatus status;
    private ModuleContext compiledContext;
    private CompileResult compileResult;
    private GenerationPlanResult generationPlanResult;
    private GenerateResult generateResult;

    public Compilation() {
        this.id = UUID.randomUUID().toString();
        this.createdAt = Instant.now();
        this.status = CompilationStatus.PENDING;
    }

    public String id() {
        return id;
    }

    public Instant createdAt() {
        return createdAt;
    }

    public CompilationStatus status() {
        return status;
    }

    public ModuleContext compiledContext() {
        return compiledContext;
    }

    public CompileResult compileResult() {
        return compileResult;
    }

    public GenerationPlanResult generationPlanResult() {
        return generationPlanResult;
    }

    public GenerateResult generateResult() {
        return generateResult;
    }

    public boolean isCompiled() {
        return status == CompilationStatus.COMPILED;
    }

    public boolean isPlanned() {
        return status == CompilationStatus.PLANNED;
    }

    public boolean isGenerated() {
        return status == CompilationStatus.GENERATED;
    }

    public boolean isFailed() {
        return status == CompilationStatus.FAILED;
    }

    public void markCompiled(ModuleContext context, CompileResult result) {
        requireStatus(CompilationStatus.PENDING);
        this.compiledContext = context;
        this.compileResult = result;
        this.status = result.success() ? CompilationStatus.COMPILED : CompilationStatus.FAILED;
    }

    public void markPlanned(GenerationPlanResult result) {
        requireStatus(CompilationStatus.COMPILED);
        this.generationPlanResult = result;
        this.status = result.success() ? CompilationStatus.PLANNED : CompilationStatus.FAILED;
    }

    public void markGenerated(GenerateResult result) {
        requireAnyStatus(CompilationStatus.PLANNED, CompilationStatus.COMPILED);
        this.generateResult = result;
        this.status = result.success() ? CompilationStatus.GENERATED : CompilationStatus.FAILED;
    }

    public void markFailed(List<DiagnosticInfo> diagnostics) {
        this.status = CompilationStatus.FAILED;
        this.compileResult = CompileResult.failed(diagnostics);
    }

    public ModuleGraph buildModuleGraph() {
        requireAnyCompiledState();
        ModuleGraph graph = new ModuleGraph();

        for (Map.Entry<String, ModuleFile> entry : compiledContext.allModules().entrySet()) {
            ModuleFile module = entry.getValue();
            graph.addNode(new ModuleGraph.ModuleNode(module.identifier(), module.identifier()));
        }

        for (Map.Entry<String, ServiceFile> entry : compiledContext.allServices().entrySet()) {
            ServiceFile service = entry.getValue();
            String serviceModule = extractModule(entry.getKey());
            for (MethodDeclaration method : service.methods()) {
                for (CallReference callRef : method.callReferenceList()) {
                    String calledModule = callRef.module() != null
                            ? callRef.module().rawText()
                            : serviceModule;
                    if (!calledModule.equals(serviceModule)) {
                        graph.addEdge(new GraphEdge(serviceModule, calledModule, "depends-on"));
                    }
                }
            }
        }

        return graph;
    }

    public EntityGraph buildEntityGraph(String moduleName) {
        requireAnyCompiledState();
        EntityGraph graph = new EntityGraph();

        for (Map.Entry<String, EntityFile> entry : compiledContext.allEntities().entrySet()) {
            String entityKey = entry.getKey();
            if (!entityKey.startsWith(moduleName + ".")) {
                continue;
            }
            EntityFile entity = entry.getValue();
            String entityModule = extractModule(entityKey);

            String parentEntity = entity.extends_().map(ref -> ref.rawText()).orElse(null);
            EntityGraph.EntityNode node = new EntityGraph.EntityNode(entityKey, entityModule, entity.identifier(), parentEntity);

            for (FieldDeclaration field : entity.entityBody()) {
                node.addField(field.identifier(), field.type().getTypeName(), false);

                String refEntity = extractEntityReference(field.type());
                if (refEntity != null && refEntity.contains(".")) {
                    graph.addEdge(new GraphEdge(entityKey, refEntity, "has", field.identifier()));
                }
            }

            if (parentEntity != null) {
                graph.addEdge(new GraphEdge(entityKey, parentEntity, "extends"));
            }

            graph.addNode(node);
        }

        return graph;
    }

    public ServiceGraph buildServiceGraph(String moduleName) {
        requireAnyCompiledState();
        ServiceGraph graph = new ServiceGraph();

        buildServiceNodes(compiledContext.allServices(), moduleName, graph);
        buildServiceNodes(compiledContext.allComponents(), moduleName, graph);
        buildServiceNodes(compiledContext.allUtils(), moduleName, graph);

        return graph;
    }

    private <T extends FlowaidFile> void buildServiceNodes(Map<String, T> files, String moduleName, ServiceGraph graph) {
        for (Map.Entry<String, T> entry : files.entrySet()) {
            String fileKey = entry.getKey();
            if (!fileKey.startsWith(moduleName + ".")) {
                continue;
            }
            T file = entry.getValue();
            String fileModule = extractModule(fileKey);

            ServiceGraph.ServiceNode node = new ServiceGraph.ServiceNode(fileKey, fileModule, file.identifier());

            if (file instanceof ServiceFile service) {
                for (MethodDeclaration method : service.methods()) {
                    ServiceGraph.ServiceNode.Method methodDto = new ServiceGraph.ServiceNode.Method(
                            method.identifier(),
                            method.returnType() != null ? method.returnType().getTypeName() : "void");

                    for (Parameter param : method.parameterList()) {
                        methodDto.addParam(new ServiceGraph.ServiceNode.Method.Param(
                                param.identifier(),
                                param.parameterType().getTypeName(),
                                param.defaultValue().isPresent()));
                    }

                    for (CallReference callRef : method.callReferenceList()) {
                        String calledModule = callRef.module() != null
                                ? callRef.module().rawText()
                                : fileModule;

                        methodDto.addCall(new ServiceGraph.ServiceNode.Method.CallRef(
                                calledModule,
                                callRef.file().rawText(),
                                callRef.method().rawText()));

                        String sourceId = fileKey + "." + method.identifier();
                        String targetId = calledModule + "." + callRef.file().rawText() + "." + callRef.method().rawText();
                        graph.addEdge(new GraphEdge(sourceId, targetId, "call"));
                    }

                    node.addMethod(methodDto);
                }
            }

            graph.addNode(node);
        }
    }

    private String extractModule(String key) {
        int dotIndex = key.indexOf('.');
        return dotIndex > 0 ? key.substring(0, dotIndex) : key;
    }

    private String extractEntityReference(Type type) {
        if (type instanceof EntityType entityType && entityType.isReference()) {
            return entityType.getTypeName();
        }
        if (type instanceof ListSetType listSetType) {
            if (listSetType.elementType() instanceof EntityType elementType && elementType.isReference()) {
                return elementType.getTypeName();
            }
        }
        return null;
    }

    private void requireAnyCompiledState() {
        if (status != CompilationStatus.COMPILED && status != CompilationStatus.PLANNED && status != CompilationStatus.GENERATED) {
            throw new IllegalStateException("Graph requires compiled state, current: " + status);
        }
    }

    private void requireStatus(CompilationStatus expected) {
        if (this.status != expected) {
            throw new IllegalStateException(
                    "Compilation state mismatch: expected " + expected + ", current " + this.status);
        }
    }

    private void requireAnyStatus(CompilationStatus... expected) {
        for (CompilationStatus s : expected) {
            if (this.status == s) return;
        }
        throw new IllegalStateException(
                "Compilation state mismatch: expected " + java.util.Arrays.toString(expected) + ", current " + this.status);
    }
}
