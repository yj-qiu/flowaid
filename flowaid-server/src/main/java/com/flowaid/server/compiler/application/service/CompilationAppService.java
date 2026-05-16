package com.flowaid.server.compiler.application.service;

import com.flowaid.server.compiler.domain.model.CompileResult;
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
        return CompileResultDto.from(compilerService.compile());
    }

    public GenerationPlanResultDto plan() {
        return GenerationPlanResultDto.from(compilerService.plan());
    }

    public GenerateResultDto generate() {
        return GenerateResultDto.from(compilerService.generate());
    }

    public GenerateResultDto generate(String fileId) {
        return GenerateResultDto.from(compilerService.generate(fileId));
    }

    public GenerateResultDto compileAndGenerate() {
        CompileResult compileResult = compilerService.compile();
        if (!compileResult.success()) {
            return GenerateResultDto.from(GenerateResult.failed("编译失败"));
        }
        return GenerateResultDto.from(compilerService.generate());
    }
}