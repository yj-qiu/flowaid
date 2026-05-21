package com.flowaid.server.compiler.application.service;

import com.flowaid.server.compiler.domain.model.Compilation;
import com.flowaid.server.compiler.domain.model.GenerateResult;
import com.flowaid.server.compiler.domain.service.CompilerService;
import com.flowaid.server.compiler.interfaces.dto.CompileResultDto;
import com.flowaid.server.compiler.interfaces.dto.GenerateResultDto;
import com.flowaid.server.compiler.interfaces.dto.GenerationPlanResultDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class CompilationAppService {

    private final CompilerService compilerService;

    public CompileResultDto compile() {
        Compilation compilation = compilerService.compile();
        return CompileResultDto.from(compilation.compileResult());
    }

    public GenerationPlanResultDto plan() {
        Compilation compilation = compilerService.compile();
        compilerService.plan(compilation);
        return GenerationPlanResultDto.from(compilation.generationPlanResult());
    }

    public GenerateResultDto generate() {
        Compilation compilation = compilerService.compile();
        compilerService.generate(compilation);
        return GenerateResultDto.from(compilation.generateResult());
    }

    public GenerateResultDto generate(String fileId) {
        Compilation compilation = compilerService.compile();
        compilerService.generate(compilation, fileId);
        return GenerateResultDto.from(compilation.generateResult());
    }

    public GenerateResultDto compileAndGenerate() {
        CompileResultDto compileResult = compile();
        if (!compileResult.isSuccess()) {
            return GenerateResultDto.from(GenerateResult.failed("编译失败"));
        }
        return generate();
    }
}
