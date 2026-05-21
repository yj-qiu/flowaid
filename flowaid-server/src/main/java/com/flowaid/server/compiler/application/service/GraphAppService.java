package com.flowaid.server.compiler.application.service;

import com.flowaid.server.compiler.domain.model.Compilation;
import com.flowaid.server.compiler.domain.model.graph.EntityGraph;
import com.flowaid.server.compiler.domain.model.graph.ModuleGraph;
import com.flowaid.server.compiler.domain.model.graph.ServiceGraph;
import com.flowaid.server.compiler.domain.service.CompilerService;
import com.flowaid.server.compiler.interfaces.dto.graph.EntityGraphDto;
import com.flowaid.server.compiler.interfaces.dto.graph.ModuleGraphDto;
import com.flowaid.server.compiler.interfaces.dto.graph.ServiceGraphDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GraphAppService {

    private final CompilerService compilerService;

    public ModuleGraphDto buildModuleGraph() {
        Compilation compilation = compilerService.compile();
        ModuleGraph graph = compilation.buildModuleGraph();
        return toDto(graph);
    }

    public EntityGraphDto buildEntityGraph(String moduleName) {
        Compilation compilation = compilerService.compile();
        EntityGraph graph = compilation.buildEntityGraph(moduleName);
        return toDto(graph);
    }

    public ServiceGraphDto buildServiceGraph(String moduleName) {
        Compilation compilation = compilerService.compile();
        ServiceGraph graph = compilation.buildServiceGraph(moduleName);
        return toDto(graph);
    }

    private ModuleGraphDto toDto(ModuleGraph graph) {
        ModuleGraphDto dto = new ModuleGraphDto();
        for (ModuleGraph.ModuleNode node : graph.nodes()) {
            ModuleGraphDto.NodeDto nodeDto = new ModuleGraphDto.NodeDto();
            nodeDto.setId(node.id());
            nodeDto.setName(node.name());
            dto.getNodes().add(nodeDto);
        }
        for (var edge : graph.edges()) {
            ModuleGraphDto.EdgeDto edgeDto = new ModuleGraphDto.EdgeDto();
            edgeDto.setSource(edge.source());
            edgeDto.setTarget(edge.target());
            edgeDto.setType(edge.type());
            dto.getEdges().add(edgeDto);
        }
        return dto;
    }

    private EntityGraphDto toDto(EntityGraph graph) {
        EntityGraphDto dto = new EntityGraphDto();
        for (EntityGraph.EntityNode node : graph.nodes()) {
            EntityGraphDto.EntityNodeDto nodeDto = new EntityGraphDto.EntityNodeDto();
            nodeDto.setId(node.id());
            nodeDto.setModule(node.module());
            nodeDto.setName(node.name());
            nodeDto.setExtends_(node.extends_());
            for (EntityGraph.EntityNode.Field field : node.fields()) {
                EntityGraphDto.FieldDto fieldDto = new EntityGraphDto.FieldDto();
                fieldDto.setName(field.name());
                fieldDto.setType(field.type());
                fieldDto.setOptional(field.optional());
                nodeDto.getFields().add(fieldDto);
            }
            dto.getNodes().add(nodeDto);
        }
        for (var edge : graph.edges()) {
            EntityGraphDto.EntityEdgeDto edgeDto = new EntityGraphDto.EntityEdgeDto();
            edgeDto.setSource(edge.source());
            edgeDto.setTarget(edge.target());
            edgeDto.setType(edge.type());
            edgeDto.setLabel(edge.label());
            dto.getEdges().add(edgeDto);
        }
        return dto;
    }

    private ServiceGraphDto toDto(ServiceGraph graph) {
        ServiceGraphDto dto = new ServiceGraphDto();
        for (ServiceGraph.ServiceNode node : graph.nodes()) {
            ServiceGraphDto.ServiceNodeDto nodeDto = new ServiceGraphDto.ServiceNodeDto();
            nodeDto.setId(node.id());
            nodeDto.setModule(node.module());
            nodeDto.setName(node.name());
            for (ServiceGraph.ServiceNode.Method method : node.methods()) {
                ServiceGraphDto.MethodDto methodDto = new ServiceGraphDto.MethodDto();
                methodDto.setName(method.name());
                methodDto.setReturnType(method.returnType());
                for (ServiceGraph.ServiceNode.Method.Param param : method.params()) {
                    ServiceGraphDto.ParamDto paramDto = new ServiceGraphDto.ParamDto();
                    paramDto.setName(param.name());
                    paramDto.setType(param.type());
                    paramDto.setOptional(param.optional());
                    methodDto.getParams().add(paramDto);
                }
                for (ServiceGraph.ServiceNode.Method.CallRef call : method.calls()) {
                    ServiceGraphDto.CallRefDto callDto = new ServiceGraphDto.CallRefDto();
                    callDto.setModule(call.module());
                    callDto.setService(call.service());
                    callDto.setMethod(call.method());
                    callDto.setFullId(call.fullId());
                    methodDto.getCalls().add(callDto);
                }
                nodeDto.getMethods().add(methodDto);
            }
            dto.getNodes().add(nodeDto);
        }
        for (var edge : graph.edges()) {
            ServiceGraphDto.ServiceEdgeDto edgeDto = new ServiceGraphDto.ServiceEdgeDto();
            edgeDto.setSource(edge.source());
            edgeDto.setTarget(edge.target());
            edgeDto.setType(edge.type());
            dto.getEdges().add(edgeDto);
        }
        return dto;
    }
}
