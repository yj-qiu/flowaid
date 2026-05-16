package com.flowaid.server.compiler.interfaces.controller;

import com.flowaid.server.compiler.application.service.CompilationAppService;
import com.flowaid.server.compiler.interfaces.dto.CompileResultDto;
import com.flowaid.server.compiler.interfaces.dto.GenerateResultDto;
import com.flowaid.server.compiler.interfaces.dto.GenerationPlanResultDto;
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
@RequestMapping("/compiler")
@RequiredArgsConstructor
@Tag(name = "编译器", description = "DSL 编译与代码生成 API")
public class CompilerController {

    private final CompilationAppService compilationAppService;

    @Operation(
        summary = "编译 DSL",
        description = "扫描 modules 文件夹，编译所有 DSL 文件，返回编译结果"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "编译完成",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = CompileResultDto.class)
            )
        )
    })
    @PostMapping("/compile")
    public CompileResultDto compile() {
        return compilationAppService.compile();
    }

    @Operation(
        summary = "生成计划",
        description = "基于编译结果生成代码生成计划，列出所有待生成的文件"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "计划生成成功",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = GenerationPlanResultDto.class)
            )
        )
    })
    @PostMapping("/plan")
    public GenerationPlanResultDto plan() {
        return compilationAppService.plan();
    }

    @Operation(
        summary = "生成全部代码",
        description = "执行生成计划，生成所有代码文件"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "代码生成成功",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = GenerateResultDto.class)
            )
        )
    })
    @PostMapping("/generate")
    public GenerateResultDto generate() {
        return compilationAppService.generate();
    }

    @Operation(
        summary = "生成指定文件",
        description = "根据文件ID生成单个代码文件"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "文件生成成功",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = GenerateResultDto.class)
            )
        ),
        @ApiResponse(responseCode = "404", description = "文件ID不存在")
    })
    @PostMapping("/generate/{fileId}")
    public GenerateResultDto generate(
        @Parameter(description = "计划中的文件ID")
        @PathVariable String fileId
    ) {
        return compilationAppService.generate(fileId);
    }

    @Operation(
        summary = "编译并生成全部代码",
        description = "一键操作：先编译 DSL，编译成功后自动生成全部代码"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "编译并生成成功",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = GenerateResultDto.class)
            )
        )
    })
    @PostMapping("/compile-and-generate")
    public GenerateResultDto compileAndGenerate() {
        return compilationAppService.compileAndGenerate();
    }
}