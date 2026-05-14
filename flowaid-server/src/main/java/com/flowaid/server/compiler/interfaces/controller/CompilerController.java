package com.flowaid.server.compiler.interfaces.controller;

import com.flowaid.server.compiler.application.service.CompilationAppService;
import com.flowaid.server.compiler.domain.model.CompileResult;
import com.flowaid.server.compiler.domain.model.GenerateResult;
import com.flowaid.server.compiler.domain.model.GenerationPlanResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/compiler")
@RequiredArgsConstructor
@Tag(name = "编译器", description = "DSL 编译与代码生成 API")
public class CompilerController {

    private final CompilationAppService compilationAppService;

    @Operation(summary = "编译所有模块", description = "扫描 modules/ 目录，编译所有 DSL 文件，返回诊断信息")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "编译完成（由 success 字段指示是否有错误）")
    })
    @PostMapping("/compile")
    public ResponseEntity<CompileResult> compile() {
        return ResponseEntity.ok(compilationAppService.compile());
    }

    @Operation(summary = "生成代码", description = "基于上一次编译结果生成代码")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "生成完成"),
            @ApiResponse(responseCode = "400", description = "没有可用的编译结果")
    })
    @PostMapping("/generate/{fileId}")
    public ResponseEntity<GenerateResult> generate(
            @PathVariable(required = false) String fileId
    ) {
        GenerateResult result = compilationAppService.generate(fileId);
        if (!result.success()) {
            return ResponseEntity.badRequest().body(result);
        }
        return ResponseEntity.ok(result);
    }

    @Operation(summary = "编译并生成", description = "一次性完成编译和代码生成")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "编译并生成成功"),
            @ApiResponse(responseCode = "400", description = "编译失败")
    })
    @PostMapping("/compile-and-generate")
    public ResponseEntity<GenerateResult> compileAndGenerate() {
        GenerateResult result = compilationAppService.compileAndGenerate();
        if (!result.success()) {
            return ResponseEntity.badRequest().body(result);
        }
        return ResponseEntity.ok(result);
    }

    @Operation(summary = "查询生成计划", description = "编译后查询将要生成哪些文件，不实际执行生成")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "计划生成成功"),
            @ApiResponse(responseCode = "400", description = "编译失败")
    })
    @PostMapping("/plan")
    public ResponseEntity<GenerationPlanResult> plan() {
        GenerationPlanResult result = compilationAppService.plan();
        if (!result.success()) {
            return ResponseEntity.badRequest().body(result);
        }
        return ResponseEntity.ok(result);
    }
}