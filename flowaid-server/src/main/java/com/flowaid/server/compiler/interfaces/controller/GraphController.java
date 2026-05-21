package com.flowaid.server.compiler.interfaces.controller;

import com.flowaid.server.compiler.application.service.GraphAppService;
import com.flowaid.server.compiler.interfaces.dto.graph.EntityGraphDto;
import com.flowaid.server.compiler.interfaces.dto.graph.ModuleGraphDto;
import com.flowaid.server.compiler.interfaces.dto.graph.ServiceGraphDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/compiler/graph")
@RequiredArgsConstructor
@Tag(name = "图形建模", description = "DSL 图形建模 API")
public class GraphController {

    private final GraphAppService graphAppService;

    @Operation(
        summary = "获取模块依赖图",
        description = "返回所有模块及其依赖关系"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "获取成功",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = ModuleGraphDto.class)
            )
        )
    })
    @GetMapping("/module")
    public ModuleGraphDto getModuleGraph() {
        return graphAppService.buildModuleGraph();
    }

    @Operation(
        summary = "获取实体关系图",
        description = "返回指定模块的实体及其关系"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "获取成功",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = EntityGraphDto.class)
            )
        )
    })
    @GetMapping("/entity/{moduleName}")
    public EntityGraphDto getEntityGraph(
        @Parameter(description = "模块名称")
        @PathVariable String moduleName
    ) {
        return graphAppService.buildEntityGraph(moduleName);
    }

    @Operation(
        summary = "获取服务调用图",
        description = "返回指定模块的服务及其调用关系"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "获取成功",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = ServiceGraphDto.class)
            )
        )
    })
    @GetMapping("/service/{moduleName}")
    public ServiceGraphDto getServiceGraph(
        @Parameter(description = "模块名称")
        @PathVariable String moduleName
    ) {
        return graphAppService.buildServiceGraph(moduleName);
    }
}
